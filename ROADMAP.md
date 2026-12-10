# DSK KreaStudio — feuille de route vers un éditeur graphique complet

## Cible confirmée

Atteindre progressivement une parité fonctionnelle utile avec les capacités principales de l’éditeur graphique Canva. La parité porte sur les **workflows et catégories d’outils**, pas sur une copie de l’identité visuelle, de la marque, des contenus ou de l’implémentation propriétaire. Web et Android restent les cibles. Aucun abonnement/paywall dans le premier MVP.

## État actuel — prototype, pas encore parité

| Domaine | État |
|---|---|
| Canevas, quatre formats, modèles originaux | Base fonctionnelle |
| Texte | Édition, taille, couleur, polices système, graisse, alignement et retours à la ligne |
| Éléments | Rectangle, cercle, triangle, étoile, ligne et couleurs rapides |
| Calques | Sélection, réordonnancement, duplication, visibilité, verrouillage, suppression |
| Transformations | Déplacement, rotation, opacité |
| Photos | Import local, luminosité, contraste, saturation |
| Retrait de fond | Prototype heuristique pour fond uni; pas de segmentation sémantique |
| Magic Grab | Prototype couleur/pinceau + diffusion locale heuristique du fond; pas l’outil IA complet |
| Historique et stockage | Annuler/rétablir en session, sauvegarde locale du projet |
| Export | PNG seulement |
| Android | WebView, import image et sauvegarde PNG; build et test appareil non effectués |
| IA générative, bibliothèque étendue, collaboration | Pas encore implémentées |

## Phases de développement proposées

### 1. Consolider l’éditeur visuel

- Tester le canevas et les interactions sur navigateur et appareils tactiles.
- Ajouter cadrage, retournement, rognage, alignement, guides, magnétisme, duplication et raccourcis complets.
- Ajouter pages multiples, gestion de la taille sans perdre la composition et stockage de projets plus grand que la capacité de `localStorage`.
- Ajouter couleurs, palettes et styles réutilisables.
- Exporter au minimum PNG transparent, JPG et PDF; tester la cohérence Web/Android.

### 2. Terminer l’édition photo

- Remplacer le retrait de fond uni et le détourage couleur de Magic Grab par une véritable segmentation, avec raffinement du masque et bords doux.
- Ajouter effacement d’objet et reconstruction/inpainting sur les fonds.
- Ajouter contrôles de recadrage, filtres, réglages et comparatif avant/après.
- Garder des messages honnêtes sur les limites, le traitement local/serveur et les fichiers envoyés.

### 3. Ajouter les fonctions IA de l’éditeur

- Assistant de rédaction et réécriture de texte.
- Création de mise en page depuis une consigne ou un contenu importé.
- Génération/édition d’images si l’utilisateur le souhaite.
- Définir le modèle, l’hébergement, les coûts, la modération et la confidentialité avant activation. Ne pas afficher une fonction comme active tant que son modèle/backend n’est pas raccordé.

### 4. Développer modèles, éléments et ressources

- Recherche, catégories, favoris et aperçu des ressources.
- Bibliothèque extensible de modèles, formes, illustrations, photos et polices avec droits et métadonnées.
- Import/export de ressources utilisateur et contrôle de licences.

### 5. Qualité, performance et publication

- Tests automatisés du rendu, de l’historique, du stockage, des imports et exports.
- Tests Android sur téléphones et tablettes, accessibilité, traductions et performances pour grandes images.
- Sauvegardes et récupération de projets; vérifier les besoins cloud avant d’ajouter comptes ou partage.

## Conditions et limites

- Les exemples du prototype sont des créations originales locales; ils ne représentent pas encore une bibliothèque de qualité commerciale.
- Les outils IA complets nécessitent un modèle/backend ou un modèle local suffisamment performant. La méthode heuristique actuelle n’est pas équivalente.
- Les polices système disponibles varient selon l’appareil; les polices incorporées devront respecter leurs licences.
- Cette feuille de route fixe une direction. Elle ne présente pas les fonctions non construites comme déjà livrées.
