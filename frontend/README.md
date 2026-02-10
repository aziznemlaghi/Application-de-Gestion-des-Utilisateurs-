# User Management Frontend

Application Angular pour la gestion des utilisateurs avec Spring Boot Backend.

## Prérequis

- Node.js (version 16+)
- npm (version 8+)
- Angular CLI (version 16+)

## Installation

1. Installer les dépendances :
```bash
npm install
```

2. Installer Angular CLI globalement (si pas déjà installé) :
```bash
npm install -g @angular/cli@16
```

## Lancement de l'application

```bash
npm start
```

L'application sera disponible sur `http://localhost:4200`

## Connexion par défaut

- **Login**: admin
- **Mot de passe**: admin123

## Configuration

Le backend API URL est configuré dans les services. Par défaut : `http://localhost:8080`

Pour modifier l'URL du backend, éditez les fichiers :
- `src/app/services/auth.service.ts`
- `src/app/services/user.service.ts`

## Fonctionnalités

- Authentification JWT
- Liste des utilisateurs avec pagination
- Recherche d'utilisateurs
- Création d'utilisateurs
- Modification d'utilisateurs
- Suppression d'utilisateurs
- Activation/Désactivation d'utilisateurs
- Export CSV
- Statistiques

## Structure du projet

```
src/
├── app/
│   ├── components/        # Composants Angular
│   ├── services/          # Services (API calls)
│   ├── guards/            # Route guards (Auth)
│   ├── interceptors/      # HTTP interceptors
│   ├── models/            # Modèles TypeScript
│   └── app.module.ts      # Module principal
├── assets/                # Ressources statiques
└── styles.css            # Styles globaux
```

## Build

Pour créer un build de production :

```bash
npm run build
```

Les fichiers de build seront dans le dossier `dist/`

## Technologies utilisées

- Angular 16
- Bootstrap 5
- Bootstrap Icons
- RxJS
- TypeScript
