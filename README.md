# Galerie de Célébrités - Application Android

Ce projet est une application Android développée dans le cadre d'un laboratoire de développement mobile. Elle permet de gérer une liste de célébrités avec des fonctionnalités avancées d'animation, de filtrage et d'interaction utilisateur.

## Fonctionnalités principales

1.  **Écran de démarrage (IntroActivity)** : Une interface animée avec des effets de rotation, de mise à l'échelle et de transparence pour une transition fluide vers l'application.
2.  **Gestion des Célébrités** : Affichage d'une liste dynamique utilisant un `RecyclerView`.
3.  **Filtrage en temps réel** : Une barre de recherche intégrée permettant de filtrer les célébrités par nom instantanément.
4.  **Modification de la note** : En cliquant sur un élément de la liste, un popup (Dialog) s'affiche pour permettre à l'utilisateur de modifier la note (RatingBar) d'une célébrité.
5.  **Partage** : Fonctionnalité de partage intégrée pour diffuser l'application via d'autres services (WhatsApp, Gmail, etc.).

## Architecture du Projet

L'application suit une architecture modulaire pour assurer la séparation des préoccupations :

*   **`entities`** : Contient le modèle de données `Celebrity`.
*   **`dao`** : Définit l'interface générique `IGenericDao` pour les opérations CRUD.
*   **`services`** : Implémente la logique métier avec `CelebrityManager` en utilisant le pattern **Singleton**.
*   **`adapters`** : Gère la liaison entre les données et l'interface graphique via `CelebrityAdapter` et implémente le filtrage.
*   **`ui`** : Contient les activités de l'interface utilisateur (`IntroActivity` et `DashboardActivity`).

## Bibliothèques utilisées

*   **Glide** : Pour le chargement et la mise en cache efficace des images.
*   **CircleImageView** : Pour l'affichage circulaire des photos de profil.
*   **RecyclerView & CardView** : Pour une liste performante et moderne.

---

## Instructions Git pour le déploiement

Voici les commandes nécessaires pour initialiser votre dépôt et envoyer le code vers GitHub :

```bash
# Initialiser le dépôt local
git init

# Ajouter les fichiers au suivi
git add .

# Faire le premier commit
git commit -m "Initial commit: Galerie de Célébrités avec RecyclerView et Filtrage"

# Créer la branche principale
git branch -M main

# Ajouter l'adresse distante (Remplacez par votre URL si différente)
git remote add origin https://github.com/saif123952/Galerie-de-Stars-RecyclerView-Animations-et-Filtrage.git

# Envoyer le code vers GitHub
git push -u origin main
```
