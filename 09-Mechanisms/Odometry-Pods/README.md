# Odometry Pods (Dead Wheels)

Odometry pods are small unpowered omni wheels that touch the floor and turn an encoder. They tell the robot how far it has moved, so Autonomous paths can be accurate. gm0 calls them dead wheels or tracking wheels.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## Why not just use the drive encoders?

Drive motor encoders are free, but mecanum wheels slip, especially when strafing or speeding up hard. gm0 says this makes drive-encoder position inaccurate on mecanum. Dead wheels do not drive, so they slip much less. gm0 also calls dead wheels a niche choice that suits experienced teams who test in the off-season. If you are a rookie team, get a reliable robot first.

## Two wheels or three?

| Setup | Pods | Heading from | Good | Watch out |
|---|---|---|---|---|
| Two-wheel | 1 forward, 1 sideways | The IMU | Cheaper, no heading tuning | Drifts more over time. The IMU is on I2C, which is slower |
| Three-wheel | 2 forward, 1 sideways | The difference between the two forward pods | More accurate, gm0 says often more accurate in FTC | More cost, needs careful track width tuning |

goBILDA says a skid-steer (tank) chassis needs two pods and a mecanum chassis needs a third pod for its sideways motion.

## Pod and encoder options

| Option | Counts per revolution | Notes |
|---|---|---|
| goBILDA Swingarm Odometry Pod (48 mm wheel) | 2000 | Spring loaded, fits goBILDA U-channel, 121 g with hardware |
| REV Through Bore Encoder on your own pod | 8192 | gm0's most common choice. Robust, but large |

gm0 strongly recommends spring loading each pod so it stays on the floor, but warns that too much spring force can lift a light robot.

## The maths

**Distance per count.** goBILDA pod, 2000 counts, 48 mm wheel:

$$
\frac{\pi \times 48}{2000} \approx 0.0754 \text{ mm per count} \quad (\approx 13.3 \text{ counts per mm})
$$

**Three-wheel update**, each loop, with $\Delta L$, $\Delta R$, $\Delta B$ the distances from the left, right and back pods, $W$ the track width between the left and right pods, and $o$ the forward offset of the back pod from the turning centre:

$$
\Delta\theta = \frac{\Delta R - \Delta L}{W}, \qquad
\Delta f = \frac{\Delta L + \Delta R}{2}, \qquad
\Delta s = \Delta B - o\,\Delta\theta
$$

Then rotate $(\Delta f, \Delta s)$ by the heading into field $x$ and $y$ and add them up. The starter code does exactly this, using the heading at the middle of each step.

**Tuning the track width.** Spin the robot on the spot 10 full turns. If the code reads more than 3600 degrees, make $W$ bigger; if less, make it smaller. Repeat until it reads 3600.

## Starter code

[ThreeWheelOdometryTest.java](./ThreeWheelOdometryTest.java) reads three pods through motor encoder ports, shows x, y and heading, and resets with the BACK button. Push the robot by hand and check:

- 1 m forward reads about +1000 mm x.
- 1 m left reads about +1000 mm y.
- 10 turns on the spot reads about 3600 degrees.

For full path following, look at Road Runner or Pedro Pathing. Our [Help Forum](../../08-Help-Forum/README.md#road-runner-and-pedro-pathing-basics) has the basics.

## Common mistakes

- A pod that lifts off the floor over bumps. Check the spring.
- A pod direction flipped in code, so the robot thinks it went backwards.
- Measuring the track width once and never tuning it.
- Mounting pods where they hit field elements.

## Sources

- gm0, [Dead Wheels](https://gm0.org/en/latest/docs/common-mechanisms/dead-wheels.html)
- goBILDA, [Swingarm Odometry Pod (48mm Wheel)](https://gobilda.com/swingarm-odometry-pod-48mm-wheel): 2000 counts per revolution, 48 mm wheel, 121 g, two pods for skid-steer and three for mecanum
