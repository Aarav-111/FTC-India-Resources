package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

/**
 * Starter OpMode for a servo-driven adjustable hood.
 * It turns a distance to the target into a hood angle with a lookup table,
 * then turns the hood angle into a servo position.
 *
 * FTC India Resources, 09-Mechanisms/Adjustable-Hood.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration name: "hood" (servo).
 *
 * Controls (gamepad2): dpad up / down = change the test distance by 5 cm.
 */
@TeleOp(name = "Mechanism: Adjustable Hood", group = "FTC India Resources")
public class HoodTeleOp extends LinearOpMode {

    // Distance (cm, shooter exit to target) -> hood angle (degrees).
    // TUNE: fill this from real shots. Start from the maths in
    // 07-Docs-and-Calculations/Shooter Trajectory Calculations.md, then correct it on the field.
    static final double[] DIST_CM = {100, 150, 200, 250, 300};
    static final double[] HOOD_DEG = {55, 48, 42, 38, 35};

    // Servo calibration: the hood angle you measured at two servo positions. TUNE.
    static final double SERVO_A = 0.20, ANGLE_A_DEG = 30;
    static final double SERVO_B = 0.80, ANGLE_B_DEG = 60;

    /** Straight-line interpolation in the table, clipped at both ends. */
    static double interpolate(double x, double[] xs, double[] ys) {
        if (x <= xs[0]) return ys[0];
        if (x >= xs[xs.length - 1]) return ys[ys.length - 1];
        for (int i = 0; i < xs.length - 1; i++) {
            if (x <= xs[i + 1]) {
                double t = (x - xs[i]) / (xs[i + 1] - xs[i]);
                return ys[i] + t * (ys[i + 1] - ys[i]);
            }
        }
        return ys[ys.length - 1];
    }

    static double angleToServo(double angleDeg) {
        double t = (angleDeg - ANGLE_A_DEG) / (ANGLE_B_DEG - ANGLE_A_DEG);
        return Range.clip(SERVO_A + t * (SERVO_B - SERVO_A), 0.0, 1.0);
    }

    @Override
    public void runOpMode() {
        Servo hood = hardwareMap.get(Servo.class, "hood");
        double testDistCm = 200;
        boolean lastUp = false, lastDown = false;

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad2.dpad_up && !lastUp) testDistCm += 5;
            if (gamepad2.dpad_down && !lastDown) testDistCm -= 5;
            lastUp = gamepad2.dpad_up;
            lastDown = gamepad2.dpad_down;

            // On a real robot, use the AprilTag range here instead of testDistCm.
            double angle = interpolate(testDistCm, DIST_CM, HOOD_DEG);
            double pos = angleToServo(angle);
            hood.setPosition(pos);

            telemetry.addData("Distance (cm)", "%.0f", testDistCm);
            telemetry.addData("Hood angle (deg)", "%.1f", angle);
            telemetry.addData("Servo position", "%.3f", pos);
            telemetry.update();
        }
    }
}
