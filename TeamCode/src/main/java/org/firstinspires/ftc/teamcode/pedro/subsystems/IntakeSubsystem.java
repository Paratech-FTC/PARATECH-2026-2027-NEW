package org.firstinspires.ftc.teamcode.pedro.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeSubsystem{
    private final DcMotor intake;

    public IntakeSubsystem(HardwareMap hardwaremap){
        intake = hardwaremap.get(DcMotor.class, "intake");
    }

    public void runIntake(double power) { intake.setPower(power); }
}
