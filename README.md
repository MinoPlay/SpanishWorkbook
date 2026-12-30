# Spanish Workbook

An offline-first Android app built with **Kotlin** and **Jetpack Compose** for practicing **Mexican Spanish (`es-MX`)** vocabulary by category—both **Spanish → English** and **English → Spanish**—with spoken pronunciation via Android `TextToSpeech`.

## Features

- **12 built-in Mexican Spanish categories + My Custom Words** (214 built-in words & phrases + unlimited custom words/phrases):
  - Checking In & Your Day (`¿Cómo te fue?`)
  - Feelings & Moods (`Cómo te sientes`)
  - Partner & Affection (`Con mi pareja`)
  - My Custom Words (`Mis palabras y frases`)
  - Essentials & Greetings (`Saludos y esenciales`)
  - Food & Drinks (`Comida y bebida`)
  - Travel & Directions (`Viajes y direcciones`)
  - Daily Routine & Home (`Rutina y casa`)
  - Numbers & Time (`Números y tiempo`)
  - Work & Tech (`Trabajo y tecnología`)
  - People & Family (`Personas y familia`)
  - Useful Verbs (`Verbos útiles`)
  - Mexican Expressions (`Modismos mexicanos`)
- **Custom words & phrases:** Add your own Spanish/English words or phrases directly into any category (or **My Custom Words**), preview pronunciation before saving, delete custom entries anytime, and practice them seamlessly in Flashcards and Quizzes.
- **Bidirectional practice:** Toggle between **ES → EN**, **EN → ES**, or **Mixed (ES ↔ EN)** at any time.
- **Two practice modes:**
  - **Flashcards** with tap-to-reveal translations, example sentences, Mexico usage notes, and spaced re-queuing ("Again" vs "Got it").
  - **Multiple-Choice Quiz** with category-matched distractors and instant feedback.
- **Mexican Spanish pronunciation audio:** Strictly prioritizes **`es-MX`** (even online over other offline locales), accurately displays the active voice locale (never mislabeling a fallback voice), offers **normal** and **slow** playback, sentence audio, auto-play toggle, and a direct button to install Mexican Spanish TTS voice data.
- **Searchable category word lists:** Browse every word, listen to pronunciation, and manually toggle mastery.
- **Local progress tracking:** Mastered words, total reviews, and daily streak persist on-device via `SharedPreferences`.

## Download APK

Every push to `main` touching app or Gradle files runs unit tests, builds a consistently signed release APK (`1.0.<run_number>`), and publishes it to [GitHub Releases](https://github.com/MinoPlay/SpanishWorkbook/releases/latest) as **`SpanishWorkbook.apk`** — so new versions install directly over older ones without losing saved progress.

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
