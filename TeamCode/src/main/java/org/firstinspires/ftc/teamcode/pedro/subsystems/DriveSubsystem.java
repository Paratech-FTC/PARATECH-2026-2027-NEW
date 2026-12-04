package org.firstinspires.ftc.teamcode.pedro.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DriveSubsystem {

    private final DcMotor frontLeft;
    private final DcMotor backLeft;
    private final DcMotor frontRight;
    private final DcMotor backRight;

    private static final double HEADING_SIGN = 1.0;
    private static final double DRIVE_SIGN = 1.0;
    private static final double STRAFE_SIGN = 1.0;
    private static final double TURN_SIGN = 1.0;

    private static final double STRAFE_FACTOR = 1.1;
    private static final double DEADZONE = 0.12;

    private static final boolean ROTACAO_PRIORITARIA = true;
    private static final boolean TRAVAR_DIRECOES = true;

    public DriveSubsystem(HardwareMap hardwareMap) {

        frontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        backLeft = hardwareMap.get(DcMotor.class, "BackLeft");
        frontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        backRight = hardwareMap.get(DcMotor.class, "BackRight");

        // Mesma configuração do código original
        frontLeft.setDirection(DcMotorSimple.Direction.FORWARD);
        backLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        frontRight.setDirection(DcMotorSimple.Direction.FORWARD);
        backRight.setDirection(DcMotorSimple.Direction.FORWARD);

        frontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        frontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        stop();
    }

    public void driveRobotCentric(
            double forward,
            double strafe,
            double turn

    ) {

        double y = -DRIVE_SIGN * deadzone(forward);
        double x = STRAFE_SIGN * deadzone(strafe);
        double rx = TURN_SIGN * deadzone(turn);
        x *= STRAFE_FACTOR;

        // Travar movimentação nas oito direções
        if (TRAVAR_DIRECOES) {

            double magnitude = Math.min(Math.hypot(x, y), 1.0);

            if (magnitude > 0) {

                double passo = Math.PI / 4.0;
                double angulo = Math.atan2(y, x);
                double angulo8 = Math.round(angulo / passo) * passo;

                x = magnitude * Math.cos(angulo8);
                y = magnitude * Math.sin(angulo8);
            }
        }

        // Mistura mecanum
        double denominator = Math.max(
                Math.abs(y) + Math.abs(x) + Math.abs(rx),
                1.0
        );

        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        setMotorPowers(
                frontLeftPower,
                backLeftPower,
                frontRightPower,
                backRightPower
        );
    }
    public void driveFieldCentric(
            double forward,
            double strafe,
            double turn,
            double heading
    ) {

        double y = -DRIVE_SIGN * deadzone(forward);
        double x = STRAFE_SIGN * deadzone(strafe);
        double rx = TURN_SIGN * deadzone(turn);

        // Travar movimentação nas oito direções
        if (TRAVAR_DIRECOES) {

            double magnitude = Math.min(Math.hypot(x, y), 1.0);

            if (magnitude > 0) {

                double passo = Math.PI / 4.0;
                double angulo = Math.atan2(y, x);
                double angulo8 = Math.round(angulo / passo) * passo;

                x = magnitude * Math.cos(angulo8);
                y = magnitude * Math.sin(angulo8);
            }
        }

        // Rotação tem prioridade
        if (ROTACAO_PRIORITARIA && rx != 0) {
            x = 0;
            y = 0;
        }

        // Corrigir sinal do heading, se necessário
        double robotHeading = HEADING_SIGN * heading;

        // Transformação Field-Centric
        double rotX = x * Math.cos(-robotHeading)
                - y * Math.sin(-robotHeading);

        double rotY = x * Math.sin(-robotHeading)
                + y * Math.cos(-robotHeading);

        x = rotX;
        y = rotY;

        x *= STRAFE_FACTOR;

        // Mistura mecanum
        double denominator = Math.max(
                Math.abs(y) + Math.abs(x) + Math.abs(rx),
                1.0
        );

        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;

        setMotorPowers(
                frontLeftPower,
                backLeftPower,
                frontRightPower,
                backRightPower
        );
    }

    private double deadzone(double value) {

        if (Math.abs(value) < DEADZONE) {
            return 0.0;
        }

        return Math.signum(value)
                * (Math.abs(value) - DEADZONE)
                / (1.0 - DEADZONE);
    }

    private void setMotorPowers(
            double frontLeftPower,
            double backLeftPower,
            double frontRightPower,
            double backRightPower
    ) {

        frontLeft.setPower(frontLeftPower);
        backLeft.setPower(backLeftPower);
        frontRight.setPower(frontRightPower);
        backRight.setPower(backRightPower);
    }

    public void stop() {
        setMotorPowers(0, 0, 0, 0);
    }
}