# Mechanism Calculator

[mechanism_calc.py](./mechanism_calc.py) is a small Python script for quick checks before you build. It needs Python 3.8 or newer and no extra libraries.

| Command | What it tells you |
|---|---|
| `slide` | Torque at the spool, share of motor stall torque, top-stage speed, encoder ticks per mm. Works for continuous and cascade rigging |
| `arm` | Gravity torque when level, share of stall torque, arm speed, ticks per degree, a first guess for the gravity feedforward |
| `turret` | Turret speed, time for a 90 degree turn, ticks per degree |
| `flywheel` | Wheel RPM, surface speed, ticks per second for `setVelocity` |

## Examples

```bash
python3 mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38
python3 mechanism_calc.py arm --motor 117 --ratio 2 --load-kg 0.4 --length-m 0.30
python3 mechanism_calc.py turret --motor 312 --ratio 5
python3 mechanism_calc.py flywheel --motor 6000 --ratio 1 --wheel-mm 96
python3 mechanism_calc.py slide --help
```

Example output for the slide:

```text
Linear slide, 2 x 312 RPM, spool 38.0 mm, continuous rigging, 1 stage(s)
  Torque needed at the spool: 0.280 N*m
  Share of total stall torque: 5.9 %  -> OK: well inside the motor's range
  Top-stage speed, no load: 621 mm/s (expect roughly 70 to 80 % of this under load, our estimate)
  Encoder ticks per mm of top-stage travel: 4.504
```

## Motor data used

goBILDA 5203 Series Yellow Jacket motors at 12 V. All have a 9.2 A stall current.

| No-load RPM | Gear ratio | Stall torque (kg·cm) | Encoder ticks per output rev | Source |
|---|---|---|---|---|
| 6000 | 1:1 | 1.47 | 28 | [goBILDA](https://gobilda.com/5203-series-yellow-jacket-motor-1-1-ratio-24mm-length-8mm-rex-shaft-6000-rpm-3-3-5v-encoder) |
| 1620 | 3.7:1 | 5.4 | 103.8 | [Core Electronics](https://core-electronics.com.au/5203-series-yellow-jacket-planetary-gear-motor-371-ratio-24mm-length-8mm-rex-shaft-1620-rpm-33-5v-encoder.html) |
| 1150 | 5.2:1 | 7.9 | 145.1 | [Core Electronics](https://core-electronics.com.au/5203-series-yellow-jacket-planetary-gear-motor-521-ratio-24mm-length-8mm-rex-shaft-1150-rpm-33-5v-encoder.html) |
| 312 | 19.2:1 | 24.3 | 537.7 | [ServoCity](https://servocity.com/5203-series-yellow-jacket-planetary-gear-motor-19-2-1-ratio-24mm-length-8mm-rex-shaft-312-rpm-3-3-5v-encoder) |
| 223 | 26.9:1 | 38.0 | 751.8 | [Core Electronics](https://core-electronics.com.au/5203-series-yellow-jacket-planetary-gear-motor-2691-ratio-24mm-length-8mm-rex-shaft-223-rpm-33-5v-encoder.html) |
| 117 | 50.9:1 | 68.4 | 1425.1 | [Core Electronics](https://core-electronics.com.au/5203-series-yellow-jacket-planetary-gear-motor-5091-ratio-24mm-length-8mm-rex-shaft-117-rpm-33-5v-encoder.html) |

The 312 RPM value is the product page's encoder formula worked out to one decimal place (the ServoCity page lists 537.6).

## Limits

- The "OK / CAUTION / TOO HIGH" lines use our rule of thumb (25% and 50% of stall torque). They are not a manufacturer rating.
- Real speed under load is lower than no-load speed.
- The arm check treats the whole arm as one mass at one distance. Weigh and measure your own arm.
- The flywheel check gives wheel surface speed, not ball exit speed.

Using a REV motor or another brand? Add a line to the `MOTORS` table at the top of the script with numbers from its product page, and please open a pull request.
