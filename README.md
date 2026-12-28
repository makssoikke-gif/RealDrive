# RealDrive

Offline-first mobile driving sandbox. Initial target: Amsterdam, Netherlands.
The first milestone is an Android ARM64 application shell with a C++20 engine
core connected through JNI.

## Current milestone

**0.1 — Android/JNI bootstrap**

- Kotlin Android application
- C++20 shared library built with CMake
- Lifecycle-safe native create/update/destroy calls
- GitHub Actions Debug APK build

This milestone is a native-engine bootstrap, not yet a playable 3D scene.
The current activity uses a simple text view; rendering and a native graphics
surface are introduced in the next milestone.

## Build requirements

- JDK 17
- Android SDK Platform 35
- Android NDK 27.2.12479018
- CMake 3.22.1
- Android Gradle Plugin 8.9.2 / Gradle 8.11.1

## Build Debug APK

```bash
./gradlew :android:app:assembleDebug
```

APK output:

`android/app/build/outputs/apk/debug/app-debug.apk`

The initial build targets `arm64-v8a` (Snapdragon devices).

## Planned engine modules

- `rd_core` — lifecycle, timing, configuration
- `rd_platform` — Android platform and input
- `rd_renderer` — Filament renderer
- `rd_physics` — Jolt Physics integration
- `rd_vehicle` — vehicle dynamics
- `rd_traffic` — CPU traffic simulation
- `rd_world` — world data and coordinates
- `rd_streaming` — offline world-pack streaming
- `rd_ai` — route planning and driving behavior
- `rd_audio` — spatial audio
- `rd_gameplay` — player, camera, interaction

## World data and licensing

The Amsterdam world builder will use appropriately licensed source data,
including OpenStreetMap and 3DBAG, with attribution and license metadata
inside every offline world pack. Do not scrape or redistribute Google
Photorealistic 3D Tiles as offline game assets.

## Repository layout

- `android/` — Android application and JNI entry point
- `native/core/` — portable C++ engine core
- `assets/` — runtime assets (added in later milestones)
- `config/` — device and graphics profiles (added in later milestones)
- `.github/workflows/` — CI builds
