# Arm and Wrist

An arm rotates around a pivot to move an end effector (a claw, an intake or a scoring box) up, down and out. A wrist is a small second joint, usually a servo, that keeps the end effector at the right angle.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## Contents

1. [When to use one](#when-to-use-one)
2. [Design choices](#design-choices)
3. [The maths](#the-maths)
4. [Controlling an arm](#controlling-an-arm)
5. [Starter code](#starter-code)
6. [Build and test checklist](#build-and-test-checklist)
7. [Common mistakes](#common-mistakes)
8. [Sources](#sources)

## When to use one

- You need a mechanism that both picks up from the floor and places higher up.
- You want to flip an element from the intake side to the scoring side.
- A simple single arm is quick to build. gm0 notes that its reach is limited by the starting size limit, about 16 in, so add slides if you need more.

## Design choices

| Type | What it is | Good | Watch out |
|---|---|---|---|
| Single arm | One pivot, one motor | Fast to build, easy to control | Limited reach |
| Pivot plus extension | Slides mounted on an arm | Reaches high and far, no transfer needed | Heavy, needs strong gearing |
| Multi-joint arm | Two or more motor joints | Very flexible | gm0 strongly discourages it for new teams: backlash and control are hard |
| Servo arm | A light arm driven by servos, often at the end of a slide | Saves motor ports | Servos are levers here. Protect them from hits |

**Gearing tips from gm0:** long arms need large reductions. Drive the arm through a gear, chain or belt, not straight off the motor shaft. This takes side load off the gearbox and lets you add more reduction.

## The maths

**1. Gravity torque.** The worst case is when the arm is level, because gravity has the longest lever.

$$
T = m \, g \, L \cos\theta
$$

$m$ is the mass of the arm and everything on it, $L$ is the distance from the pivot to the centre of that mass, and $\theta$ is the angle from horizontal.

Example: 0.4 kg **(assumed)** at 0.30 m **(assumed)**:

$$
T = 0.4 \times 9.81 \times 0.30 \approx 1.18 \text{ N·m} \approx 12.0 \text{ kg·cm}
$$

A goBILDA 117 RPM motor has 68.4 kg·cm of stall torque. With a 2:1 belt that becomes 136.8 kg·cm at the arm, so the arm uses about **9%** of stall when level. Arm speed (no load) is 117 / 2 = 58.5 RPM, about 351 degrees per second.

**2. Ticks per degree:**

$$
\frac{1425.1 \times 2}{360} \approx 7.92 \text{ ticks per degree}
$$

Try your own numbers:

```bash
python3 ../Tools/mechanism_calc.py arm --motor 117 --ratio 2 --load-kg 0.4 --length-m 0.30
```

## Controlling an arm

`RUN_TO_POSITION` alone often sags or bounces on an arm, because the pull of gravity changes with the angle. A better start is a P controller plus a **gravity feedforward** term:

$$
\text{power} = k_P \times (\text{target} - \text{angle}) + k_{\cos} \times \cos(\text{angle})
$$

How to find $k_{\cos}$:

1. Set $k_P$ to 0.
2. Hold the arm level by hand, then slowly raise $k_{\cos}$ until the arm just holds itself level.
3. Use that value. Then raise $k_P$ until the arm reaches targets quickly without bouncing.

Arms carry a lot of momentum. gm0 warns that stopping one suddenly can break a gearbox or tip the robot, so cap the power and slow down near the target.

## Starter code

[ArmTeleOp.java](./ArmTeleOp.java) has three preset angles (stow, pick, score), the P plus feedforward controller above, a servo wrist on the dpad, and a loop timer on telemetry. Copy it into `TeamCode` and change every value marked `TUNE`.

The arm must rest at its start angle (for example on a hard stop) when you press INIT, because that is where the encoder resets.

## Build and test checklist

1. Make the arm swing freely by hand, with no rubbing at the pivot.
2. Add a hard stop at the stowed position. It sets a known start angle every match.
3. Check the arm angle reading on telemetry at level (0 degrees) and straight up (90 degrees).
4. Find $k_{\cos}$ first, then $k_P$, as above.
5. Set the wrist servo limits so the claw can never hit the arm or the frame.

## Common mistakes

- Mounting the arm straight on a motor shaft. The gearbox takes every hit.
- No hard stop, so the start angle is different every match.
- A $k_P$ so high that the arm overshoots and slams.
- Forgetting that the wrist angle changes as the arm moves. Re-check wrist positions at every arm preset.

## Sources

- gm0, [Arms](https://gm0.org/en/latest/docs/common-mechanisms/arms.html) and [Control Loops](https://gm0.org/en/latest/docs/software/concepts/control-loops.html)
- goBILDA / Core Electronics, [5203 Series 117 RPM motor](https://core-electronics.com.au/5203-series-yellow-jacket-planetary-gear-motor-5091-ratio-24mm-length-8mm-rex-shaft-117-rpm-33-5v-encoder.html): 68.4 kg·cm stall torque, 1425.1 ticks per output revolution
