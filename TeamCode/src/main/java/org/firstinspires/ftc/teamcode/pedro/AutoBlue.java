
package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.follower.Follower;
import com.pedropathing.paths.Path;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous(name = "Auto Blue - Test", group = "BIOBUZZ")
public class AutoBlue extends OpMode {

    private Follower follower;

    private BluePaths bluePaths;
    private Path[] paths;

    private int currentPathIndex = 0;
    private boolean autoFinished = false;

    @Override
    public void init() {

        // Inicializa as trajetórias
        bluePaths = new BluePaths();
        paths = bluePaths.getAllPaths();

        // Inicializa o Follower
        follower = Constants.create(hardwareMap);

        // Define a posição inicial do robô
        follower.setPose(bluePaths.getStartPose());

        follower.update();

        telemetry.addLine("Auto Blue inicializado");
        telemetry.addData("Quantidade de Paths", paths.length);
        telemetry.update();
    }

    @Override
    public void start() {

        // Inicia a primeira trajetória
        currentPathIndex = 0;
        follower.follow(paths[currentPathIndex]);
    }

    @Override
    public void loop() {

        // Atualiza o Pedro Pathing
        follower.update();

        // Verifica se terminou a trajetória atual
        if (!autoFinished && !follower.isBusy()) {

            currentPathIndex++;

            // Verifica se ainda existem trajetórias
            if (currentPathIndex < paths.length) {

                follower.follow(paths[currentPathIndex]);

            } else {

                autoFinished = true;
            }
        }

        // Telemetria
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());

        telemetry.addData(
                "Heading",
                Math.toDegrees(follower.pose().heading())
        );

        telemetry.addData("Path atual",
                Math.min(currentPathIndex + 1, paths.length));

        telemetry.addData("Follower ocupado", follower.isBusy());
        telemetry.addData("Auto finalizado", autoFinished);

        telemetry.addData("Modo", follower.mode());

        telemetry.update();
    }
}
