# Turret

A turret turns a mechanism side to side (yaw) without turning the whole robot. For a shooter, it means the robot can keep driving while the shooter stays pointed at the target.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## When to use one

- Your shooter must aim while the drivers move or dodge defence.
- Turning a mecanum robot to aim takes too long or is not accurate enough.

A turret adds weight, wires that twist, and code. If your robot can aim well by turning the chassis with the [camera aim code](../../05-Vision-AprilTag/CameraAimTeleOp.java), start there.

## Types

gm0 splits turrets into two kinds:

| Type | Powered by | Moves |
|---|---|---|
| Full turret | Motors or several servos at the robot's base | Large mechanisms, like a whole shooter |
| Mini turret | One or two servos at the end of an extension | Only an end effector |

## Bearing choices (full turret)

| Bearing | Good | Watch out |
|---|---|---|
| Lazy Susan turntable | Off the shelf, cheap, no custom parts | gm0 warns it is not designed for side forces, so shooter recoil could damage it |
| Bearing stack | Very customisable | Needs careful design and precise parts |
| Centre bearing | Simple, no custom parts | A radial bearing struggles with thrust loads. A large bearing is needed if balls must pass through the middle |

Choose by the load the turret will see. If balls must go up through the middle, plan that from the start, because it decides the bearing size and cost.

## The maths

Turret speed with a goBILDA 312 RPM motor and a 5:1 reduction **(assumed)**:

$$
\frac{312}{5} = 62.4 \text{ RPM} \approx 374 \text{ degrees per second (no load)}
$$

So a 90 degree turn takes about 0.24 s with no load. Ticks per turret degree:

$$
\frac{537.7 \times 5}{360} \approx 7.47
$$

```bash
python3 ../Tools/mechanism_calc.py turret --motor 312 --ratio 5
```

## Aiming with a camera

Our [Camera Integration Plan](../../05-Vision-AprilTag/Camera%20Integration%20Plan.md) aims with the AprilTag `bearing`. With a turret, the new turret target is the current turret angle plus the bearing. If the camera is on the turret, the bearing goes to zero when the shooter is on target. If the camera is on the chassis, add the turret angle when you work out where the shooter points.

## Starter code

[TurretTeleOp.java](./TurretTeleOp.java) turns the turret with the right stick, returns to forward with B, and clips every target to soft limits so the wires never wind up. A comment shows where to put the camera bearing.

The turret must face forward when you press INIT.

## Build and test checklist

1. Spin the turret by hand through its full range. Watch every wire.
2. Set `MIN_DEG` and `MAX_DEG` inside the range where the wires stay slack.
3. Add a hard stop or a limit switch at each end as a backup.
4. Test at low power first, then raise it.

## Common mistakes

- No soft limits, so the turret winds up and pulls a wire out.
- Too little reduction, so the turret overshoots the target every time.
- A turntable that wobbles when the shooter fires, so shots spread.

## Sources

- gm0, [Turrets](https://gm0.org/en/latest/docs/common-mechanisms/turrets/index.html) and [Full Turrets](https://gm0.org/en/latest/docs/common-mechanisms/turrets/full-turret.html)
