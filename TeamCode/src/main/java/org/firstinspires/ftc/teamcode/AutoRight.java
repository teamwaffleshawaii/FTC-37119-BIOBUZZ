package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.subsystems.Windmill;

/**
 * Autonomous sequence: the OpMode chooses the order and waits between actions.
 * Drivetrain handles encoder moves; Launcher and Windmill handle shooting.
 * Controls and action order remain those of FTC 37119.
 */
@Autonomous (name = "AutoRight-1.5 tip")
public class AutoRight extends LinearOpMode {
    // Each subsystem owns one mechanism; this OpMode decides when it acts.
    private final Drivetrain drivetrain = new Drivetrain();
    private final Intake intake = new Intake();
    private final Launcher launcher = new Launcher();
    private final Windmill windmill = new Windmill();

    @Override
    public void runOpMode() {
        // Initialize each mechanism before START, using FTC 37119's own settings.
        drivetrain.init(hardwareMap);
        intake.init(hardwareMap);
        launcher.init(hardwareMap);
        windmill.init(hardwareMap);
        // Initialization finishes before the Driver Station START button is pressed.
        waitForStart();
        if (opModeIsActive() && !isStopRequested()) {
            while (opModeIsActive() && !isStopRequested()) {
                // put what you want your robot to do here

                // Each drive call blocks until its existing busy condition becomes false.
                // Keep the same movement order, rotations, and power.


                //sleep(4500);
                //drivetrain.goForward(0.5,0.25);
                launcher.setMotorVelocity(1120);
                sleep(2050);
                windmill.setMotorPower(0.34);
                //intake.on();
                sleep(1550);
                windmill.setMotorPower(0);
                sleep(250);
                intake.on();
                windmill.setMotorPower(0.37);
                sleep(750);
                windmill.setMotorPower(0);
                launcher.setMotorVelocity(0);
                intake.off();
                sleep(10500);
               /** sleep(200);
                drivetrain.strafeLeft(3.8,0.6);
                sleep(100);
                drivetrain.goBackward(0.65,0.6);
                intake.on();
                sleep(750);
                intake.off();
                sleep(100);
                drivetrain.strafeRight(3.8,0.4);
                sleep(250);
                launcher.setMotorVelocity(1095);
                sleep(1750);
                windmill.setMotorPower(0.6);
                sleep(1550);
                windmill.setMotorPower(0);
                launcher.setMotorVelocity(0);
                */
                drivetrain.goForward(0.5,0.8);
                sleep(250);
                drivetrain.strafeLeft(4,0.8);
                sleep(100);
                intake.on();
                drivetrain.goBackward(0.9,0.65);
                sleep(500);
                /**drivetrain.goForward(0.8,0.65);
                sleep(450);
                drivetrain.goBackward(0.8,0.65);
                **/
                sleep(450);
                intake.off();
                drivetrain.goForward(0.5,0.8);
                sleep(250);
                drivetrain.strafeRight(2,0.8);
                drivetrain.goForward(8,0.8);
                sleep(250);
                drivetrain.turnRight(3.4,0.8);
                drivetrain.strafeLeft(2,0.8);
                launcher.setMotorVelocity(1105);
                sleep(2050);
                windmill.setMotorPower(0.37);
                //intake.on();
                sleep(1550);
                windmill.setMotorPower(0);
                sleep(250);
                windmill.setMotorPower(0.37);
                sleep(750);
                windmill.setMotorPower(0);
                launcher.setMotorVelocity(0);
                sleep(250);
                drivetrain.goForward(0.5,0.8);
                sleep(250);
                drivetrain.turnRight(0.85,0.8);
                sleep(250);
                drivetrain.goForward(2,0.8);
                sleep(250);
                drivetrain.turnLeft(2,0.8);
                sleep(250);
                drivetrain.goBackward(1.5,0.8);
                sleep(250);
                drivetrain.goForward(0.5,0.8);
                sleep(150);
                drivetrain.turnLeft(0.4,0.8);
                sleep(250);
                drivetrain.strafeLeft(0.8,0.8);
                sleep(150);
                drivetrain.goBackward(1,0.8);
                sleep(150);

                /**drivetrain.turnRight(1.7,0.5);
                sleep(200);

                drivetrain.goBackward(0.25,0.6);
                //drivetrain.turnLeft(1,0.4);
**/
                break;  //Break out of loop to stop the code
            }
        }
    }
}
