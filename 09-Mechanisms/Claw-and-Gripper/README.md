# Claw and Gripper

A claw grabs a game element and holds it until you let go. gm0 calls it the most common kind of passive intake.

> **Status:** design guide. Not built or tested by us yet. The Java file compiles against FTC SDK 12.0.0, but it is not robot tested. Numbers marked **(assumed)** are example values, not measured ones.

## When to use one

| Use a claw when | Use an active intake (roller) when |
|---|---|
| The element is large or odd-shaped and a roller cannot control it | The element is small, like a ball |
| You need to place the element exactly, for example NECTAR into a FLOWER | You need to collect many elements fast |
| You want few moving parts and a quick build | You can build a transfer to the scorer |

gm0 says claws are outclassed by active intakes for small game pieces in nearly every game, and that a claw often has to be the scorer too, because handing an element from a claw to another mechanism is hard. For BIOBUZZ POLLEN, our [intake](../../03-Intake) is the better collector. A claw may still help for NECTAR placement if your strategy needs it. Check the Competition Manual first.

## Design choices

| Choice | Options | Notes |
|---|---|---|
| Jaws | One moving jaw and one fixed jaw, or two moving jaws | One moving jaw is simpler. Two jaws centre the element |
| Drive | One servo with gears or a linkage | Claws can run on servos only, so they do not use a motor port (gm0) |
| Grip surface | Rubber, foam, or textured TPU pads | Soft pads grip round parts better and protect the servo |
| Shape | Flat, V-shaped, or curved to match the element | A V or curve stops a ball from rolling out |

## The maths

To hold an element of mass $m$ with friction only, two jaws each pressing with force $F$ need:

$$
2 \mu F \ge m g \quad\Rightarrow\quad F \ge \frac{m g}{2\mu}
$$

Example: 0.05 kg element **(assumed)**, friction coefficient $\mu$ = 0.5 for rubber pads **(assumed)**:

$$
F \ge \frac{0.05 \times 9.81}{2 \times 0.5} \approx 0.49 \text{ N}
$$

If each jaw is 60 mm long **(assumed)** from the servo axis to the grip point, the servo needs at least:

$$
T = F \times 0.06 \approx 0.029 \text{ N·m} \approx 0.3 \text{ kg·cm}
$$

Add a large safety factor (we suggest 5 to 10 times) for hits and fast turns. Most FTC servos have far more torque than this, so a claw usually fails from a weak grip shape, not from a weak servo.

## Starter code

[ClawTeleOp.java](./ClawTeleOp.java) toggles the claw open and closed with one button, using edge detection so one press is one toggle. Find the open and closed servo positions on your robot and set them in the code.

Set `CLOSED` so the claw squeezes lightly. If the servo buzzes when closed, it is stalling and getting hot. Open it a little.

## Build and test checklist

1. Set the servo to its middle position before you attach the horn or gear.
2. Find the open and closed positions with the claw unloaded.
3. Shake the robot with an element held. It should not slip.
4. Check that the open claw stays inside the robot size limit at the start.

## Common mistakes

- Closing the servo past the element, so it stalls and burns out.
- Hard plastic jaws on a round element, so it slips.
- Mounting the servo so the claw takes every hit on the servo spline.

## Sources

- gm0, [Passive Intake / Claw](https://gm0.org/en/latest/docs/common-mechanisms/passive-intake-claw.html)
