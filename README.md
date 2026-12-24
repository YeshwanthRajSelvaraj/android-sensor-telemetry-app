# Sensor Explorer

Discover available sensors and compare motion readings across axes.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/android-sensor-telemetry-app/releases/tag/lab-1) &middot; [Architecture](#end-to-end-architecture) &middot; [Tech stack](#tech-stack) &middot; [Build and install](#build-and-install)

## End-to-End Architecture

An accelerometer measures acceleration including gravity in m/s². A gyroscope reports angular velocity in rad/s.

```mermaid
flowchart LR
    subgraph UI["Presentation Layer"]
        Ctrl["Start / Stop Controls"]
        Axis["X / Y / Z Axis Telemetry"]
    end
    subgraph Sys["Android Sensor Pipeline"]
        M["MainActivity Lifecycle"]
        SM["SensorManager"]
        SEL["SensorEventListener"]
    end
    Ctrl --> M -->|registerListener| SM --> SEL --> Axis
    Ctrl -->|unregisterListener| SM
```

## Tech Stack

| Layer | Technology |
|---|---|
| **Language** | Java 21 |
| **UI Framework** | XML + Material Components |
| **Core APIs & Libraries** | SensorManager, SensorEventListener, 3-Axis Accelerometer & Gyroscope |
| **Build System** | Gradle Kotlin DSL + JDK 21 |

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SensorApp annotated](docs/SensorApp-annotated.png) | ![SensorApp result](docs/SensorApp-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | 3-Axis Telemetry | Streams real-time X, Y, and Z sensor readings in m/s² or rad/s. |
| **2** | Start / Stop Monitoring | Registers or unregisters SensorEventListener on SensorManager. |


## Build and Install

Use **JDK 21**, Android Studio, and an Android SDK with the target platform installed. Gradle downloads dependencies automatically on the first build, and no API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| `app` | `com.lab.sensorexplorer` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/android-sensor-telemetry-app.git
cd android-sensor-telemetry-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. Connect a physical device or boot an emulator before running `adb`.

## End-to-End Verification

Start readings, rotate the device and compare the axes. Stop updates and verify that the values freeze. Missing hardware and virtual sensors can change the result.

### Verification Checklist

- Record the Android API level, granted runtime permissions, test inputs, expected outcome, and observed behavior.
- Restart the activity or process to confirm state persistence where applicable.
- Distinguish denied permissions or unavailable emulator sensors from application logic errors.

### Source Provenance

Reconstructed from the standalone Android APK using its bytecode and layout resources, with Gradle build files and manifests recreated cleanly.

Debug builds are provided for local testing and verification.

---

If you find this project useful, please consider giving it a ⭐ star!
