# Linear Slides (Lift)

A linear slide moves a mechanism in a straight line, usually up. Teams use it to lift a claw, a scoring box or an intake to a higher scoring spot, or to reach out across the field.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## Contents

1. [When to use one](#when-to-use-one)
2. [Design choices](#design-choices)
3. [The maths](#the-maths)
4. [Parts to consider](#parts-to-consider)
5. [Starter code](#starter-code)
6. [Build and test checklist](#build-and-test-checklist)
7. [Common mistakes](#common-mistakes)
8. [Sources](#sources)

## When to use one

- You need to score higher than a single arm can reach.
- You want straight-line motion that is easy to repeat with an encoder.
- In BIOBUZZ, a slide is one option if your strategy needs to place NECTAR into a FLOWER from above. Read the Competition Manual first and decide if you need height at all. A shooter-only robot may not.

## Design choices

| Choice | Option A | Option B | Our advice |
|---|---|---|---|
| Slide type | Off-the-shelf slide kit (for example goBILDA Viper-Slide) | Drawer slides or extrusion slides | Kits save weeks of work. Drawer slides are cheap but bend under side loads |
| Rigging | **Continuous**: one string runs through every stage; stages move one after another | **Cascade**: one string per stage; all stages move together | Continuous needs less gearing. Cascade is faster at the top, but needs more torque |
| Retraction | String retraction (powered both ways) | Elastic or gravity | Powered retraction is more reliable. gm0 does not recommend elastic retraction because it slows extension |
| Motors | One motor | Two motors, one on each side | Two motors share the load and keep the slide from twisting |

With cascade rigging, stage *n* moves *n* times as fast as the first stage. That speed costs torque: the first-stage string carries the load times the number of stages. gm0 gives the rule that if you add stages and want the same speed, the gear ratio must go up by the same factor.

## The maths

**1. Torque at the spool.** The string pulls with the weight of everything it lifts.

$$
T = m \, g \, r
$$

Example: load 1.5 kg **(assumed)** (stages, claw and game element), spool diameter 38 mm **(assumed)**, so $r$ = 0.019 m.

$$
T = 1.5 \times 9.81 \times 0.019 \approx 0.28 \text{ N·m} \approx 2.85 \text{ kg·cm}
$$

Two goBILDA 312 RPM motors give 2 x 24.3 = 48.6 kg·cm of stall torque, so this load uses about **6%** of stall. That is comfortable. Our rule of thumb: keep the holding load under about 25% of stall, so the motors do not overheat.

**2. Speed.** No-load spool surface speed:

$$
v = \frac{\text{RPM}}{60} \times \pi d = \frac{312}{60} \times \pi \times 38 \approx 621 \text{ mm/s}
$$

Real speed under load is lower. Expect roughly 70 to 80% of this (our estimate). With 3-stage cascade rigging the top stage moves 3 times as fast, and the motors see 3 times the force.

**3. Encoder ticks per mm** (continuous rigging):

$$
\frac{537.7}{\pi \times 38} \approx 4.50 \text{ ticks per mm}
$$

Run the [mechanism calculator](../Tools/mechanism_calc.py) to try your own numbers:

```bash
python3 ../Tools/mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38
python3 ../Tools/mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38 --stages 3 --cascade
```

## Parts to consider

| Part | Why |
|---|---|
| Slide kit or slide stages | The rails that carry the load |
| Spools, one per motor | Wide enough that the string never overlaps itself (gm0) |
| Braided string (for example Kevlar or Dyneema line) | Low stretch. Clamp it with a bolt so tension is easy to adjust |
| Spring tensioner, at least one per slide set | gm0 strongly recommends it to keep the string tight |
| Cable carrier or coil cord | Keeps the wires to the top stage safe |
| 2 x 312 RPM motors (or 435 RPM for a light load) | Enough torque for most lifts with a 30 to 40 mm spool |

## Starter code

[LinearSlideTeleOp.java](./LinearSlideTeleOp.java) runs two motors with `RUN_TO_POSITION`, has preset heights (bottom, low, high), a manual nudge on the right stick, a software top limit, and shows motor current on telemetry. Copy it into your `TeamCode` folder and change every value marked `TUNE`.

The slide must be fully down when you press INIT, because that is where the encoders reset to zero.

## Build and test checklist

1. Check that both slides slide freely by hand before you add string.
2. Rig the extension string with the slide retracted, and the retraction string at full extension (gm0).
3. Keep every string straight into its pulley, so it cannot jump off.
4. Test with the motors unplugged first: pull the string by hand through full travel.
5. Run the OpMode at low power (0.3) first. Watch that both encoder counts stay close.
6. Find the real top of travel, then set `MAX_MM` about 10 mm below it.
7. Watch the current telemetry while holding the slide up. If it is high, check for friction or add a smaller spool.

## Common mistakes

- One motor running backwards. The slide twists and the motors fight. Flip one direction in code.
- No software top limit. The slide hits the end stop at full power and snaps the string.
- String that overlaps on the spool, so the slide height per turn keeps changing.
- Loose string with no tensioner. The slide drops when the robot hits something.
- Wires pulled tight at full height. Leave the wire slightly longer than the travel (gm0).

## Sources

- gm0, [Linear Motion Guide](https://gm0.org/en/latest/docs/common-mechanisms/linear-motion-guide/index.html) and [Rigging](https://gm0.org/en/latest/docs/common-mechanisms/linear-motion-guide/rigging.html)
- goBILDA / ServoCity, [5203 Series 312 RPM motor](https://servocity.com/5203-series-yellow-jacket-planetary-gear-motor-19-2-1-ratio-24mm-length-8mm-rex-shaft-312-rpm-3-3-5v-encoder): 24.3 kg·cm stall torque, 9.2 A stall current, about 537.7 ticks per output revolution
- [FTC Docs](https://ftc-docs.firstinspires.org/) for `RUN_TO_POSITION` and motor setup
