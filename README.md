# WordWise – English Vocabulary Learning App

WordWise is an educational Android application designed to help secondary school students improve their English vocabulary through interactive learning and quizzes.

## Overview

The app follows a simple learning cycle:

**Learn → Practise → Feedback → Track Progress**

Students can learn vocabulary using definitions and examples, practise through multiple-choice questions, receive immediate feedback, and track their quiz performance over time.

## Main Features

- Interactive vocabulary quizzes
- Multiple difficulty levels: Easy, Medium, and Hard
- Customisable question count
- Word definitions, parts of speech, and examples
- Immediate feedback after answering questions
- Progress and quiz statistics
- Persistent quiz results using Room Database
- Settings for difficulty, question count, dark mode, and sound effects
- Responsive Material 3 user interface
- External dictionary API for vocabulary data

## Technologies Used

- **Kotlin**
- **Jetpack Compose**
- **Material Design 3**
- **Android Navigation**
- **ViewModel**
- **Repository Pattern**
- **Koin** for dependency injection
- **Retrofit** for API communication
- **Kotlin Serialization** for JSON data
- **Room Database** for quiz results
- **DataStore Preferences** for user settings
- **JUnit** for unit testing

## External API

WordWise uses the Dictionary API to retrieve vocabulary information, including definitions, parts of speech, and example sentences.

API: https://api.dictionaryapi.dev/

## Architecture

The application follows a modern Android architecture using:

**Compose UI → ViewModel → Repository → API / Database**

Koin is used for dependency injection, while Room provides persistent storage for quiz results and DataStore is used for user preferences.

## Testing

The project includes unit tests for quiz accuracy calculations.

The current test suite covers:

- Correct percentage calculation
- Perfect score
- Zero score
- Half score

All current unit tests pass successfully.

## How to Run

1. Clone or download this repository.
2. Open the project in Android Studio.
3. Allow Gradle to sync and download the required dependencies.
4. Run the application on an Android emulator or compatible Android device.

## Version Control

GitHub is used to manage the project throughout development. Regular commits were made to record major development stages, including UI development, navigation, API integration, database integration, settings functionality, dependency injection, and testing.
