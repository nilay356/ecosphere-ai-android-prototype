# EcoSphere AI — Android Prototype

Eco-lifestyle Android app prototype ("Save Earth Together"): home cards for
EcoMind AI, Waste2Worth, FoodSaver, EcoQuest, and Carbon Tracker, with
manual activity logging into running totals.

> Status: UI prototype. The Scan screen is a placeholder (button does
> nothing), there is no camera/AI yet, and activity data is kept in memory
> only (lost on restart — no persistence/database yet).

## Stack

Kotlin, Jetpack Compose (BOM 2025.08.00), Navigation Compose,
lifecycle-viewmodel-compose. Java 21 toolchain; compileSdk/targetSdk 37
(requires a recent Android SDK/AGP).

## Run

Open in Android Studio, or:

```bash
./gradlew assembleDebug
```
