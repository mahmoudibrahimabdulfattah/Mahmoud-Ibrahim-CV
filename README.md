# Mahmoud I. Khalil | Interactive CV

A CV app built with one Kotlin codebase and Compose Multiplatform UI for Android, iOS, desktop and web.

[<img src="docs/media/poster.jpg" width="960" alt="Watch the 1-minute tour of Mahmoud I. Khalil's CV app" />](docs/media/promo-en.mp4)

Watch the tour: [English](docs/media/promo-en.mp4) · [العربية](docs/media/promo-ar.mp4)

## Screenshots

| Work | Product story | Experience |
| :---: | :---: | :---: |
| <img src="docs/media/ios-work.jpg" width="240" alt="Work tab on iOS in English with profile and published apps" /> | <img src="docs/media/ios-story.jpg" width="240" alt="Rifqa product story on iOS in English" /> | <img src="docs/media/ios-experience.jpg" width="240" alt="Experience tab on iOS in English with roles and company logos" /> |

| Certificate details | Skills | Android in Arabic |
| :---: | :---: | :---: |
| <img src="docs/media/ios-certificate.jpg" width="240" alt="Certificate details sheet on iOS in English" /> | <img src="docs/media/ios-skills.jpg" width="240" alt="Skills tab on iOS in English with brand logos and line icons" /> | <img src="docs/media/android-ar-work.jpg" width="240" alt="Work tab on Android in Arabic with a right-to-left layout" /> |

## What's inside

Four main screens: Work, Experience, Skills and About.

- **Work:** A profile hero with Email me and View CV actions, years of experience and apps shipped. Published apps Nashra, Rifqa and Daftar each open a product story with a walkthrough video and notes on how the app was built.
- **Experience:** Roles with company logos, an Education card with the MUST university seal and GPA, and certificates filtered by All, iOS, Android or Other. Certificate details open in a sheet on phones or a dialog on wide screens, with the certificate image, issue date, skills and a Verify credential link.
- **Skills:** Brand logos and line icons. The most-used tiles keep their text on one line and have equal heights. Column counts adapt to screen width and the user's font size.

All CV content ships with the app. There is no backend. Android and iOS use the MK launcher icon and a native splash screen.

## English and Arabic

Switch languages live in settings. Arabic uses a full right-to-left layout with Latin digits. The language choice is saved between launches.

<img src="docs/media/arabic-rtl.jpg" width="960" alt="Arabic right-to-left interface alongside language and theme settings" />

## Dark and light themes

Choose a theme in settings. The preference is saved between launches.

<img src="docs/media/themes.jpg" width="960" alt="The CV app in dark and light themes" />

## Platforms

The shared UI runs on Android, iOS, desktop (JVM) and web. Web builds target Kotlin/Wasm, with a Kotlin/JS fallback build.

<img src="docs/media/platforms.jpg" width="960" alt="The CV app running side by side on Android, iOS, macOS desktop and web" />

## Tech stack

| Area | Technology |
| --- | --- |
| Language and UI | Kotlin 2.4.20, Compose Multiplatform 1.12.1, Material 3 1.9.0 |
| Build | Gradle 9.8, Android Gradle Plugin 9.1, JVM toolchain 21 |
| Android | compileSdk 37, minSdk 24; app shell in `:androidApp`, shared UI in `:composeApp` |
| iOS | `iosArm64`, `iosSimulatorArm64`; Xcode project in `iosApp/` |
| Desktop and web | JVM, Kotlin/Wasm and Kotlin/JS |
| Navigation | JetBrains Navigation Compose 2.9.2 |
| Lifecycle | AndroidX Lifecycle ViewModel and Runtime Compose 2.11 |
| Images and networking | Coil 3 with Ktor 3 engines per platform: OkHttp/Android, Darwin, Java and JS |
| Preferences | `multiplatform-settings` for saved theme and language choices |
| Dates | `kotlinx-datetime` for years of experience calculated from the career start |

## Project structure

```text
androidApp/                            # Android app shell
iosApp/                                # iOS app and Xcode project
composeApp/src/
├── commonMain/kotlin/com/mif/mahmoudcv/
│   ├── App.kt
│   ├── data/
│   │   ├── CvDataProvider.kt
│   │   ├── ProjectStories.kt
│   │   ├── Strings.kt
│   │   └── SettingsManager.kt
│   ├── domain/model/
│   │   └── ProfileModels.kt
│   ├── presentation/
│   │   ├── MainScreen.kt
│   │   ├── components/                 # Includes Credentials and SettingsBottomSheet
│   │   ├── navigation/
│   │   └── screens/                    # Work, ProjectStory, Experience, Skills, About
│   ├── theme/                         # Color, Type, Theme, SystemBars
│   └── util/
├── androidMain/
├── iosMain/
├── jvmMain/
├── jsMain/
├── wasmJsMain/
└── webMain/
```

## Run it

Use JDK 21 and run the commands from the repository root. Android builds require the Android SDK; iOS builds require Xcode on macOS.

### Android

Install the debug app on a connected device or emulator:

```shell
./gradlew :androidApp:installDebug
```

To build the debug APK:

```shell
./gradlew :androidApp:assembleDebug
```

### Desktop (JVM)

```shell
./gradlew :composeApp:run
```

### Web (Kotlin/Wasm)

```shell
./gradlew :composeApp:wasmJsBrowserDevelopmentRun
```

### Web (Kotlin/JS fallback)

```shell
./gradlew :composeApp:jsBrowserDevelopmentRun
```

### iOS

Open [iosApp/iosApp.xcodeproj](iosApp/iosApp.xcodeproj) in Xcode. Select the `iosApp` scheme and run it on a simulator or device.

## Author

Mahmoud I. Khalil, Senior Mobile Engineer (Android and iOS), Cairo.

- [Portfolio](https://mahmoudibrahimabdulfattah.github.io/)
- [LinkedIn](https://www.linkedin.com/in/mahmoudibrahimabdulfattah/)
- 📧 mahmoudibrahimabdulfattah@gmail.com
