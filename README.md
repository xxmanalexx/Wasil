# Wasel Oman

**Wasel Oman** is a simple Android delivery app for Oman where users can either request a delivery or deliver an item. The app uses map-based pickup and drop-off selection and calculates delivery price based on distance. Deliveries up to 20 km cost 2 OMR, and every extra kilometer costs 50 baisa.

## Features

- Clean splash and home experience
- Two clear user choices:
  - **Request Delivery**
  - **Deliver Item**
- Map-based pickup and drop-off selection with Google Maps
- Marker placement for both points
- Reverse geocoding (best effort) to show selected addresses
- Automatic distance calculation (straight-line estimate)
- OMR price calculation with reusable utility
- Request validation with helpful messages
- Delivery summary confirmation screen
- Driver jobs list with dummy local data
- Job details and accept flow with success dialog
- MVVM + Repository architecture using `StateFlow`
- Light and dark theme support

## Tech Stack

- **Kotlin**
- **Jetpack Compose** + **Material 3**
- **MVVM Architecture**
- **Navigation Compose**
- **Coroutines + StateFlow**
- **Google Maps Compose**

## Project Structure

```text
com.waseloman
├── data
├── model
├── repository
├── ui
│   ├── components
│   ├── navigation
│   ├── screens
│   └── theme
├── utils
└── viewmodel
```

## Pricing Logic

Implemented in `PriceCalculator.kt`:

- If distance `<= 20 km`: **2.000 OMR**
- If distance `> 20 km`: **2.000 OMR + ((distance - 20) * 0.050)**
- Rounded to **3 decimal places**

Examples:

- 10 km → 2.000 OMR
- 20 km → 2.000 OMR
- 21 km → 2.050 OMR
- 25 km → 2.250 OMR

## Screens

- SplashScreen
- HomeScreen
- RequestDeliveryScreen
- MapPickerScreen
- DeliverySummaryScreen
- DriverJobsScreen
- JobDetailsScreen

## Setup Instructions

1. Open in **Android Studio** (Hedgehog or newer recommended).
2. Let Gradle sync.
3. Add your Google Maps API key (see section below).
4. Run the app on emulator/device.

## Add Google Maps API Key

This project uses `manifestPlaceholders` in `app/build.gradle.kts`:

```kotlin
manifestPlaceholders["MAPS_API_KEY"] = "YOUR_GOOGLE_MAPS_API_KEY"
```

Replace it with your key, or (recommended) load from `local.properties` and inject via Gradle.

## MVP Notes

- Backend/authentication/payment are intentionally omitted.
- Driver jobs are local dummy data for fast MVP iteration.
- Distance uses device location utilities for a straight-line estimate in this version.

## Future Improvements

- Real route distance and ETA via Directions API
- Real backend with live jobs and persistence
- Driver/user authentication
- Push notifications for new/accepted jobs
- In-app chat and call masking
- Better Oman address formatting and place search
- Unit/UI tests and CI pipeline

