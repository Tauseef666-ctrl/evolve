<div align="center">

<img src="assets/images/logo.png" alt="Evolve Logo" width="150"/>

# Evolve

### Your Daily Reminder to Level Up as a Human.

A self-improvement todo app that gamifies personal growth.
Set goals, complete tasks, earn XP, level up, and evolve into the best version of yourself — one day at a time.

[![Android](https://img.shields.io/badge/Platform-Android-green?style=flat-square&logo=android)](https://developer.android.com)
[![Kotlin](https://img.shields.io/badge/Language-Kotlin-purple?style=flat-square&logo=kotlin)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue?style=flat-square)](LICENSE)

</div>

---

## About

**Evolve** is a gamified todo list app designed to push you toward constant self-improvement. It's not just a checklist — it's a system that reminds you daily that you need to upgrade yourself as a human being.

Add the tasks that matter to your growth — read more, exercise, learn a skill, meditate, drink water, anything that makes you better. Complete them, earn XP, watch your level rise, and get celebrated with confetti when you hit milestones. Over time, you'll see your progress tracked daily and across the entire year.

Evolve turns the boring act of making to-do lists into an addictive loop of self-improvement. Every task completed is a step forward. Every level up is proof that you're evolving.

## Features

- **Todo List with Purpose** - Add tasks that actually matter to your personal growth
- **Level-Up System** - Earn XP for every task you complete; level up as you grow
- **Confetti Celebrations** - Hit a milestone? Enjoy a burst of confetti and an encouraging message
- **Daily Progress Tracking** - See how much you've done each day with a visual progress bar
- **Yearly Overview** - Visualize your entire year of growth at a glance
- **Motivational Quotes** - Stay inspired with curated quotes that push you forward
- **Sound Effects** - Satisfying audio feedback for every achievement
- **Backup & Restore** - Never lose your progress; export and import your data
- **Categories** - Organize your tasks by area of life: health, learning, career, habits
- **Dark Theme** - Easy on the eyes, built for daily use
- **Offline Mode** - Works anywhere, no internet needed

## How It Works

1. **Add Tasks** - Think about what you want to improve. Add it as a todo item.
2. **Complete & Earn** - Check off tasks as you finish them. Earn XP for each one.
3. **Level Up** - Fill your XP bar and watch your level climb. Hit a new level? Confetti time.
4. **Track Progress** - Check your daily and yearly stats to see how far you've come.
5. **Stay Inspired** - Read a motivational quote. Remind yourself why you started.
6. **Repeat** - Come back tomorrow. Do it again. Evolve.

## Screenshots

<div align="center">

> Screenshots coming soon. Check the [`docs/screenshots/`](docs/screenshots/) folder.

</div>

## Architecture

Evolve is built with modern Android development practices:

```
com.evolve.todo/
├── MainActivity.kt          # Main screen with todo list and progress
├── SplashActivity.kt        # Animated splash screen
├── ConfettiView.kt          # Custom confetti celebration animation
├── DataManager.kt           # Data persistence, daily stats & backups
├── QuoteManager.kt          # Motivational quotes engine
├── SoundManager.kt          # Sound effects for interactions
└── TodoItem.kt              # Data model for growth tasks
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
   git clone https://github.com/Tauseef666-ctrl/evolve.git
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

Download the latest APK from the [Releases](https://github.com/Tauseef666-ctrl/evolve/releases) page.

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
├── .gitignore
├── build.gradle                # Root build configuration
├── settings.gradle             # Project settings
├── gradle.properties           # Gradle properties
├── CONTRIBUTING.md             # Contribution guidelines
├── LICENSE                     # MIT License
└── README.md                   # This file
```

## Roadmap

- [ ] Multiple difficulty tiers for tasks
- [ ] Custom habit categories and tags
- [ ] Streak tracking with reminders
- [ ] Weekly/monthly growth reports
- [ ] Share your progress with friends
- [ ] Widget for quick task completion
- [ ] Wear OS companion for on-the-go check-ins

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
- Every person who decided they wanted to be better than yesterday

---

<div align="center">

**Made with passion for self-improvement**

</div>
