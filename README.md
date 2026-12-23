<div align="center">

<img src="assets/images/logo.png" alt="Evolve logo" width="120"/>

# Evolve

### What will you improve today?

**A gamified self-improvement todo app for Android.** Set goals across Mental, Physical, Social, and Study, earn XP for completing tasks, level up with confetti, and track streaks and weekly progress — fully offline.

[![Android](https://img.shields.io/badge/Platform-Android%207.0%2B-green?style=flat-square&logo=android)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin%201.9-purple?style=flat-square&logo=kotlin)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)](LICENSE)

[![Download APK](https://img.shields.io/badge/Download-Latest%20APK-4ECDC4?style=for-the-badge&logo=android&logoColor=white)](https://github.com/Tauseef666-ctrl/evolve/releases/latest)
[![Report a Bug](https://img.shields.io/badge/Report%20a%20Bug-FF6B6B?style=for-the-badge&logo=github&logoColor=white)](https://github.com/Tauseef666-ctrl/evolve/issues/new?template=bug_report.md)
[![Contributing](https://img.shields.io/badge/Contributing-Guide-96CEB4?style=for-the-badge&logo=github&logoColor=white)](CONTRIBUTING.md)
[![Good First Issues](https://img.shields.io/badge/Good%20First-Issues-45B7D1?style=for-the-badge&logo=github&logoColor=white)](docs/GOOD_FIRST_ISSUES.md)

<img src="docs/screenshots/main.png" alt="Evolve main screen: category chips, daily and yearly progress, XP level, quote card, and task list" width="720"/>

</div>

---

## Who It's For

- **Habit builders** who want a lightweight, offline Android todo list that rewards consistency with XP, levels, and streaks.
- **Students and self-improvement folks** organizing goals across Mental, Physical, Social, and Study.
- **Android and Kotlin learners** looking for a small, dependency-light sample app built with XML layouts, View Binding, RecyclerView, and Material 3.

## About

**Evolve** is a gamified todo list app built around one simple question: _What will you improve today?_

It's not just a checklist. Every task you complete earns XP based on its difficulty. Fill the bar and you level up — with confetti. Track your daily progress, see your streak, view weekly growth reports, and get inspired by a quote of the day every time you open the app.

Evolve is a constant reminder that you need to upgrade yourself as a human being. Open it every day. Add tasks that matter. Complete them. Evolve.

## Features

### Core

- **Category-Based Tasks** — Organize goals into Mental, Physical, Social, and Study, with an All filter
- **Task Difficulty Levels** — Easy (+10 XP), Medium (+25 XP), Hard (+50 XP)
- **Level-Up System** — Earn XP for every completed task; fill the bar (`level × 50` XP) and level up with a confetti celebration
- **Progress Tracking** — Daily status plus a year-progress line showing the day of the year and percentage
- **Streak Tracking** — Counts consecutive active days and stores your longest streak

### Reports & Stats

- **Weekly Report** — Tasks completed, XP earned, average per day, best day, and category breakdown
- **Share Stats** — Share your level and completed task count through the Android share sheet

### Experience

- **Confetti Celebrations** — Custom `ConfettiView` bursts when you hit a new level
- **Motivational Quotes** — A quote of the day card on the main screen, picked from a bundled list in `QuoteManager`
- **Sound Effects** — Synthesized tones for completing tasks, adding tasks, and leveling up (no audio files needed)
- **Offline** — Works completely offline with no network permissions

## How It Works

1. **Open the app** — Animated splash with the logo and app name, then the main screen
2. **Pick a category** — Choose from Mental, Physical, Social, or Study (or All)
3. **Set difficulty** — Tap the E/M/H badge to choose Easy, Medium, or Hard
4. **Add a task** — Type what you want to improve and tap add
5. **Complete it** — Tap the check circle to mark it done, earn XP, and clear it from the list
6. **Level up** — Fill your XP bar and get a confetti celebration
7. **Check reports** — Tap "Weekly Report" to see your growth stats
8. **Come back tomorrow** — Keep your streak alive. New day, new tasks, new quote.

## Screenshots

The image above is captured from the app running on an Android emulator.

## Architecture

```
com.evolve.todo/
├── MainActivity.kt          # Main screen: todo list, categories, difficulty, progress, share
├── SplashActivity.kt        # Animated splash (logo + app name), then launches MainActivity
├── TodoAdapter.kt           # RecyclerView adapter with difficulty badges and category tags
├── ConfettiView.kt          # Custom confetti animation on level-up
├── DataManager.kt           # JSON persistence, streak, weekly/monthly reports
├── QuoteManager.kt          # Daily quote engine (365 quotes)
├── SoundManager.kt          # Synthesized sound effects for interactions
└── TodoItem.kt              # Data model with difficulty, category, timestamps
```

### Tech Stack

| Component    | Technology                                                                             |
| ------------ | -------------------------------------------------------------------------------------- |
| Language     | Kotlin 1.9.22                                                                          |
| UI           | Android Views (XML layouts), View Binding, RecyclerView, Material Design 3             |
| Theme        | Material 3 dark theme                                                                  |
| Animations   | Custom `ConfettiView` + view animations on splash                                      |
| Data Storage | SharedPreferences + JSON file in internal storage (`filesDir/evolve_data.json`)        |
| Build        | Gradle 8.2 wrapper, Android Gradle Plugin 8.2.2, JDK 17                                |
| SDK          | minSdk 24, compileSdk / targetSdk 34                                                   |
| CI           | GitHub Actions: `./gradlew assembleRelease` on push/PR (`.github/workflows/build.yml`) |

### App Screens

| Screen             | Description                                                                                                              |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------ |
| Splash             | Logo fade-in and app title, then transitions to Main                                                                     |
| Main               | Category filter chips, difficulty badge, todo input, quote card, progress, streak badge, share and weekly report buttons |
| Difficulty Dialog  | Select Easy/Medium/Hard with XP preview                                                                                  |
| Celebration Dialog | Confetti animation, level-up message, share button                                                                       |
| Stats Dialog       | Weekly report with totals, average, best day, and category breakdown                                                     |

## Getting Started

### Prerequisites

- JDK 17
- Android SDK Platform 34 (Android Studio Hedgehog 2023.1 or later includes this)
- Gradle 8.2 is included via the wrapper — no separate install needed

### Quick Start

1. **Clone the repository**

   ```bash
   git clone https://github.com/Tauseef666-ctrl/evolve.git
   cd evolve
   ```

2. **Build and run**
   - **Android Studio:** open the folder, connect a device or start an emulator, then click **Run**.
   - **Command line:**
     ```bash
     export ANDROID_HOME="$HOME/Android/Sdk"
     ./gradlew assembleDebug
     adb install -r app/build/outputs/apk/debug/app-debug.apk
     adb shell am start -n com.evolve.todo/.SplashActivity
     ```

3. **Release build (optional)**
   ```bash
   ./gradlew assembleRelease
   ```
   The APK is written to `app/build/outputs/apk/release/app-release.apk`. Release signing reads `KEYSTORE_PATH`, `KEYSTORE_PASSWORD`, `KEY_ALIAS`, and `KEY_PASSWORD` from the environment; if no keystore is found it falls back to the debug keystore for local builds (see `app/build.gradle`).

### Download

Download the latest APK from the [Releases](https://github.com/Tauseef666-ctrl/evolve/releases/latest) page (current release: [v1.1.0](https://github.com/Tauseef666-ctrl/evolve/releases/tag/v1.1.0)).

## Project Structure

```
evolve/
├── .github/
│   ├── ISSUE_TEMPLATE/
│   │   ├── bug_report.md
│   │   └── feature_request.md
│   └── workflows/
│       └── build.yml
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/evolve/todo/
│       │   ├── MainActivity.kt
│       │   ├── SplashActivity.kt
│       │   ├── ConfettiView.kt
│       │   ├── DataManager.kt
│       │   ├── QuoteManager.kt
│       │   ├── SoundManager.kt
│       │   ├── TodoAdapter.kt
│       │   └── TodoItem.kt
│       └── res/
│           ├── layout/          # main, splash, todo item, celebration, difficulty, stats
│           ├── drawable/        # backgrounds, circles, progress bars, chips, badges, icons
│           ├── mipmap-xxxhdpi/  # app icons
│           └── values/          # strings, colors, themes
├── assets/images/               # logo, logo_round
├── docs/
│   ├── GOOD_FIRST_ISSUES.md     # starter issues for new contributors
│   ├── screenshots/main.png     # real app screenshot
│   └── social-preview.png       # 1280x640 repository social preview
├── .gitignore
├── build.gradle
├── settings.gradle
├── gradle.properties
├── CONTRIBUTING.md
├── LICENSE
└── README.md
```

## Roadmap

- [x] Category-based tasks (Mental, Physical, Social, Study)
- [x] Task difficulty levels (Easy/Medium/Hard) with XP rewards
- [x] XP, level-up celebration, and confetti
- [x] Streak tracking (current and longest streak)
- [x] Weekly report and share stats
- [ ] Monthly report UI (report calculation already exists in `DataManager`)
- [ ] Daily reminders / notifications
- [ ] Widget for quick task completion
- [ ] Wear OS companion
- [ ] Custom tags and subtasks
- [ ] Light theme option

## Contributing

Contributions are welcome! Please read our [Contributing Guidelines](CONTRIBUTING.md) and check [Good First Issues](docs/GOOD_FIRST_ISSUES.md) for starter tasks.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'feat: add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request against `main`

## License

This project is licensed under the MIT License — see the [LICENSE](LICENSE) file for details.

---

<div align="center">

**Made with passion for self-evolution**

</div>

<!--
Maintainer note: docs/social-preview.png is 1280x640. Upload it manually in
GitHub: Settings -> General -> Social preview (GitHub has no API for this).
-->
