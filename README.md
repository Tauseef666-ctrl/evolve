<div align="center">

<img src="assets/images/logo.png" alt="Evolve Logo" width="150"/>

# Evolve

### Level Up Your Typing. Level Up Your Life.

A gamified typing game that transforms practice into an addictive adventure.
Track your progress, earn achievements, and evolve your skills day by day.

[![Android](https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple?style=flat-square&logo=kotlin)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)](LICENSE)

</div>

---

## About

**Evolve** is a typing game designed to help you improve your typing speed and accuracy while having fun. It combines structured typing practice with gamification elements like levels, progress tracking, celebrations, and motivational quotes to keep you engaged and motivated.

Whether you're a beginner learning to type or an experienced typist looking to sharpen your skills, Evolve provides a rewarding experience that makes practice feel like play.

## Features

- **Typing Practice** - Practice typing with real-time feedback on speed and accuracy
- **Progress Tracking** - Monitor your daily and yearly progress with visual charts
- **Level-Up System** - Earn experience and level up as you improve
- **Celebrations** - Enjoy confetti animations and encouraging messages when you hit milestones
- **Daily Stats** - Track your daily typing performance and streaks
- **Yearly Overview** - Visualize your progress over the entire year
- **Motivational Quotes** - Stay inspired with curated quotes during your practice
- **Sound Effects** - Immersive audio feedback for keystrokes and achievements
- **Backup & Restore** - Never lose your progress with built-in backup support
- **Categories** - Organize your practice sessions by category
- **Offline Mode** - Practice anywhere, no internet required

## Screenshots

<div align="center">

> Screenshots coming soon. Check the [`docs/screenshots/`](docs/screenshots/) folder.

</div>

## Architecture

Evolve is built with modern Android development practices:

```
com.evolve.todo/
├── MainActivity.kt          # Main game screen with typing interface
├── SplashActivity.kt        # Animated splash screen
├── ConfettiView.kt          # Custom confetti celebration animation
├── DataManager.kt           # Data persistence and daily/yearly stats
├── QuoteManager.kt          # Motivational quotes management
├── SoundManager.kt          # Sound effects handling
└── TodoItem.kt              # Data model for practice items
```

### Tech Stack

| Component | Technology |
|-----------|-----------|
| Language | Kotlin |
| UI | Android View Binding + Material Design 3 |
| Architecture | Single Activity |
| Animations | Custom Confetti View |
| Data Storage | SharedPreferences / JSON |
| Theme | Material 3 Dark Theme |
| Min SDK | API 24 (Android 7.0) |

## Getting Started

### Prerequisites

- Android Studio Hedgehog (2023.1) or later
- JDK 17
- Android SDK 34

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/evolve.git
   cd evolve
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select `File > Open`
   - Navigate to the cloned directory

3. **Build and Run**
   - Connect an Android device or start an emulator
   - Click `Run` or press `Shift+F10`

### Download

Download the latest APK from the [Releases](https://github.com/yourusername/evolve/releases) page.

## How to Play

1. **Start** - Launch the app and wait for the splash screen
2. **Type** - Characters appear on screen; type them as quickly and accurately as possible
3. **Progress** - Your WPM (words per minute) and accuracy are tracked in real-time
4. **Level Up** - Earn XP for each practice session and watch your level grow
5. **Celebrate** - Hit milestones and enjoy confetti celebrations
6. **Track** - Check your daily and yearly stats to see how far you've come

## Project Structure

```
evolve/
├── .github/                    # GitHub configuration
│   ├── ISSUE_TEMPLATE/         # Bug report & feature request templates
│   └── workflows/              # CI/CD pipelines
├── app/                        # Android application module
│   └── src/main/
│       ├── java/com/evolve/todo/   # Kotlin source code
│       └── res/                     # Android resources
│           ├── layout/              # XML layouts
│           ├── drawable/            # Vector drawables & backgrounds
│           ├── mipmap-xxxhdpi/      # App icons
│           ├── values/              # Strings, colors, themes
│           └── xml/                 # Configuration files
├── assets/
│   └── images/                 # App logo and marketing assets
├── docs/
│   └── screenshots/            # App screenshots for README
├── gradle/wrapper/             # Gradle wrapper files
├── .gitignore
├── build.gradle                # Root build configuration
├── settings.gradle             # Project settings
├── gradle.properties           # Gradle properties
├── gradlew                     # Gradle wrapper script
├── gradlew.bat                 # Gradle wrapper script (Windows)
├── CONTRIBUTING.md             # Contribution guidelines
├── LICENSE                     # MIT License
└── README.md                   # This file
```

## Roadmap

- [ ] Multiple difficulty levels
- [ ] Custom word lists and themes
- [ ] Multiplayer mode
- [ ] Global leaderboards
- [ ] Typing tests with certificates
- [ ] Widget for quick practice
- [ ] Wear OS companion app

## Contributing

Contributions are welcome! Please read our [Contributing Guidelines](CONTRIBUTING.md) before submitting a pull request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Acknowledgments

- [Material Design 3](https://m3.material.io/) for the beautiful UI components
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-guide.html) for async operations
- All the typists who inspired this project

---

<div align="center">

**Made with passion for better typing**

</div>
