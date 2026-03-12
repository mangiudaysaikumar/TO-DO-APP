# Flow To-Do App

A simple and robust Android To-Do application built using modern Android development practices.

## Features
* **CRUD Operations:** Create, Read, Update, and Delete your tasks.
* **Persistent Storage:** Tasks are saved locally using **Room Database**.
* **Modern UI:** Built fully with **Jetpack Compose** following Material 3 guidelines.
* **Architecture:** Follows MVVM architecture with **ViewModel** and **LiveData**.

## Tech Stack
* **Kotlin**
* **Jetpack Compose** (Declarative UI)
* **Room Database** (Local Persistence/SQLite wrapper)
* **ViewModel & LiveData** (State Management & Lifecycle)
* **Coroutines/Flow** (Asynchronous operations)

## Instructions to Run

### Method 1: Using Android Studio (Recommended)
1. Open **Android Studio**.
2. Click on **File > Open** and select the root directory of this repository.
3. Android Studio will automatically sync the Gradle files and download the necessary dependencies (including the Gradle Wrapper).
4. Connect your Android device or start an Emulator.
5. Click the green **Run 'app'** button (Shift + F10) in the top toolbar to build and install the APK on your device.

### Method 2: Command Line (if Gradle is available)
If you have gradle installed locally:
1. Open terminal at the project root.
2. Run `gradle assembleDebug` to build the debug APK.
3. Find the APK at `app/build/outputs/apk/debug/app-debug.apk`.
