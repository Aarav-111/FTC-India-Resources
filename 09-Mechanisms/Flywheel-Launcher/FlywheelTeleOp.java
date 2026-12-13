package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;

/**
 * Starter OpMode for a flywheel launcher with closed-loop velocity control.
 * Shows a "ready" flag only when the wheel is close to its target speed,
 * so you feed a ball only when the shot will be repeatable.
 *
 * FTC India Resources, 09-Mechanisms/Flywheel-Launcher.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration name: "flywheel" (motor with encoder cable plugged in).
 *
 * Controls (gamepad2): Y = spin up, A = stop, dpad up / down = +/- 100 RPM.
 */
@TeleOp(name = "Mechanism: Flywheel", group = "FTC India Resources")
public class FlywheelTeleOp extends LinearOpMode {

    // goBILDA 6000 RPM Yellow Jacket (1:1): 28 encoder ticks per output revolution.
    static final double TICKS_PER_REV = 28.0;
    // Gear or belt ratio from motor to flywheel (wheel turns per motor turn). TUNE.
    static final double MOTOR_TO_WHEEL = 1.0;
    // Fastest measured speed of YOUR motor at full power, in ticks per second. TUNE:
    // run at power 1.0 with a charged battery and read the telemetry below.
    static final double MAX_TICKS_PER_SEC = 2600.0;

    static final double READY_BAND = 0.03; // within 3 % of target. TUNE

    static double rpmToTicksPerSec(double motorRpm) {
        return motorRpm * TICKS_PER_REV / 60.0;
    }

    @Override
    public void runOpMode() {
        DcMotorEx flywheel = hardwareMap.get(DcMotorEx.class, "flywheel");
        flywheel.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        flywheel.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        // A flywheel should coast down, not brake, to save the gearbox and belt.
        flywheel.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        // A common FTC starting point: F = 32767 / max ticks per second, P = F / 10,
        // I = P / 10, D = 0. Then tune by watching recovery after each shot.
        double f = 32767.0 / MAX_TICKS_PER_SEC;
        double p = f / 10.0;
        double i = p / 10.0;
        flywheel.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER,
                new PIDFCoefficients(p, i, 0.0, f));

        double targetMotorRpm = 4000; // TUNE from your trajectory maths
        boolean spinning = false;
        boolean lastUp = false, lastDown = false;

        waitForStart();

        while (opModeIsActive()) {
            if (gamepad2.y) spinning = true;
            if (gamepad2.a) spinning = false;
            if (gamepad2.dpad_up && !lastUp) targetMotorRpm += 100;
            if (gamepad2.dpad_down && !lastDown) targetMotorRpm -= 100;
            lastUp = gamepad2.dpad_up;
            lastDown = gamepad2.dpad_down;

            double targetTps = spinning ? rpmToTicksPerSec(targetMotorRpm) : 0.0;
            flywheel.setVelocity(targetTps);

            double actualTps = flywheel.getVelocity();
            double actualMotorRpm = actualTps * 60.0 / TICKS_PER_REV;
            boolean ready = spinning
                    && Math.abs(actualTps - targetTps) <= READY_BAND * targetTps;

            telemetry.addData("Target motor RPM", "%.0f", targetMotorRpm);
            telemetry.addData("Actual motor RPM", "%.0f", actualMotorRpm);
            telemetry.addData("Wheel RPM", "%.0f", actualMotorRpm * MOTOR_TO_WHEEL);
            telemetry.addData("Ticks/s (for MAX_TICKS_PER_SEC)", "%.0f", actualTps);
            telemetry.addData("READY TO FEED", ready);
            telemetry.update();
        }
    }
}
