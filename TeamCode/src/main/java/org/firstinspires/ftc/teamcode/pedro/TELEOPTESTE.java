package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.PinpointLocalizer;

import org.firstinspires.ftc.teamcode.pedro.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.pedro.subsystems.IntakeSubsystem;

@TeleOp(name = "Testezinho TELEOP")
public class TELEOPTESTE extends OpMode {

    private PinpointLocalizer localizer;
    private DriveSubsystem drivetrain;
    private IntakeSubsystem intake;

    private double fieldHeadingOffset;
    private boolean backAnterior;

    @Override
    public void init() {

        localizer = new PinpointLocalizer(
                hardwareMap,
                Constants.localizerConfig
        );

        localizer.setPose(Pose.zero());

        drivetrain = new DriveSubsystem(hardwareMap);
        intake = new IntakeSubsystem(hardwareMap);

        telemetry.addLine("TELEOP INICIALIZADA");
        telemetry.update();
    }

    @Override
    public void start() {

        localizer.update();

        fieldHeadingOffset = localizer.pose().heading();

        backAnterior = gamepad1.back;
    }

    @Override
    public void loop() {

        localizer.update();

        Pose pose = localizer.pose();

        // Reset da referência da frente da arena
        boolean backAtual = gamepad1.back;

        if (backAtual && !backAnterior) {
            fieldHeadingOffset = pose.heading();
        }

        backAnterior = backAtual;

        // Heading relativo à arena
        double fieldHeading = pose.heading() - fieldHeadingOffset;

        // Controle do drivetrain
        drivetrain.driveRobotCentric(
                gamepad1.left_stick_y,
                gamepad1.left_stick_x  ,
                gamepad1.right_stick_x
        );

        // Controle do Intake
        controlarIntake();

        // Telemetria
        telemetry.addData("X", pose.x());
        telemetry.addData("Y", pose.y());

        telemetry.addData(
                "Heading Pinpoint",
                Math.toDegrees(pose.heading())
        );

        telemetry.addData(
                "Heading Arena",
                Math.toDegrees(fieldHeading)
        );

        telemetry.addData(
                "Intake",
                gamepad1.right_bumper ? "Sentido 1" :
                        gamepad1.left_bumper ? "Sentido 2" : "Parado"
        );

        telemetry.addLine("BACK = redefinir frente da arena");

        telemetry.update();
    }

    private void controlarIntake() {
        //Código para os bumpers do controle ao invés dos triggers

        /* if (gamepad1.right_bumper) {
            intake.runIntake(1.0);

        } else if (gamepad1.left_bumper) {
            intake.runIntake(-1.0);

        } else {
            intake.runIntake(0);
        } */

        if (gamepad1.right_bumper) {
            intake.runIntake(1.0);

        } else if (gamepad1.left_bumper) {
            intake.runIntake(-1.0);

        } else {
            intake.runIntake(0);
        }
    }

    @Override
    public void stop() {

        drivetrain.stop();
        intake.runIntake(0);
    }
}