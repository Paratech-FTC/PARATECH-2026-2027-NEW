package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.pedro.subsystems.DriveSubsystem;
import org.firstinspires.ftc.teamcode.pedro.subsystems.IntakeSubsystem;
import org.firstinspires.ftc.teamcode.pedro.subsystems.Lombadinhateste;
import org.firstinspires.ftc.teamcode.pedro.subsystems.ShooterSubsystem;

@TeleOp(name = "Testezinho TELEOP")
public class TELEOPTESTE extends OpMode {

    // Sensores e subsistemas
    private PinpointLocalizer localizer;
    private DriveSubsystem drivetrain;
    private IntakeSubsystem intake;
    private Lombadinhateste lombada;
    private ShooterSubsystem shooter;

    // Referência de heading da arena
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

        lombada = new Lombadinhateste();
        lombada.init(hardwareMap);

        shooter = new ShooterSubsystem(hardwareMap);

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

        // Reset da referência da frente da arena (BACK)
        boolean backAtual = gamepad1.back;
        if (backAtual && !backAnterior) {
            fieldHeadingOffset = pose.heading();
        }
        backAnterior = backAtual;

        // Heading relativo à arena
        double fieldHeading = pose.heading() - fieldHeadingOffset;

        // Drivetrain
        drivetrain.driveFieldCentric(
                gamepad1.left_stick_y,
                gamepad1.left_stick_x,
                gamepad1.right_stick_x,
                fieldHeading
        );

        // Mecanismos
        controlarIntake();
        controlarShooter();
        lombada.alternar(gamepad1.a); // A liga/desliga a lombadinha

        // Telemetria
        telemetry.addData("X", pose.x());
        telemetry.addData("Y", pose.y());
        telemetry.addData("Heading Pinpoint", Math.toDegrees(pose.heading()));
        telemetry.addData("Heading Arena", Math.toDegrees(fieldHeading));
        telemetry.addData("Intake",
                gamepad1.right_bumper ? "Sentido 1" :
                        gamepad1.left_bumper ? "Sentido 2" : "Parado");
        telemetry.addData("Shooter velocidade", shooter.getVelocity());
        telemetry.addData("Shooter pronto", shooter.isReady());
        telemetry.addLine("BACK = redefinir frente da arena");
        telemetry.addLine("A = liga/desliga lombadinha");
        telemetry.addLine("RT = shooter");
        telemetry.update();
    }

    private void controlarIntake() {
        //Controlar Intake
        if (gamepad1.right_bumper) {
            intake.runIntake(1.0);
        } else if (gamepad1.left_bumper) {
            intake.runIntake(-1.0);
        } else {
            intake.runIntake(0);
        }
    }

    private void controlarShooter() {
        // Liga enquanto o right trigger estiver apertado
        if (gamepad1.right_trigger > 0.5) {
            shooter.setShooterPower(shooter.targetVelocity);
        } else {
            shooter.setShooterPower(0);
        }
    }

    @Override
    public void stop() {
        drivetrain.stop();
        intake.runIntake(0);
        shooter.setShooterPower(0);
    }
}