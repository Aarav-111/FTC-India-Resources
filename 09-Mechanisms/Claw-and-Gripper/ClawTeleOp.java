package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * Starter OpMode for a one-servo claw with toggle control.
 *
 * FTC India Resources, 09-Mechanisms/Claw-and-Gripper.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration name: "claw" (servo).
 *
 * Controls (gamepad2): right bumper toggles open and closed.
 */
@TeleOp(name = "Mechanism: Claw", group = "FTC India Resources")
public class ClawTeleOp extends LinearOpMode {

    // TUNE: find these with the servo programmer or by nudging in this OpMode.
    // Closed should squeeze the game element lightly, not stall the servo hard.
    static final double OPEN = 0.35;
    static final double CLOSED = 0.62;

    @Override
    public void runOpMode() {
        Servo claw = hardwareMap.get(Servo.class, "claw");

        boolean closed = false;
        boolean lastBumper = false;
        claw.setPosition(OPEN);

        waitForStart();

        while (opModeIsActive()) {
            // Toggle only on the moment the button goes down (edge detection).
            boolean bumper = gamepad2.right_bumper;
            if (bumper && !lastBumper) {
                closed = !closed;
            }
            lastBumper = bumper;

            claw.setPosition(closed ? CLOSED : OPEN);

            telemetry.addData("Claw", closed ? "CLOSED" : "OPEN");
            telemetry.addData("Servo position", "%.2f", claw.getPosition());
            telemetry.update();
        }
    }
}
