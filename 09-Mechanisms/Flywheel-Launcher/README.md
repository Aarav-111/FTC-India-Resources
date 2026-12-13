# Flywheel Launcher

A flywheel is a heavy, fast-spinning wheel that throws a ball. It is the motor side of a shooter. Our V3 rail guard (in [04-Shooter](../../04-Shooter)) guides the ball; this page is about spinning the wheel at a speed you can trust.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## Design choices

| Choice | Option A | Option B | Notes |
|---|---|---|---|
| Wheels | One wheel with a hood | Two wheels, one each side of the ball | One wheel with a hood is simpler and adds backspin. Two wheels add less spin |
| Motor | goBILDA 6000 RPM (1:1) | Geared motor (for example 1620 RPM) with a belt step-up | The 6000 RPM motor is common for flywheels |
| Mass | Light wheel | Heavier wheel or extra flywheel weight | More mass loses less speed per shot, but takes longer to spin up |
| Control | Open loop (`setPower`) | Closed loop (`setVelocity`) | Closed loop keeps speed steady as the battery drains. Use it |

## The maths

**Wheel speed and surface speed.** goBILDA 6000 RPM motor, 1:1, 96 mm wheel **(assumed)**:

$$
v_{\text{surface}} = \frac{6000}{60} \times \pi \times 0.096 \approx 30.2 \text{ m/s (no load)}
$$

The ball leaves much slower than the wheel surface. How much slower depends on the hood, the squeeze and the wheel. Section 2.7 of [Shooter Trajectory Calculations](../../07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md) works this out.

**Encoder ticks per second.** The 6000 RPM motor has 28 ticks per revolution:

$$
\frac{6000 \times 28}{60} = 2800 \text{ ticks per second (no load)}
$$

`setVelocity` takes ticks per second, so convert your target RPM with this.

**Speed recovery.** Each shot takes energy from the wheel and slows it down. Feed the next ball only after the wheel is back within a few percent of target. Section 2.7 also covers recovery time.

```bash
python3 ../Tools/mechanism_calc.py flywheel --motor 6000 --ratio 1 --wheel-mm 96
```

## Velocity control

The SDK's `RUN_USING_ENCODER` mode with `setVelocity` runs a PIDF loop on the hub. A common starting point among FTC teams:

1. Run the motor at full power with a charged battery and read the top speed in ticks per second.
2. Set $F = 32767 / \text{top speed}$.
3. Set $P = F / 10$, $I = P / 10$, $D = 0$.
4. Fire balls and watch how fast speed comes back. Raise $P$ for faster recovery; lower it if the speed swings.

The code shows a **READY TO FEED** flag only when actual speed is within 3% of target. Tie your feeder to that flag.

## Starter code

[FlywheelTeleOp.java](./FlywheelTeleOp.java) spins up with Y, stops with A, changes target RPM with the dpad, sets PIDF from your measured top speed, and shows target, actual and the ready flag.

## Safety

- Guard the wheel so no finger or wire can touch it.
- Let the flywheel coast down (`FLOAT`), do not brake it, so the belt and gearbox are not shock loaded.
- Check wheel set screws or hubs often. A loose wheel at 6000 RPM is dangerous.

## Common mistakes

- Feeding balls before the wheel is at speed. Shots fall short and spread.
- Using `setPower` only, so shots change as the battery drains.
- Forgetting to plug in the encoder cable. `setVelocity` then cannot work.
- Tuning PIDF on a flat battery.

## Sources

- goBILDA, [5203 Series 6000 RPM motor](https://gobilda.com/5203-series-yellow-jacket-motor-1-1-ratio-24mm-length-8mm-rex-shaft-6000-rpm-3-3-5v-encoder): 6000 RPM no load, 1.47 kg·cm stall torque, 9.2 A stall current, 28 ticks per revolution
- [Shooter Trajectory Calculations](../../07-Docs-and-Calculations/Shooter%20Trajectory%20Calculations.md) in this repository
- [FTC Docs](https://ftc-docs.firstinspires.org/) for motor modes
