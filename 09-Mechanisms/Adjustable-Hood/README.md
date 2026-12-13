# Adjustable Hood

A hood is the curved surface a ball rolls along as it leaves a flywheel shooter. An adjustable hood lets the robot change the launch angle, so it can score from more than one distance.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. The lookup table numbers in the code are placeholders, not measured shots.

## Fixed hood or adjustable hood?

| | Fixed hood | Adjustable hood |
|---|---|---|
| Build | Simple, very repeatable | One more servo and a pivot |
| Shooting spots | One distance, or change flywheel speed | Many distances |
| Tuning | One number | A table of distance against angle |
| Our V3 shooter | Uses a fixed shape | Possible future upgrade |

Our [shooter strategy guide](../../07-Docs-and-Calculations/FTC_Shooting_and_Intake_Mechanism.pdf) prefers making shooting variables constant. A fixed hood plus a fixed shooting spot is the most repeatable. An adjustable hood is worth it when your strategy needs to shoot from several spots.

## Two ways to change the shot

For a given distance there are many pairs of launch speed and launch angle that hit the target. You can:

1. **Keep the angle fixed and change flywheel speed.** Simple mechanically, but the flywheel needs time to change speed.
2. **Keep the speed fixed and change the hood angle.** A servo moves in a fraction of a second, so this is faster between shots.

The full maths, including launch height, the CELL entry window, drag and backspin, is in [Shooter Trajectory Calculations](../../07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md). Use it to fill a first table, then correct the table with real shots.

## Building a lookup table

1. Pick 4 to 6 distances you will really shoot from.
2. At each distance, keep the flywheel speed fixed and change the hood until 9 out of 10 shots score.
3. Write down distance and hood angle.
4. Between table points the code uses straight-line interpolation.

## Servo calibration

Servos take a position from 0 to 1, not an angle. Measure the real hood angle at two servo positions (for example 0.2 and 0.8), then the code works out the rest with a straight line. Re-check after any crash, because a servo horn can slip.

## Starter code

[HoodTeleOp.java](./HoodTeleOp.java) has the lookup table, the interpolation, and the servo calibration. Change the test distance with the dpad and watch the hood move. On a real robot, feed it the AprilTag `range` from the [camera code](../../05-Vision-AprilTag/CameraAimTeleOp.java).

## Common mistakes

- A hood that flexes when the ball passes, so the angle changes during the shot.
- A servo that is too weak and gets pushed back by the ball.
- Filling the table from maths only and never checking real shots.
- Changing hood angle and flywheel speed at the same time while tuning. Change one thing at a time.

## Sources

- [Shooter Trajectory Calculations](../../07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md) in this repository
- [FTC Docs](https://ftc-docs.firstinspires.org/) for servo setup
