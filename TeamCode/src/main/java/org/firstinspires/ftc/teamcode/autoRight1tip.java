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
@Autonomous(name = "AutoRight-1tip")
public class autoRight1tip extends LinearOpMode {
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
                launcher.setMotorVelocity(1115);
                sleep(2050);
                windmill.setMotorPower(0.34);
                //intake.on();
                sleep(1550);
                windmill.setMotorPower(0);
                sleep(250);
                intake.on();
                windmill.setMotorPower(0.37);
                sleep(950);
                windmill.setMotorPower(0);
                launcher.setMotorVelocity(0);
                intake.off();
                sleep(500);

                drivetrain.goForward(0.5,0.8);
                sleep(250);
                drivetrain.strafeLeft(4,0.8);
                sleep(100);
                intake.on();
                drivetrain.goBackward(0.9,0.65);
                sleep(250);
                /**drivetrain.goForward(0.8,0.65);
                 sleep(450);
                 drivetrain.goBackward(0.8,0.65);
                 **/
                sleep(250);
                intake.off();
                drivetrain.goForward(6.5,0.65);
                sleep(250);
                drivetrain.strafeLeft(1.9,0.65);
                drivetrain.turnRight(1.5,0.5);
                 sleep(200);
                break;  //Break out of loop to stop the code
            }
        }
    }
}


