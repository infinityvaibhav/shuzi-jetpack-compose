# Shùzì (数字)

A Jetpack Compose Android application designed to help users learn and practice Chinese numbers through an interactive audio-visual quiz game.

## Gameplay Demo

Check out the game in action!

https://github.com/user-attachments/assets/d1628c9f-529e-4411-a0ad-df2b1e2968cf

*(If the video does not play inline on GitHub, you can view or download it directly from [media/ShuziGame.webm](media/ShuziGame.webm)).*

## Features

* **Bilingual Audio Support:** Integrated Speech Engine to pronounce numbers in both Chinese and English.
* **Interactive Quiz Grid:** Fast-paced number recognition gameplay.
* **Modern UI:** Built entirely using **Jetpack Compose** and Material Design 3.
* **Robust Architecture:** Follows the MVVM (Model-View-ViewModel) design pattern with a clean separation of data and presentation layers.
* **Progress Tracking:** Dynamic game progress bar and game-over summary dialogs.

## Project Structure

* `data/model` - Data models (`GameUiState`, `Option`).
* `data/repository` - Business logic and data providers (`ShuziRepository`).
* `data/speech` - Text-to-Speech (TTS) engine interface for Chinese/English pronunciation.
* `presentation/game` - Composable UI elements (`GameScreen`, `QuizGridView`, `ShuziDisplyView`, etc.).
* `presentation/viewmodel` - State management (`GameViewModel`).

## Getting Started

1. Clone the repository.
2. Open the project in **Android Studio**.
3. Sync the Gradle files.
4. Run the app on an Android emulator or physical device.

---
*Built with ❤️ using Kotlin and Jetpack Compose*

## Support
If you like this project and want to support my work, consider buying me a coffee:

[![Buy Me A Coffee](https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png)](https://www.buymeacoffee.com/infinityvaibhav)

Or via link: [buymeacoffee.com/infinityvaibhav](https://buymeacoffee.com/infinityvaibhav)

