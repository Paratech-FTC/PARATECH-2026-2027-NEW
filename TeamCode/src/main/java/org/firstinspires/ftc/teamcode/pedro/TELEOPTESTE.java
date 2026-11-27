
package org.firstinspires.ftc.teamcode.pedro;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import org.firstinspires.ftc.teamcode.pedro.subsystems.IntakeSubsystem;
import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp(name = "Teste Odometria")
public class TELEOPTESTE extends OpMode {

    private PinpointLocalizer localizer;
    private DcMotor intake;
    @Override
    public void init() {

        localizer = new PinpointLocalizer(
                hardwareMap,
                Constants.localizerConfig
        );

        localizer.setPose(Pose.zero());
    }

    @Override
    public void init_loop() {
        atualizarTelemetria();
    }

    @Override
    public void loop() {
        atualizarTelemetria();
    }

    private void atualizarTelemetria() {

        localizer.update();

        Pose pose = localizer.pose();

        telemetry.addData("X", pose.x());
        telemetry.addData("Y", pose.y());
        telemetry.addData("Heading", pose.heading());

        telemetry.addData("Intake ativo?",intake.isBusy());

        telemetry.update();
    }
    private void subsystems(){
        if (gamepad1.right_bumper){
            intake.setPower(1.0);
        } else if (gamepad1.left_bumper) {
            intake.setPower(-1.0);
        } else{
            intake.setPower(0);
        }
    }
}
