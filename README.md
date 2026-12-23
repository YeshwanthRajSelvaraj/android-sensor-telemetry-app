# Sensor Explorer

Discover available sensors and compare motion readings across axes.

[Download debug APKs](https://github.com/YeshwanthRajSelvaraj/sensor-explorer-android-app/releases/tag/lab-1) · [Build instructions](#build-and-install) · [Lab exercise](#lab-exercise)

## How it works

An accelerometer measures acceleration including gravity in m/s². A gyroscope reports angular velocity in rad/s.

\`\`\`mermaid
flowchart TD
    A["Start monitoring"] -->|User input| B["SensorManager registration"]
    B -->|Process| C["SensorEventListener callbacks"]
    C -->|Render or dispatch| D["Axis values and sensor list"]
    classDef input fill:#dbeafe,stroke:#2563eb,color:#172554
    classDef core fill:#f1f5f9,stroke:#475569,color:#0f172a
    classDef result fill:#ccfbf1,stroke:#0f766e,color:#134e4a
    class A input
    class B,C core
    class D result
\`\`\`

## Build and install

Use JDK 21, Android Studio and an Android SDK. Install the SDK platform listed below, accept its licenses and set ANDROID_HOME. Gradle downloads dependencies on the first build. No API key is required for the default build.

| Module | Application ID | Minimum API | Compile API | Source |
|---|---|---|---|---|
| app | \`com.lab.sensorexplorer\` | 24 | 36.1 | [Java](app/src/main/java) |

\`\`\`sh
git clone https://github.com/YeshwanthRajSelvaraj/sensor-explorer-android-app.git
cd sensor-explorer-android-app
./gradlew assembleDebug testDebugUnitTest
adb install -r app/build/outputs/apk/debug/app-debug.apk
\`\`\`

On Windows use \`gradlew.bat\` instead of \`./gradlew\`. Connect one test device or boot an emulator before running adb. Locally generated debug keys can differ from the release key. Uninstalling a mismatched build removes its local data.

## Lab exercise

Start readings, rotate the device and compare the axes. Stop updates and verify that the values freeze. Missing hardware and virtual sensors can change the result.

### Evaluation

Record the Android API level, permissions, inputs, expected result and observed result. Repeat after restarting the activity. Distinguish a denied permission or unavailable sensor from a computation error. Gradle reports NO-SOURCE when a module has no unit tests.

### Source provenance

Reconstructed from the supplied Android lab APK using its Java bytecode and layout resources. Build files and manifest were recreated. Styling and implementation details can differ from the original APK.

The exercise follows the problem, implementation and evaluation format of the 24CYS284 Android Application Development mid-semester and end-semester lab materials. Debug builds are for testing.
