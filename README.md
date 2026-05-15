# HastaKala Shop – Micro Sales Analytics (Android)

Modern, dark-themed **Kotlin + Jetpack Compose** app for artisans to record sales and view simple, beautiful analytics.

## Features
- **Home dashboard entry** with gradient action cards
- **Add Sale** with product cards + color chips + gradient “Save Sale”
- **Analytics** with animated **Pie (colors)** + **Bar (products)** charts
- **Income Summary** (Today / This Week / This Month)
- **Room database** + **MVVM** + **real-time updates** via Flow
- Empty-state UI when no sales exist

## Tech stack
- Kotlin, Jetpack Compose, Material 3
- Navigation Compose
- Room (KSP)
- MVVM (ViewModel + StateFlow)

## How to run (Android Studio)
1. Open this folder in Android Studio.
2. Make sure Android Studio has an SDK installed.
3. Create a `local.properties` file (or copy `local.properties.example`) and set `sdk.dir` to your Android SDK path.
4. Sync Gradle and run the `app` configuration.

## CLI build (optional)
If you have Gradle installed:

```bash
gradle :app:assembleDebug
```

## Project structure (high level)
- `app/src/main/java/com/hastakala/shop/data/` Room entity/dao/db + repository
- `app/src/main/java/com/hastakala/shop/ui/viewmodel/` MVVM viewmodels
- `app/src/main/java/com/hastakala/shop/ui/screens/` Home / Add Sale / Analytics / Income screens
- `app/src/main/java/com/hastakala/shop/ui/components/` Reusable UI (cards, buttons, charts)
- `app/src/main/java/com/hastakala/shop/ui/theme/` Dark theme + gradients

