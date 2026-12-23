# Sensor Explorer

Discover available sensors and compare motion readings across axes.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/sensor-explorer-android-app/releases/tag/lab-1) &middot; [Build instructions](#build-and-install) &middot; [End-to-end verification](#end-to-end-verification)

## End-to-End Architecture

An accelerometer measures acceleration including gravity in m/s². A gyroscope reports angular velocity in rad/s.

```mermaid
flowchart TD
    A["Start monitoring"] -->|User Input / Trigger| B["SensorManager registration"]
    B -->|Validation & Processing| C["SensorEventListener callbacks"]
    C -->|Persistence / System Output| D["Axis values and sensor list"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
```

## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SensorApp annotated](docs/SensorApp-annotated.png) | ![SensorApp result](docs/SensorApp-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | 3-Axis Telemetry | Streams real-time X, Y, and Z sensor readings in m/s² or rad/s. |
| **2** | Start / Stop Monitoring | Registers or unregisters SensorEventListener on SensorManager. |


## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | `com.lab.sensorexplorer` | 24 | 36.1 | [Java](app/src/main/java) |

```sh
git clone https://github.com/YeshwanthRajSelvaraj/sensor-explorer-android-app.git
cd sensor-explorer-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows use `gradlew.bat` instead of `./gradlew`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## End-to-End Verification

Start readings, rotate the device and compare the axes. Stop updates and verify that the values freeze. Missing hardware and virtual sensors can change the result.

### Verification Checklist

Record the Android API level, granted permissions, test inputs, expected result, and observed result. Repeat after restarting the activity to confirm state persistence. Distinguish a denied permission or unavailable sensor from a logic error. Gradle reports `NO-SOURCE` when a module has no unit tests.

### Source Provenance

Reconstructed from the standalone Android APK using its Java bytecode and layout resources, with build files and manifest recreated cleanly.

Debug builds are provided for local testing and verification.
