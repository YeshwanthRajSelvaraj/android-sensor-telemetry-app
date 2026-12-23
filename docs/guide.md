## Annotated UI Walkthrough

Each numbered red circle highlights the interactive component and its role in the end-to-end flow.
| Annotated Screen | Result State |
|---|---|
| ![SensorApp annotated](docs/SensorApp-annotated.png) | ![SensorApp result](docs/SensorApp-result.png) |

| Step | Component | Behavior |
|---|---|---|
| **1** | 3-Axis Telemetry | Streams real-time X, Y, and Z sensor readings in m/s² or rad/s. |
| **2** | Start / Stop Monitoring | Registers or unregisters SensorEventListener on SensorManager. |

