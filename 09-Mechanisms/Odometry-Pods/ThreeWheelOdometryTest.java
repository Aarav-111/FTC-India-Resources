package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

/**
 * Three-wheel (two parallel, one perpendicular) dead-wheel odometry test.
 * Push the robot by hand and watch x, y and heading on the Driver Hub.
 *
 * FTC India Resources, 09-Mechanisms/Odometry-Pods.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * The pod encoders plug into motor encoder ports. Name the MOTOR on that port in the
 * configuration: "odoLeft", "odoRight", "odoBack". The motor itself can still drive.
 *
 * Robot axes: +x forward, +y left, heading counter-clockwise positive.
 */
@TeleOp(name = "Mechanism: 3-Wheel Odometry Test", group = "FTC India Resources")
public class ThreeWheelOdometryTest extends LinearOpMode {

    // goBILDA Swingarm Odometry Pod: 2000 counts per revolution, 48 mm wheel.
    // REV Through Bore Encoder users: 8192 counts per revolution, set your own wheel size.
    static final double COUNTS_PER_REV = 2000.0;
    static final double WHEEL_DIAMETER_MM = 48.0;
    static final double MM_PER_COUNT = Math.PI * WHEEL_DIAMETER_MM / COUNTS_PER_REV;

    // TUNE: distance between the two parallel pods (left to right), in mm.
    static final double TRACK_WIDTH_MM = 300.0;
    // TUNE: how far the back (perpendicular) pod is from the turning centre, in mm.
    // Positive if the pod is in front of the centre, negative if behind.
    static final double FORWARD_OFFSET_MM = -150.0;

    // TUNE: flip any pod whose count goes the wrong way (+1 or -1).
    static final int LEFT_DIR = 1, RIGHT_DIR = 1, BACK_DIR = 1;

    @Override
    public void runOpMode() {
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, "odoLeft");
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, "odoRight");
        DcMotorEx back = hardwareMap.get(DcMotorEx.class, "odoBack");
        for (DcMotorEx m : new DcMotorEx[]{left, right, back}) {
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        }

        double x = 0, y = 0, heading = 0; // mm, mm, radians
        int lastL = 0, lastR = 0, lastB = 0;

        telemetry.addLine("Push the robot by hand. Forward = +x, left = +y.");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            int l = LEFT_DIR * left.getCurrentPosition();
            int r = RIGHT_DIR * right.getCurrentPosition();
            int b = BACK_DIR * back.getCurrentPosition();

            double dL = (l - lastL) * MM_PER_COUNT;
            double dR = (r - lastR) * MM_PER_COUNT;
            double dB = (b - lastB) * MM_PER_COUNT;
            lastL = l; lastR = r; lastB = b;

            // Change in heading from the two parallel pods.
            double dTheta = (dR - dL) / TRACK_WIDTH_MM;
            // Movement in the robot's own frame.
            double dForward = (dL + dR) / 2.0;
            double dStrafe = dB - FORWARD_OFFSET_MM * dTheta;

            // Rotate into the field frame using the heading at the middle of this step.
            double midHeading = heading + dTheta / 2.0;
            x += dForward * Math.cos(midHeading) - dStrafe * Math.sin(midHeading);
            y += dForward * Math.sin(midHeading) + dStrafe * Math.cos(midHeading);
            heading += dTheta;

            if (gamepad1.back) { x = 0; y = 0; heading = 0; }

            telemetry.addData("x (mm)", "%.1f", x);
            telemetry.addData("y (mm)", "%.1f", y);
            telemetry.addData("Heading (deg)", "%.1f", Math.toDegrees(heading));
            telemetry.addData("Raw L / R / B", "%d / %d / %d", l, r, b);
            telemetry.addLine("gamepad1 BACK resets the pose.");
            telemetry.update();
        }
    }
}
