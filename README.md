# HealthMate – Personal Health Tracking App

### A Simple Android Application for Personal Health Management

## 📌 About the Project

HealthMate is an Android-based personal health tracking application developed using Android Studio. It helps users record and manage their basic health information, track daily physical activity, and view their health records in one place.

The application provides a simple and user-friendly interface to make basic health monitoring easier.

## ✨ Features

- **Home Dashboard:** Provides access to all major application features and health information.
- **Add Health Records:** Allows users to enter their heart rate, blood pressure, and weight.
- **Activity Tracker:** Calculates activity results based on entered steps and walking distance.
- **Health History:** Displays previously saved health records.
- **Statistics:** Shows the total number of health records and the latest recorded health information.
- **Local Data Storage:** Stores health records locally using an SQLite database.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Application Development |
| XML | User Interface Design |
| Android Studio | Development Environment |
| SQLite | Local Database Management |
| Gradle | Project Build System |
| RecyclerView | Displaying Health Records |

## 📱 Application Modules

1. **Home Screen** – Main dashboard and navigation.
2. **Add Health Record** – Enter and save health information.
3. **Activity Tracker** – Calculate steps, distance, and estimated calories.
4. **Health History** – View previously saved health records.
5. **Statistics** – View health record summaries.

## 📂 Project Structure

```text
HealthMate/
│
├── app/
│   └── src/
│       └── main/
│           ├── java/
│           │   └── com/example/healthmate/
│           │       ├── MainActivity.java
│           │       ├── AddHealthActivity.java
│           │       ├── ActivityTrackerActivity.java
│           │       ├── HistoryActivity.java
│           │       ├── StatisticsActivity.java
│           │       ├── DatabaseHelper.java
│           │       ├── HealthRecord.java
│           │       └── HealthAdapter.java
│           │
│           ├── res/
│           │   ├── drawable/
│           │   ├── layout/
│           │   ├── mipmap/
│           │   └── values/
│           │
│           └── AndroidManifest.xml
│
├── build.gradle
├── settings.gradle
└── README.md
```

## ⚙️ Requirements

- Android Studio
- Android SDK
- Java 11
- Minimum Android Version: Android 7.0 (API 24)
- An Android Emulator or Physical Android Device

## 🚀 How to Run the Project

Follow these steps to run HealthMate:

1. Clone or download this repository.
2. Open Android Studio.
3. Select **Open** and choose the HealthMate project folder.
4. Wait for Gradle Sync to complete.
5. Connect an Android device or start an emulator.
6. Click the **Run** button in Android Studio.
7. The application will launch on your device.

## 🗄️ Database Management

HealthMate uses SQLite for local data storage.

The application stores the following information:

- Heart Rate
- Blood Pressure
- Weight
- Record Date

Users can save health records and view their previously stored information through the Health History section.

## 🎯 Project Objectives

The main objectives of HealthMate are:

- To understand Android application development.
- To implement user interface design using XML.
- To use Java for application functionality.
- To implement local database operations using SQLite.
- To understand activity navigation and data handling.
- To develop a practical health tracking application.

## ⚠️ Disclaimer

HealthMate is an educational project developed for basic health record management and learning purposes. It is not a medical application and does not provide medical diagnosis or professional medical advice.



---
