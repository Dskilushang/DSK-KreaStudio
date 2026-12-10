package com.krea.studio

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.webkit.JavascriptInterface
import android.webkit.ValueCallback
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import java.io.IOException

class MainActivity : ComponentActivity() {

    private lateinit var webView: WebView
    private var filePathCallback: ValueCallback<Array<Uri>>? = null
    private var pendingPng: ByteArray? = null

    private val imagePicker =
        registerForActivityResult(
            ActivityResultContracts.OpenMultipleDocuments()
        ) { uris ->
            filePathCallback?.onReceiveValue(uris.toTypedArray())
            filePathCallback = null
        }

    private val pngCreator =
        registerForActivityResult(
            ActivityResultContracts.CreateDocument("image/png")
        ) { uri ->
            if (uri != null) {
                try {
                    contentResolver.openOutputStream(uri)?.use { output ->
                        pendingPng?.let { output.write(it) }
                    }
                } catch (e: IOException) {
                    e.printStackTrace()
                }
            }
            pendingPng = null
        }

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        webView = WebView(this)

        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            allowFileAccess = true
            allowContentAccess = true
        }

        webView.webViewClient = WebViewClient()

        webView.webChromeClient = object : WebChromeClient() {
            override fun onShowFileChooser(
                webView: WebView?,
                filePathCallback: ValueCallback<Array<Uri>>?,
                fileChooserParams: FileChooserParams?
            ): Boolean {
                this@MainActivity.filePathCallback?.onReceiveValue(null)
                this@MainActivity.filePathCallback = filePathCallback
                imagePicker.launch(arrayOf("image/*"))
                return true
            }
        }

        webView.addJavascriptInterface(NativeBridge(), "NativeBridge")
        setContentView(webView)

        webView.loadUrl("file:///android_asset/index.html")
    }

    inner class NativeBridge {

        @JavascriptInterface
        fun savePng(filename: String, base64Png: String) {
            try {
                val cleanBase64 = base64Png.substringAfter("base64,", base64Png)
                val bytes = Base64.decode(cleanBase64, Base64.DEFAULT)

                if (
                    bytes.size < 8 ||
                    bytes[0] != 0x89.toByte() ||
                    bytes[1] != 0x50.toByte() ||
                    bytes[2] != 0x4E.toByte() ||
                    bytes[3] != 0x47.toByte()
                ) {
                    return
                }

                pendingPng = bytes

                val safeFilename = filename
                    .substringAfterLast("/")
                    .substringAfterLast("\\")
                    .replace(Regex("[^a-zA-Z0-9._-]"), "_")
                    .ifBlank { "DSK-KreaStudio.png" }

                runOnUiThread {
                    pngCreator.launch(safeFilename)
                }

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    override fun onDestroy() {
        filePathCallback?.onReceiveValue(null)
        filePathCallback = null

        if (::webView.isInitialized) {
            webView.stopLoading()
            webView.loadUrl("about:blank")
            webView.removeJavascriptInterface("NativeBridge")
            webView.destroy()
        }

        super.onDestroy()
    }
}
