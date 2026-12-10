# DSK KreaStudio — éditeur graphique Web + Android

DSK KreaStudio est une application originale de création graphique, distincte de RégieTalk, WaveBench et TempoDeck. **La cible produit confirmée est la parité fonctionnelle avec l’éditeur graphique de Canva**, construite progressivement : modèles et éléments, typographie, retouche d’images, Magic Grab, outils IA, exports et les workflows associés. Cette cible ne signifie pas copier la marque, l’interface ou les ressources propriétaires de Canva.

La facturation et les abonnements restent reportés. Le premier jalon est une base d’éditeur utilisable en Web et réutilisée dans une coquille Android.

## Ce que contient le prototype actuel

- Canevas responsive avec formats carré, story, paysage et affiche.
- Quatre modèles locaux originaux; texte éditable avec taille, couleur, police, graisse, alignement et retour à la ligne.
- Rectangle, cercle, triangle, étoile et ligne; déplacement et calques.
- Calques sélectionnables, réordonnables, dupliquables, masquables, verrouillables et supprimables; raccourci Ctrl/Cmd+D pour dupliquer.
- Rotation et opacité des objets; filtres image de luminosité, contraste et saturation.
- Import d’images et sauvegarde locale; annuler/rétablir; export PNG.
- **Magic Grab** expérimental : clic par région de couleur ou pinceau, masque manuel, détachement en calque et reconstruction heuristique du fond.
- **Retrait rapide d’un fond uni** : segmentation locale approchée à partir des couleurs des bords, avec seuil réglable et restauration de l’original. Ce n’est pas un détourage sémantique IA; les résultats sur cheveux, transparences, objets complexes ou arrière-plans texturés ne sont pas garantis.
- Coquille Android WebView avec import d’images et pont natif pour sauvegarder le PNG.

## Ce qui n’est pas encore une fonctionnalité livrée

La parité fonctionnelle est un **objectif**, pas un état déjà atteint. La version actuelle n’inclut pas encore de véritable modèle IA pour la segmentation/inpainting, Magic Write, Magic Design ou génération d’images; pas de bibliothèque importante de modèles/éléments sous licence; pas d’édition multi-page, de détourage/cadrage avancé, de SVG/PDF/JPEG, ni de collaboration. Aucun résultat IA ni contenu premium n’est simulé comme s’il était opérationnel.

Les outils IA nécessiteront le choix et l’intégration d’un modèle local ou d’un service avec backend, règles de confidentialité, coûts et limites d’usage. Les ressources de la bibliothèque devront avoir des droits d’utilisation adaptés. Voir [`ROADMAP.md`](ROADMAP.md) pour les phases et leur état.

## Lancer sur le Web

Ouvrir `web/index.html` dans un navigateur moderne. L’éditeur de ce prototype fonctionne côté client; les fichiers importés ne sont pas envoyés à un serveur.

## Android

Le projet contient une activité WebView dans `app/src/main/java/com/krea/studio/MainActivity.kt`; elle charge `app/src/main/assets/index.html`, ouvre le sélecteur d’images et fournit l’enregistrement PNG via le sélecteur de fichiers Android.

Pour construire avec Android Studio, utiliser JDK 17, Android SDK API 35 et Gradle compatible avec Android Gradle Plugin 8.7.3, puis lancer `gradle assembleDebug`.

L’environnement de création ne contient ni Gradle ni le SDK Android : aucun APK n’a été compilé ni testé sur appareil. La version Android doit encore être vérifiée sur de vrais téléphones/tablettes.
