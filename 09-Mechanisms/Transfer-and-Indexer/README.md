# Transfer and Indexer

A transfer moves a game element from the intake to the scoring mechanism. An indexer is a transfer that holds a few elements in a line and feeds them one at a time, for example into a flywheel shooter.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## Why it matters for a shooter

A shooter is only repeatable if every ball enters the flywheel the same way, at the same speed, and only when the flywheel is at its target speed. The indexer is what makes that happen. Our [shooter strategy guide](../../07-Docs-and-Calculations/FTC_Shooting_and_Intake_Mechanism.pdf) is built on making every shooting variable a constant, and the feed is one of those variables.

Before you size the indexer, check the Competition Manual for any limit on how many scoring elements a robot may control at once.

## Design fundamentals (from gm0)

1. **Define the object.** Know what the transfer holds, how many at once, and whether it handles more than one kind of element.
2. **Define the path.** Keep the motion along one straight line when you can. Movement on several axes is harder to build and fails more.
3. **Keep it simple.** Fewer moving parts means fewer ways to fail. Combining the transfer with the intake or the shooter is a common way to remove a mechanism.

## Design choices

| Type | How it works | Good | Watch out |
|---|---|---|---|
| Roller or belt feeder | Compliant wheels or a belt push balls up a channel | Smooth, can hold several balls | Needs a stop so balls do not reach the flywheel early |
| Kicker or flap | A servo pushes one ball into the flywheel | Very controlled, one ball per move | Slower, adds a servo |
| Ramp with a gate | Balls roll by gravity; a servo gate lets one through | Very simple | Depends on the ramp angle and ball condition |
| Shared intake roller | The intake itself pushes balls into the shooter | Fewest parts | Feed speed changes with intake speed |

## Sensing a ball

Put a distance or colour sensor where the next ball waits for the flywheel. The code can then:

- stop loading when a ball is staged, so balls do not jam,
- feed only when a ball is staged **and** the flywheel is at speed,
- count how many balls have been fed.

A REV Color Sensor V3 (which also reports distance) or a REV 2m Distance Sensor works through the `DistanceSensor` interface in the SDK. Check the reading with a real ball, because shiny or dark parts change it.

## The maths

To feed one ball clear of the sensor in time $t$, the feeder surface must move at least the ball diameter $d$:

$$
v \ge \frac{d}{t}
$$

Example: POLLEN 71 mm, feed pulse 0.25 s **(assumed)**, so $v \ge$ 0.28 m/s. A 48 mm compliant wheel needs at least $0.28 / (\pi \times 0.048) \approx 1.9$ rev/s, about 112 RPM. Feed faster than you need, but not so fast that the ball hits the flywheel at a different speed each time.

## Starter code

[IndexerTeleOp.java](./IndexerTeleOp.java) loads balls until one reaches the sensor, then feeds exactly one ball per button press with a timed pulse. It uses a continuous rotation servo. On a real robot, add the flywheel "ready" check from [FlywheelTeleOp.java](../Flywheel-Launcher/FlywheelTeleOp.java) before each feed.

## Build and test checklist

1. Push balls through by hand. They must never touch the flywheel until you feed.
2. Read the sensor value with no ball and with a ball, then set `BALL_PRESENT_MM` between them.
3. Tune `FEED_TIME_S` so exactly one ball leaves per press.
4. Shoot 10 balls in a row and watch for double feeds.

## Common mistakes

- Feeding the next ball before the flywheel recovers its speed. The second shot falls short.
- A channel that is too tight for a worn or slightly bigger ball. Check our CAD fit notes for POLLEN and NECTAR in the [V3 shooter BOM](../../06-Upgrade-Kits/Shooter-Upgrade-Kit/BOM%20%26%203D%20printing%20Guide.md).
- No sensor, so the driver has to guess when a ball is ready.

## Sources

- gm0, [Transfer Design Fundamentals](https://gm0.org/en/latest/docs/common-mechanisms/transfers/transfer-design.html) and [Types of Transfers](https://gm0.org/en/latest/docs/common-mechanisms/transfers/transfer-types.html)
- [FTC Docs](https://ftc-docs.firstinspires.org/) for sensor setup
