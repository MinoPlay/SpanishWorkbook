# Spanish Workbook

An offline-first Android app built with **Kotlin** and **Jetpack Compose** for practicing **Latin American Spanish** vocabulary by category—both **Spanish → English** and **English → Spanish**—with spoken Spanish pronunciation via Android `TextToSpeech`.

## Features

- **8 curated Latin American Spanish categories** (142 words & phrases with example sentences and phonetic hints):
  - Essentials & Greetings (`Saludos y esenciales`)
  - Food & Drinks (`Comida y bebida`)
  - Travel & Directions (`Viajes y direcciones`)
  - Daily Routine & Home (`Rutina y casa`)
  - Numbers & Time (`Números y tiempo`)
  - Work & Tech (`Trabajo y tecnología`)
  - People & Family (`Personas y familia`)
  - Useful Verbs (`Verbos útiles`)
- **Bidirectional practice:** Toggle between **ES → EN**, **EN → ES**, or **Mixed (ES ↔ EN)** at any time.
- **Two practice modes:**
  - **Flashcards** with tap-to-reveal translations, example sentences, regional Latin American notes, and spaced re-queuing ("Again" vs "Got it").
  - **Multiple-Choice Quiz** with category-matched distractors and instant feedback.
- **Spanish pronunciation audio:** Prefers Latin American voices (`es-MX` → `es-419` → `es-US` → `es-CO` → `es-AR`), with **normal** and **slow** playback, sentence audio, auto-play toggle, and a direct button to install Spanish TTS voice data if missing on the device.
- **Searchable category word lists:** Browse every word, listen to pronunciation, and manually toggle mastery.
- **Local progress tracking:** Mastered words, total reviews, and daily streak persist on-device via `SharedPreferences`.

## Requirements

- JDK 17 or 21 (on macOS with Homebrew: `openjdk@21`)
- Android SDK (`compileSdk 37`, `minSdk 26`, `targetSdk 37`)

## Build & Run

```bash
export JAVA_HOME=/opt/homebrew/opt/openjdk@21/libexec/openjdk.jdk/Contents/Home
export ANDROID_HOME=~/Library/Android/sdk

# Run unit tests
./gradlew testDebugUnitTest

# Build debug APK
./gradlew assembleDebug
```

The APK is generated at:

```
app/build/outputs/apk/debug/app-debug.apk
```

Install onto a connected Android device via `adb`:

```bash
~/Library/Android/sdk/platform-tools/adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## Notes

- Built with AGP `9.5.0`, Gradle `9.8.2`, and the Kotlin Compose compiler plugin (no separate `org.jetbrains.kotlin.android` plugin needed on AGP 9+).
- All vocabulary data is stored locally in `VocabularyData.kt` for instant offline practice and easy customization.
