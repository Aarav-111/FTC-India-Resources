#!/usr/bin/env python3
"""
Mechanism calculator for FTC India Resources (09-Mechanisms/Tools).

Quick checks for a linear slide, an arm, a turret or a flywheel:
how much of the motor's stall torque the load uses, how fast it moves,
and how many encoder ticks make one mm or one degree.

Motor data: goBILDA 5203 Yellow Jacket motors at 12 V, from the goBILDA and
ServoCity product pages (see README.md in this folder). Real speed under load
is lower than no-load speed. Treat every answer as a starting point.

Examples:
    python3 mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38
    python3 mechanism_calc.py slide --motor 312 --motors 2 --load-kg 1.5 --spool-mm 38 --stages 3 --cascade
    python3 mechanism_calc.py arm --motor 117 --ratio 2 --load-kg 0.4 --length-m 0.30
    python3 mechanism_calc.py turret --motor 312 --ratio 5
    python3 mechanism_calc.py flywheel --motor 6000 --ratio 1 --wheel-mm 96

No libraries needed. Python 3.8 or newer.
"""

import argparse
import math

G = 9.81

# rpm: (gear ratio, stall torque kg*cm, encoder ticks per output rev)
MOTORS = {
    6000: (1.0, 1.47, 28.0),
    1620: (3.7, 5.4, 103.8),
    1150: (5.2, 7.9, 145.1),
    312: (19.2, 24.3, 537.7),
    223: (26.9, 38.0, 751.8),
    117: (50.9, 68.4, 1425.1),
}
STALL_CURRENT_A = 9.2  # same for all 5203 motors above, at 12 V


def kgcm_to_nm(kgcm):
    return kgcm * G / 100.0


def verdict(fraction):
    """Our rule of thumb, not a manufacturer rating."""
    if fraction <= 0.25:
        return "OK: well inside the motor's range"
    if fraction <= 0.5:
        return "CAUTION: works, but the motor will get warm if it holds this for long"
    return "TOO HIGH: add reduction, a smaller spool, a shorter arm, or another motor"


def motor_info(rpm):
    if rpm not in MOTORS:
        raise SystemExit(f"Unknown motor {rpm}. Pick one of: {sorted(MOTORS)}")
    return MOTORS[rpm]


def slide(a):
    _, stall_kgcm, ticks = motor_info(a.motor)
    r = a.spool_mm / 2000.0  # m
    # With cascade rigging the first-stage string carries the load times the stage count,
    # and the top stage moves stage-count times as fast as the string.
    mult = a.stages if a.cascade else 1
    force_n = a.load_kg * G * mult
    torque_nm = force_n * r
    stall_total_nm = kgcm_to_nm(stall_kgcm) * a.motors
    frac = torque_nm / stall_total_nm
    string_speed = a.motor / 60.0 * math.pi * a.spool_mm  # mm/s, no load
    top_speed = string_speed * mult
    ticks_per_mm = ticks / (math.pi * a.spool_mm) / mult
    print(f"Linear slide, {a.motors} x {a.motor} RPM, spool {a.spool_mm} mm, "
          f"{'cascade' if a.cascade else 'continuous'} rigging, {a.stages} stage(s)")
    print(f"  Torque needed at the spool: {torque_nm:.3f} N*m")
    print(f"  Share of total stall torque: {frac * 100:.1f} %  -> {verdict(frac)}")
    print(f"  Top-stage speed, no load: {top_speed:.0f} mm/s "
          f"(expect roughly 70 to 80 % of this under load, our estimate)")
    print(f"  Encoder ticks per mm of top-stage travel: {ticks_per_mm:.3f}")


