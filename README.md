# FRC Tank Chassis

A simple FRC tank chassis program written in Java for WPILib 2026.

## Hardware

- 4x CIM motors
- 4x REV Robotics SPARK MAX motor controllers
- 1x joystick or compatible USB controller

## Motor CAN IDs

| Motor | CAN ID |
| --- | --- |
| Left front | 15 |
| Left rear | 10 |
| Right front | 21 |
| Right rear | 2 |

The right-side motors are inverted in software. The default control mapping uses the
joystick Y axis for forward/reverse movement and the X axis for turning.

## Requirements

- WPILib 2026
- Java 17
- REVLib vendor library
- A roboRIO configured for team 4972

## Build

```bash
./gradlew build
```

To deploy to a connected roboRIO:

```bash
./gradlew deploy
```

## Simulation

The project includes desktop support. Start the simulation GUI with:

```bash
./gradlew sim
```
