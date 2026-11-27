package org.firstinspires.ftc.teamcode.pedro.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class ShooterzinhoTesteSubsystem {
    private final DcMotor shooter;
    public ShooterzinhoTesteSubsystem(HardwareMap hardwareMap){
        shooter = hardwareMap.get(DcMotor.class,"shooter");
    }
    public void runShooter(double power){shooter.setPower(power);}
}
