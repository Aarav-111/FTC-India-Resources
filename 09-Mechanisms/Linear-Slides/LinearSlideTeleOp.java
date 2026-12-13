package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;

/**
 * Starter OpMode for a two-motor linear slide (lift).
 *
 * FTC India Resources, 09-Mechanisms/Linear-Slides.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration names: "liftLeft" and "liftRight" (motors).
 *
 * Controls (gamepad2):
 *   A = bottom, X = low, Y = high, right stick Y = manual nudge.
 */
@TeleOp(name = "Mechanism: Linear Slide", group = "FTC India Resources")
public class LinearSlideTeleOp extends LinearOpMode {

    // goBILDA 312 RPM Yellow Jacket: about 537.7 encoder ticks per output revolution.
    static final double TICKS_PER_REV = 537.7;
    // Spool diameter in mm. TUNE: measure your own spool where the string sits.
    static final double SPOOL_DIAMETER_MM = 38.0;
    static final double TICKS_PER_MM = TICKS_PER_REV / (Math.PI * SPOOL_DIAMETER_MM);

    // Heights in mm above the bottom. TUNE for your robot and the game task.
    static final double BOTTOM_MM = 0;
    static final double LOW_MM = 250;
    static final double HIGH_MM = 600;
    // Never drive past this. TUNE: about 10 mm less than full mechanical travel.
    static final double MAX_MM = 650;

    static final double MOVE_POWER = 0.9;   // TUNE
    static final double NUDGE_MM_PER_LOOP = 4.0; // TUNE

    @Override
    public void runOpMode() {
        DcMotorEx left = hardwareMap.get(DcMotorEx.class, "liftLeft");
        DcMotorEx right = hardwareMap.get(DcMotorEx.class, "liftRight");

        // One motor usually faces the other way. Flip whichever one runs backwards.
        right.setDirection(DcMotorSimple.Direction.REVERSE);

        for (DcMotorEx m : new DcMotorEx[]{left, right}) {
            m.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
            // Start every match with the slide fully down, so zero means bottom.
            m.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            m.setTargetPosition(0);
            m.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            m.setTargetPositionTolerance(10); // ticks, TUNE
        }

        double targetMm = BOTTOM_MM;
        telemetry.addLine("Slide must be fully down at INIT.");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            if (gamepad2.a) targetMm = BOTTOM_MM;
            if (gamepad2.x) targetMm = LOW_MM;
            if (gamepad2.y) targetMm = HIGH_MM;

            // Stick up is negative on FTC gamepads, so subtract.
            targetMm -= gamepad2.right_stick_y * NUDGE_MM_PER_LOOP;
            targetMm = Range.clip(targetMm, BOTTOM_MM, MAX_MM);

            int targetTicks = (int) Math.round(targetMm * TICKS_PER_MM);
            left.setTargetPosition(targetTicks);
            right.setTargetPosition(targetTicks);
            left.setPower(MOVE_POWER);
            right.setPower(MOVE_POWER);

            telemetry.addData("Target (mm)", "%.0f", targetMm);
            telemetry.addData("Left / Right (ticks)", "%d / %d",
                    left.getCurrentPosition(), right.getCurrentPosition());
            telemetry.addData("Current L / R (A)", "%.2f / %.2f",
                    left.getCurrent(CurrentUnit.AMPS),
                    right.getCurrent(CurrentUnit.AMPS));
            telemetry.update();
        }
    }
}
