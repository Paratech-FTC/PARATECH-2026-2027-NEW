package org.firstinspires.ftc.teamcode.pedro.subsystems;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Lombadinhateste {
    private Servo servo;
    private boolean ativa = false;
    private boolean botaoAnterior = false;

    // ajustar com testes
    public static final double POS_REPOUSO = 0.0;
    public static final double POS_ATIVA = 0.7;

    public void init(HardwareMap hardwareMap) {
        servo = hardwareMap.get(Servo.class, "lombadinha");
        servo.setPosition(POS_REPOUSO);
    }

    // Chame todo loop passando o botão (ex: gamepad1.x)
    public void alternar(boolean botao) {
        if (botao && !botaoAnterior) {
            ativa = !ativa;
            servo.setPosition(ativa ? POS_ATIVA : POS_REPOUSO);
        }
        botaoAnterior = botao;
    }

    // Pro autônomo
    public void ativar() { ativa = true; servo.setPosition(POS_ATIVA); }
    public void recolher() { ativa = false; servo.setPosition(POS_REPOUSO); }
}