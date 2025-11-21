# AAHAR-APP

 ![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white&style=for-the-badge)
![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white&style=for-the-badge)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white&style=for-the-badge)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?logo=firebase&logoColor=black&style=for-the-badge)

![Firebase Auth](https://img.shields.io/badge/Firebase_Auth-FFCA28?logo=firebase&logoColor=black&style=flat-square)
![Firestore](https://img.shields.io/badge/Cloud_Firestore-FFA000?logo=firebase&logoColor=black&style=flat-square)

![Google Maps](https://img.shields.io/badge/Google_Maps-4285F4?logo=googlemaps&logoColor=white&style=for-the-badge)
![Google Cloud](https://img.shields.io/badge/Google_Cloud-4285F4?logo=googlecloud&logoColor=white&style=for-the-badge)

![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?logo=androidstudio&logoColor=white&style=for-the-badge)
![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white&style=for-the-badge)
![GitHub](https://img.shields.io/badge/GitHub-000000?logo=github&logoColor=white&style=for-the-badge)
![Git](https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white&style=for-the-badge)

![Material Design](https://img.shields.io/badge/Material_Design-757575?logo=materialdesign&logoColor=white&style=for-the-badge)


## Tech Stack

![Android](https://img.shields.io/badge/Android-3DDC84?logo=android&logoColor=white&style=for-the-badge)
![Java](https://img.shields.io/badge/Java-007396?logo=openjdk&logoColor=white&style=for-the-badge)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?logo=kotlin&logoColor=white&style=for-the-badge)
![Firebase](https://img.shields.io/badge/Firebase-FFCA28?logo=firebase&logoColor=black&style=for-the-badge)
![Firestore](https://img.shields.io/badge/Cloud_Firestore-FFA000?logo=firebase&logoColor=black&style=for-the-badge)
![Google Maps](https://img.shields.io/badge/Google_Maps-4285F4?logo=googlemaps&logoColor=white&style=for-the-badge)
![Gradle](https://img.shields.io/badge/Gradle-02303A?logo=gradle&logoColor=white&style=for-the-badge)
![Android Studio](https://img.shields.io/badge/Android_Studio-3DDC84?logo=androidstudio&logoColor=white&style=for-the-badge)


## Overview

**AAHAR-APP** (from Hindi "Aahar" meaning "nourishment") is an open-source Android application designed to combat food wastage and hunger in India by connecting donors (restaurants, households, events) with recipients (NGOs, orphanages, old-age homes, homeless individuals). Users can donate surplus food or essential items (clothes, books, utensils) via a simple form, with automatic location capture. A real-time "Food Map" shows nearby opportunities, and receivers handle pickups for zero donor effort.

This app promotes sustainable consumption, reduces carbon footprints, and aligns with UN SDGs 2 (Zero Hunger) & 12 (Responsible Production). As of November 2025, it's a functional prototype with 126+ GitHub stars and 56+ forks, ideal for academic projects or NGO deployment.

## Features

- **User Authentication**: Secure email/password login via Firebase.
- **Donation Posting**: Quick form for food/items with auto-location (GeoPoint).
- **Receive Requests**: NGOs post needs; visible on map.
- **Food Map**: Interactive Google Maps showing donations (green markers) & requests (blue).
- **My Pin**: Personal map of your posts.
- **History**: RecyclerView of past donations/requests.
- **Contact & About**: Feedback form & project info with social links.
- **Offline Support**: Firestore caching for low-connectivity areas.

## Tech Stack

| Frontend | Backend | APIs/Tools |
|----------|---------|------------|
| Android (Java 98.5% + Kotlin 1.5%) | Firebase Auth & Firestore | Google Maps SDK, FusedLocationProvider |
| Android Studio, Material Design | NoSQL (Firestore Collections: "user data", "users", "contact data") | Gradle, GitHub |

- **Min SDK**: 21 (Android 5.0+)
- **Target SDK**: 34 (Android 14)

## Installation & Setup

### Prerequisites
- Android Studio (Koala 2024.1.1 or later)
- Firebase Account (free tier)
- Google Maps API Key (enable Maps SDK for Android)

git clone https://github.com/Rohith0750/Aahar-App
cd aahar-app


2. **Open in Android Studio**:
- Import as Gradle project.

3. **Configure Firebase**:
- Go to [Firebase Console](https://console.firebase.google.com).
- Create a new project or use existing.
- Add Android app (package: `com.example.aahar_app`).
- Download `google-services.json` → Place in `app/` folder.
- Enable Authentication (Email/Password) & Firestore Database.

4. **Google Maps Setup**:
- Get API Key from [Google Cloud Console](https://console.cloud.google.com).
- Enable "Maps SDK for Android" & "Location Services".
- Add to `AndroidManifest.xml`:
  ```xml
  <meta-data android:name="com.google.android.geo.API_KEY" android:value="YOUR_API_KEY"/>

  <uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.INTERNET" />


android.permission.INTERNET" />


## Build & Run:
Sync Gradle → Build → Run on emulator/device.


## Dependencies (auto via Gradle)

Firebase: com.google.firebase:firebase-auth:22.3.1, com.google.firebase:firebase-firestore:24.10.3
Google Maps: com.google.android.gms:play-services-maps:18.2.0
Material: com.google.android.material:material:1.11.0

## Usage

Launch: Splash → Landing Page.
Register/Login: Create or sign in.
Dashboard: Tap cards to Donate, Receive, View Map, etc.
Donate: Fill form → Submit → Appears on map.
Browse Map: Zoom to find nearby pins; contact via phone in marker info.
Track History: View your posts.


## Contributing

Fork the repo.
Create a feature branch (git checkout -b feature/AmazingFeature).
Commit changes (git commit -m 'Add some AmazingFeature').
Push (git push origin feature/AmazingFeature).
Open Pull Request.

## We're looking for:

Bug fixes
Multilingual support
Notification integration
iOS/Web versions

See CONTRIBUTING.md for details.

Let's fight hunger together! 🌾🍲

# Last Updated: November 21, 2025
Version: 1.0.0



