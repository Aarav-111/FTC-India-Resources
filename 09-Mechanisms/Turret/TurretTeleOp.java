package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.util.Range;

/**
 * Starter OpMode for a motor-driven turret with soft limits.
 * The aim angle can come from the driver or from an AprilTag bearing
 * (see 05-Vision-AprilTag/CameraAimTeleOp.java for the camera part).
 *
 * FTC India Resources, 09-Mechanisms/Turret.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration name: "turret" (motor).
 *
 * Controls (gamepad2): right stick X = turn, B = face forward.
 */
@TeleOp(name = "Mechanism: Turret", group = "FTC India Resources")
public class TurretTeleOp extends LinearOpMode {

    // goBILDA 312 RPM Yellow Jacket: about 537.7 ticks per output revolution.
    static final double MOTOR_TICKS_PER_REV = 537.7;
    // Reduction from motor pulley or gear to the turret ring. TUNE, for example 5:1.
    static final double TURRET_RATIO = 5.0;
    static final double TICKS_PER_DEG = MOTOR_TICKS_PER_REV * TURRET_RATIO / 360.0;

    // Soft limits protect the wires. TUNE to your wiring. 0 = facing forward at INIT.
    static final double MIN_DEG = -120.0;
    static final double MAX_DEG = 120.0;

    static final double DEG_PER_LOOP = 3.0; // manual turn speed. TUNE
    static final double TURN_POWER = 0.6;   // TUNE

    @Override
    public void runOpMode() {
        DcMotorEx turret = hardwareMap.get(DcMotorEx.class, "turret");
        turret.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        // The turret must face forward when you press INIT.
        turret.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        turret.setTargetPosition(0);
        turret.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        turret.setTargetPositionTolerance(5); // ticks, TUNE

        double targetDeg = 0;
        telemetry.addLine("Turret must face forward at INIT.");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            targetDeg += gamepad2.right_stick_x * DEG_PER_LOOP;
            if (gamepad2.b) targetDeg = 0;

            // To aim with a camera instead, set:
            //   targetDeg = currentDeg + detection.ftcPose.bearing;
            // and keep the clip below so the turret never winds up the wires.
            targetDeg = Range.clip(targetDeg, MIN_DEG, MAX_DEG);

            turret.setTargetPosition((int) Math.round(targetDeg * TICKS_PER_DEG));
            turret.setPower(TURN_POWER);

            double currentDeg = turret.getCurrentPosition() / TICKS_PER_DEG;
            telemetry.addData("Turret angle / target (deg)", "%.1f / %.1f", currentDeg, targetDeg);
            telemetry.addData("At limit", targetDeg <= MIN_DEG || targetDeg >= MAX_DEG);
            telemetry.update();
        }
    }
}
