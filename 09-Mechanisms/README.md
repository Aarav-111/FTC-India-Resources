# 09 Mechanisms

Design guides for common FTC mechanisms, with the maths, a starter Java OpMode for each, and a calculator. Use them to plan your robot beyond the chassis, intake and shooter in the other folders.

> **Status:** these are design guides. We have not built or tested these mechanisms yet. Every Java file compiles against FTC SDK 12.0.0, but none is robot tested. Values marked `TUNE` or **(assumed)** are starting guesses. Each page lists its sources.

## Pick a mechanism

| Mechanism | What it does | Helps BIOBUZZ teams with | Guide | Starter code |
|---|---|---|---|---|
| [Linear Slides](./Linear-Slides) | Lifts or extends in a straight line | Reaching higher scoring spots | [README](./Linear-Slides/README.md) | [LinearSlideTeleOp.java](./Linear-Slides/LinearSlideTeleOp.java) |
| [Arm and Wrist](./Arm-and-Wrist) | Swings an end effector around a pivot | Picking up and placing in one move | [README](./Arm-and-Wrist/README.md) | [ArmTeleOp.java](./Arm-and-Wrist/ArmTeleOp.java) |
| [Claw and Gripper](./Claw-and-Gripper) | Grabs and holds one element | Placing elements exactly | [README](./Claw-and-Gripper/README.md) | [ClawTeleOp.java](./Claw-and-Gripper/ClawTeleOp.java) |
| [Transfer and Indexer](./Transfer-and-Indexer) | Moves balls from intake to shooter, one at a time | Repeatable shots | [README](./Transfer-and-Indexer/README.md) | [IndexerTeleOp.java](./Transfer-and-Indexer/IndexerTeleOp.java) |
| [Flywheel Launcher](./Flywheel-Launcher) | Spins a wheel at a steady, known speed | Launching into CELLS | [README](./Flywheel-Launcher/README.md) | [FlywheelTeleOp.java](./Flywheel-Launcher/FlywheelTeleOp.java) |
| [Adjustable Hood](./Adjustable-Hood) | Changes the launch angle | Shooting from more than one spot | [README](./Adjustable-Hood/README.md) | [HoodTeleOp.java](./Adjustable-Hood/HoodTeleOp.java) |
| [Turret](./Turret) | Turns a shooter side to side | Aiming while driving | [README](./Turret/README.md) | [TurretTeleOp.java](./Turret/TurretTeleOp.java) |
| [Odometry Pods](./Odometry-Pods) | Tracks where the robot is | Accurate Autonomous paths | [README](./Odometry-Pods/README.md) | [ThreeWheelOdometryTest.java](./Odometry-Pods/ThreeWheelOdometryTest.java) |
| [Tools](./Tools) | Python calculator for torque, speed and encoder ticks | Choosing motors and gearing | [README](./Tools/README.md) | [mechanism_calc.py](./Tools/mechanism_calc.py) |

## How a shooter robot fits together

```mermaid
flowchart LR
    I[Intake<br/>03-Intake] --> T[Transfer and Indexer]
    T --> F[Flywheel Launcher]
    H[Adjustable Hood] --> F
    TU[Turret] --> F
    C[Camera<br/>05-Vision-AprilTag] --> TU
    C --> H
    O[Odometry Pods] --> A[Autonomous paths]
```

## Using the starter code

1. Copy the `.java` file into `TeamCode/src/main/java/org/firstinspires/ftc/teamcode/` in the [FtcRobotController](https://github.com/FIRST-Tech-Challenge/FtcRobotController) project.
2. In Configure Robot on the Driver Hub, use the device names written at the top of each file.
3. Change every value marked `TUNE`.
4. Test at low power with the robot on a stand first.

All the files use `gamepad2` for mechanisms, so `gamepad1` stays free for driving.

## Which mechanisms do you need?

Start simple. A robot that does one task every match beats a robot that does four tasks sometimes. For a first BIOBUZZ robot, a good path is: chassis, then intake, then a shooter with a feeder you can trust. Add a turret, an adjustable hood or odometry only when the basic robot is reliable.

## Contributing

Built one of these? Please send photos, test results or better values. See [CONTRIBUTING.md](../CONTRIBUTING.md). New mechanism pages should follow the same layout: status box, when to use it, design choices, the maths, starter code, checklist, common mistakes and sources.
