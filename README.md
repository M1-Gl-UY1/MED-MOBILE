# MED Motors — Application Mobile

Application mobile Android et iOS pour MED Motors, construite avec Kotlin Multiplatform (Compose). L'app embarque le site web https://med-motor.duckdns.org dans une WebView native pour une experience fluide.

## Technologies

- **Kotlin Multiplatform** (KMP) avec Compose Multiplatform
- **Android** : WebView (android.webkit) avec support cookies, DOM storage, navigation retour
- **iOS** : WKWebView avec persistent data store, swipe back navigation
- **Splash Screen** : Compose anime (logo MED + loader) + splash natif Android/iOS

## Fonctionnalites

- WebView chargeant https://med-motor.duckdns.org
- Splash screen avec logo MED Motors et animation de chargement
- Conservation des etats (localStorage, cookies, sessions)
- Navigation retour Android (bouton physique) et swipe iOS
- Liens externes ouverts dans le navigateur systeme
- Liens internes (med-motor.duckdns.org) restes dans l'app

## Structure du projet

```
MED MOBILE/
├── composeApp/
│   └── src/
│       ├── commonMain/kotlin/.../
│       │   └── App.kt              # Splash screen + navigation commune
│       ├── androidMain/kotlin/.../
│       │   ├── MainActivity.kt      # Point d'entree Android
│       │   └── WebView.android.kt   # WebView Android native
│       └── iosMain/kotlin/.../
│           ├── MainViewController.kt # Point d'entree iOS
│           └── WebView.ios.kt        # WKWebView iOS native
├── iosApp/                           # Projet Xcode
│   └── iosApp/
│       ├── Info.plist                # Config iOS (ATS, splash)
│       └── Assets.xcassets/          # Icones et splash assets
├── gradle/libs.versions.toml        # Versions des dependances
└── build.gradle.kts                  # Configuration Gradle
```

## Build et execution

### Android

```bash
# Installer sur un appareil connecte
./gradlew :composeApp:installDebug

# Ou ouvrir dans Android Studio et Run
```

### iOS

Ouvrir `iosApp/iosApp.xcodeproj` dans Xcode et Run sur simulateur ou appareil.

## Configuration

- **URL cible** : definie dans `App.kt` → `const val WEB_URL = "https://med-motor.duckdns.org"`
- **Package** : `com.seedsoftengine.medmotors`
- **Min SDK Android** : 24 (Android 7.0)
- **Target SDK** : 36
