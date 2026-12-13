package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

/**
 * Starter OpMode for a feeder (indexer) that holds balls and feeds one at a time
 * into a shooter. A distance sensor near the shooter end tells us a ball is ready.
 *
 * FTC India Resources, 09-Mechanisms/Transfer-and-Indexer.
 * Compiles against FTC SDK 12.0.0. NOT robot tested. Values marked TUNE are starting guesses.
 *
 * Robot configuration names: "feeder" (continuous rotation servo),
 * "ballSensor" (any sensor that gives distance, for example a REV Color Sensor V3
 * or REV 2m Distance Sensor configured on an I2C port).
 *
 * Controls (gamepad2): left trigger = load (stage a ball), right bumper = feed one ball.
 */
@TeleOp(name = "Mechanism: Indexer", group = "FTC India Resources")
public class IndexerTeleOp extends LinearOpMode {

    // A ball closer than this to the sensor counts as "staged". TUNE with telemetry.
    static final double BALL_PRESENT_MM = 45.0;
    static final double LOAD_POWER = 0.6;   // slow, so balls do not jam. TUNE
    static final double FEED_POWER = 1.0;   // push one ball into the flywheel. TUNE
    static final double FEED_TIME_S = 0.25; // how long one feed pulse lasts. TUNE

    @Override
    public void runOpMode() {
        CRServo feeder = hardwareMap.get(CRServo.class, "feeder");
        DistanceSensor ballSensor = hardwareMap.get(DistanceSensor.class, "ballSensor");

        ElapsedTime feedTimer = new ElapsedTime();
        boolean feeding = false;
        boolean lastBumper = false;
        int shotsFed = 0;

        waitForStart();

        while (opModeIsActive()) {
            double mm = ballSensor.getDistance(DistanceUnit.MM);
            boolean ballStaged = mm < BALL_PRESENT_MM;

            boolean bumper = gamepad2.right_bumper;
            if (bumper && !lastBumper && ballStaged && !feeding) {
                // In a real robot, also check that the flywheel is at speed here.
                feeding = true;
                feedTimer.reset();
                shotsFed++;
            }
            lastBumper = bumper;

            double power;
            if (feeding) {
                power = FEED_POWER;
                if (feedTimer.seconds() > FEED_TIME_S) feeding = false;
            } else if (gamepad2.left_trigger > 0.2 && !ballStaged) {
                // Move balls up until the first one reaches the sensor, then stop.
                power = LOAD_POWER;
            } else {
                power = 0;
            }
            feeder.setPower(power);

            telemetry.addData("Sensor (mm)", "%.1f", mm);
            telemetry.addData("Ball staged", ballStaged);
            telemetry.addData("Feeding", feeding);
            telemetry.addData("Balls fed", shotsFed);
            telemetry.update();
        }
    }
}