def arm(a):
    _, stall_kgcm, ticks = motor_info(a.motor)
    torque_nm = a.load_kg * G * a.length_m  # worst case: arm horizontal
    stall_at_arm_nm = kgcm_to_nm(stall_kgcm) * a.ratio * a.motors
    frac = torque_nm / stall_at_arm_nm
    arm_rpm = a.motor / a.ratio
    print(f"Arm, {a.motors} x {a.motor} RPM, external ratio {a.ratio}:1, "
          f"{a.load_kg} kg at {a.length_m} m")
    print(f"  Gravity torque when level: {torque_nm:.3f} N*m")
    print(f"  Share of stall torque at the arm: {frac * 100:.1f} %  -> {verdict(frac)}")
    print(f"  Arm speed, no load: {arm_rpm:.1f} RPM = {arm_rpm * 6:.0f} deg/s")
    print(f"  Encoder ticks per arm degree: {ticks * a.ratio / 360:.3f}")
    print(f"  Starting guess for kCos (power to hold level): {frac * 1.0:.3f} "
          f"(measure the real value, see Arm-and-Wrist/README.md)")


def turret(a):
    _, _, ticks = motor_info(a.motor)
    deg_s = a.motor / a.ratio * 6
    print(f"Turret, {a.motor} RPM, ratio {a.ratio}:1")
    print(f"  Turret speed, no load: {deg_s:.0f} deg/s "
          f"(a 90 degree turn takes about {90 / deg_s:.2f} s at no load)")
    print(f"  Encoder ticks per turret degree: {ticks * a.ratio / 360:.3f}")


def flywheel(a):
    _, _, ticks = motor_info(a.motor)
    wheel_rpm = a.motor * a.ratio
    surface = wheel_rpm / 60.0 * math.pi * a.wheel_mm / 1000.0
    print(f"Flywheel, {a.motor} RPM motor, wheel turns {a.ratio} x per motor turn, "
          f"{a.wheel_mm} mm wheel")
    print(f"  Wheel speed, no load: {wheel_rpm:.0f} RPM")
    print(f"  Wheel surface speed, no load: {surface:.2f} m/s")
    print("  Ball exit speed is lower than surface speed. See section 2.7 of")
    print("  07-Docs-and-Calculations/Shooter Trajectory Calculations.md.")
    print(f"  Encoder ticks per second at no-load speed: {a.motor * ticks / 60:.0f}")


def main():
    p = argparse.ArgumentParser(description=__doc__,
                                formatter_class=argparse.RawDescriptionHelpFormatter)
    sub = p.add_subparsers(dest="kind", required=True)

    s = sub.add_parser("slide", help="linear slide or lift")
    s.add_argument("--motor", type=int, default=312)
    s.add_argument("--motors", type=int, default=2)
    s.add_argument("--load-kg", type=float, required=True,
                   help="everything the string lifts: stages, claw, game element")
    s.add_argument("--spool-mm", type=float, required=True)
    s.add_argument("--stages", type=int, default=1)
    s.add_argument("--cascade", action="store_true")
    s.set_defaults(func=slide)

    r = sub.add_parser("arm", help="motor-driven arm")
    r.add_argument("--motor", type=int, default=117)
    r.add_argument("--motors", type=int, default=1)
    r.add_argument("--ratio", type=float, default=1.0, help="external reduction, e.g. 2 for 2:1")
    r.add_argument("--load-kg", type=float, required=True,
                   help="arm plus end effector, treated as one mass at --length-m")
    r.add_argument("--length-m", type=float, required=True,
                   help="pivot to centre of mass")
    r.set_defaults(func=arm)

    t = sub.add_parser("turret", help="turret")
    t.add_argument("--motor", type=int, default=312)
    t.add_argument("--ratio", type=float, default=5.0)
    t.set_defaults(func=turret)

    f = sub.add_parser("flywheel", help="flywheel launcher")
    f.add_argument("--motor", type=int, default=6000)
    f.add_argument("--ratio", type=float, default=1.0,
                   help="wheel turns per motor turn (above 1 = geared up)")
    f.add_argument("--wheel-mm", type=float, required=True)
    f.set_defaults(func=flywheel)

    a = p.parse_args()
    a.func(a)


if __name__ == "__main__":
    main()
