# FitTrack Pro

Application Android (Java) de suivi d'activité sportive avec :
- Historique des séances (Room Database)
- Liste d'exercices via API (Retrofit + RapidAPI ExerciseDB)
- Détails d'exercice avec chronomètre
- Suivi en direct sur carte (Google Maps) et météo
- Comptage de pas (capteur TYPE_STEP_COUNTER)
- Notifications locales après enregistrement de séance

## Prérequis
- Android Studio Giraffe ou plus récent
- JDK 11 (le projet cible Java 11)
- SDK Android: compileSdk 35, targetSdk 34, minSdk 26
- Clés API:
  - RapidAPI (ExerciseDB)
  - Clé Google Maps Android

## Installation
1. Cloner le projet
```bash
git clone <URL_DU_DEPOT>
cd FitTrackPro2
```
2. Ouvrir dans Android Studio
3. Laisser Gradle synchroniser (utilise `gradle/libs.versions.toml` et `build.gradle.kts`)

## Configuration des clés API
### 1) RapidAPI ExerciseDB
- L'interface `FitnessApiService` envoie actuellement la clé via l'annotation `@Headers`.
- Remplacez la valeur de `X-RapidAPI-Key` par votre propre clé.
  - Fichier: `app/src/main/java/com/example/fittrackpro/network/FitnessApiService.java`

### 2) Google Maps
- La clé est référencée dans `AndroidManifest.xml` via:
  - `<meta-data android:name="com.google.android.geo.API_KEY" android:value="VOTRE_CLE" />`
- Remplacez la valeur par votre clé.
  - Fichier: `app/src/main/AndroidManifest.xml`

## Permissions
Déclarées dans `AndroidManifest.xml`:
- `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION` pour la carte et la localisation
- `INTERNET` pour les appels API
- `POST_NOTIFICATIONS` pour Android 13+

À l'exécution, l'app demande:
- Localisation fine (Tracking)
- Notifications (Android 13+)

## Build & Exécution
- Sélectionner la configuration `app` puis lancer sur un appareil physique (recommandé pour capteur de pas) ou émulateur (sans pas).
- Build Types:
  - `release` avec ProGuard désactivé par défaut (`isMinifyEnabled = false`).

## Fonctionnalités
- Dashboard (`DashboardActivity`): navigation vers Historique, Tracking, Exercices, Création de séance
- Exercices (`ExercisesActivity`):
  - Récupère la liste via `FitnessApiService` (Retrofit)
  - Affichage via `RecyclerView` + `ExerciseAdapter`
  - Détail d’un exercice (`ExerciseDetailActivity`) avec minuteur start/stop
- Suivi (`TrackingActivity`):
  - Google Map centrée sur la position en temps réel (FusedLocationProviderClient)
  - Affichage météo courante (Open-Meteo via `WeatherApiService`)
  - Affichage du nombre de pas (capteur TYPE_STEP_COUNTER)
- Historique (`HistoryActivity`):
  - Lecture en LiveData des `TrainingSession` depuis Room (`AppDatabase`, `TrainingDao`)
- Création de séance (`CreateSessionActivity`):
  - Sélection date, durée, exercice (liste depuis API)
  - Enregistrement en base Room en tâche de fond
  - Notification locale de confirmation

## Stack & Dépendances principales
- AndroidX AppCompat, Material, Activity, ConstraintLayout, RecyclerView
- Room: `room-runtime`, `room-compiler` (annotationProcessor)
- Retrofit + Gson Converter
- Google Play Services: `play-services-maps`, `play-services-location`
- Lifecycle (extensions)
- Dexter (gestion permissions)

Voir `app/build.gradle.kts` pour versions exactes.

## Structure du projet (extrait)
```
app/
  src/main/
    AndroidManifest.xml
    java/com/example/fittrackpro/
      activities/
      adapters/
      database/
      model/
      network/
      sensors/
      utils/
    res/
      layout/
      values/
```

## Remarques importantes
- Sécurité: évitez de committer vos clés API. Préférez `local.properties` ou `BuildConfig`/`gradle` pour l’injection de secrets. Ici, la clé RapidAPI est en dur à remplacer localement.
- Capteur de pas: fonctionnement optimal sur appareil physique. Les émulateurs ne reportent pas ce capteur.
- Localisation: assurez-vous d’activer le GPS et d’accorder la permission.

## Tests
- Exemples de tests instrumentés et unitaires présents sous `app/src/androidTest` et `app/src/test`.

## Licence
Ajoutez la licence de votre choix (MIT/Apache-2.0, etc.).
