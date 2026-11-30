
package org.firstinspires.ftc.teamcode.pedro.subsystems;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeSubsystem {

    private final DcMotorEx intake;

    // Substituir pela resolução correta do encoder do motor
    private static final double TICKS_PER_REV = 1.0;

    private static final double POWER_MULTIPLIER = 1.2;

    public IntakeSubsystem(HardwareMap hardwaremap) {
        intake = hardwaremap.get(DcMotorEx.class, "Intake");
    }

    public void runIntake(double power) {
        double increasedPower = power * POWER_MULTIPLIER;

        increasedPower = Math.max(-1.0, Math.min(1.0, increasedPower));

        intake.setPower(increasedPower);
    }

    public double getRPM() {
        double ticksPerSecond = intake.getVelocity();

        return (ticksPerSecond * 60.0) / TICKS_PER_REV;
    }

    public void stop() {
        intake.setPower(0);
    }
}
