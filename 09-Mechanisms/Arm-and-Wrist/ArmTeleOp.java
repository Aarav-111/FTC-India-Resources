package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

/**
 * Starter OpMode for a motor-driven arm with a servo wrist.
 * Uses a P controller plus a gravity feedforward term (kCos * cos(angle)).
 *
 * FTC India Resources, 09-Mechanisms/Arm-and-Wrist.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration names: "arm" (motor), "wrist" (servo).
 *
 * Controls (gamepad2):
 *   A = stowed, X = pick up, Y = score, dpad left/right = wrist.
 */
@TeleOp(name = "Mechanism: Arm and Wrist", group = "FTC India Resources")
public class ArmTeleOp extends LinearOpMode {

    // goBILDA 117 RPM Yellow Jacket: about 1425.1 ticks per output revolution.
    static final double MOTOR_TICKS_PER_REV = 1425.1;
    // External reduction from motor to arm, for example a 2:1 belt or gear. TUNE.
    static final double EXTERNAL_RATIO = 2.0;
    static final double TICKS_PER_DEG = MOTOR_TICKS_PER_REV * EXTERNAL_RATIO / 360.0;

    // Angle of the arm at INIT, measured from horizontal (forward). The arm must rest
    // here when you press INIT. TUNE: for example -30 degrees if it rests on a hard stop.
    static final double START_ANGLE_DEG = -30.0;

    // Arm targets in degrees from horizontal. TUNE.
    static final double STOW_DEG = -30.0;
    static final double PICK_DEG = -20.0;
    static final double SCORE_DEG = 100.0;

    // Controller gains. TUNE: start kP small, find kCos first (see README).
    static final double K_P = 0.02;   // power per degree of error
    static final double K_COS = 0.12; // power needed to hold the arm level
    static final double MAX_POWER = 0.7;

    // Wrist servo positions (0 to 1). TUNE so the claw stays level.
    static final double WRIST_MIN = 0.15;
    static final double WRIST_MAX = 0.85;

    @Override
    public void runOpMode() {
        DcMotorEx arm = hardwareMap.get(DcMotorEx.class, "arm");
        Servo wrist = hardwareMap.get(Servo.class, "wrist");

        arm.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        arm.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // We run our own controller, so use RUN_WITHOUT_ENCODER (the encoder still counts).
        arm.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        double targetDeg = STOW_DEG;
        double wristPos = 0.5;
        ElapsedTime loopTimer = new ElapsedTime();

        telemetry.addLine("Arm must rest at its start angle at INIT.");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad2.a) targetDeg = STOW_DEG;
            if (gamepad2.x) targetDeg = PICK_DEG;
            if (gamepad2.y) targetDeg = SCORE_DEG;

            double angleDeg = START_ANGLE_DEG + arm.getCurrentPosition() / TICKS_PER_DEG;
            double error = targetDeg - angleDeg;

            double feedforward = K_COS * Math.cos(Math.toRadians(angleDeg));
            double power = Range.clip(K_P * error + feedforward, -MAX_POWER, MAX_POWER);
            arm.setPower(power);

            if (gamepad2.dpad_left) wristPos -= 0.01;
            if (gamepad2.dpad_right) wristPos += 0.01;
            wristPos = Range.clip(wristPos, WRIST_MIN, WRIST_MAX);
            wrist.setPosition(wristPos);

            telemetry.addData("Arm angle / target (deg)", "%.1f / %.1f", angleDeg, targetDeg);
            telemetry.addData("Power (FF part)", "%.2f (%.2f)", power, feedforward);
            telemetry.addData("Wrist", "%.2f", wristPos);
            telemetry.addData("Loop (ms)", "%.1f", loopTimer.milliseconds());
            loopTimer.reset();
            telemetry.update();
        }
    }
}
