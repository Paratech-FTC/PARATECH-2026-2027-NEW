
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
    private boolean pathWasBusy = false;
    private boolean initializationError = false;

    @Override
    public void init() {

        telemetry.addLine("Inicializando Auto Blue...");
        telemetry.update();

        try {
            bluePaths = new BluePaths();
            paths = bluePaths.getAllPaths();

            follower = Constants.create(hardwareMap);

            if (follower == null) {
                throw new IllegalStateException("Follower não foi inicializado!");
            }

            if (paths == null || paths.length == 0) {
                throw new IllegalStateException("Nenhum Path encontrado!");
            }

            telemetry.addLine("Auto Blue inicializado!");
            telemetry.addData("Quantidade de Paths", paths.length);

        } catch (Exception e) {

            initializationError = true;

            telemetry.addLine("ERRO NA INICIALIZACAO");
            telemetry.addData("Erro", e.getMessage());
        }

        telemetry.update();
    }

    @Override
    public void start() {

        if (initializationError || follower == null ||
                paths == null || paths.length == 0) {
            autoFinished = true;
            return;
        }

        currentPathIndex = 0;
        autoFinished = false;
        pathWasBusy = false;

        try {
            follower.setPose(bluePaths.getStartPose());

            iniciarPath();

        } catch (Exception e) {

            initializationError = true;
            autoFinished = true;

            telemetry.addData("Erro ao iniciar", e.getMessage());
            telemetry.update();
        }
    }

    private void iniciarPath() {

        if (currentPathIndex >= paths.length) {
            autoFinished = true;
            return;
        }

        pathWasBusy = false;

        follower.follow(paths[currentPathIndex]);
    }

    @Override
    public void loop() {

        if (initializationError || autoFinished) {
            telemetry.addLine("Autonomo parado ou finalizado.");
            telemetry.update();
            return;
        }

        try {

            follower.update();

            if (follower.isBusy()) {

                pathWasBusy = true;

            } else if (pathWasBusy) {

                currentPathIndex++;

                if (currentPathIndex < paths.length) {
                    iniciarPath();
                } else {
                    autoFinished = true;
                }
            }

            telemetry.addData("X", follower.pose().x());
            telemetry.addData("Y", follower.pose().y());

            telemetry.addData(
                    "Heading",
                    Math.toDegrees(follower.pose().heading())
            );

            telemetry.addData(
                    "Path atual",
                    Math.min(currentPathIndex + 1, paths.length)
            );

            telemetry.addData("Follower ocupado", follower.isBusy());
            telemetry.addData("Auto finalizado", autoFinished);

        } catch (Exception e) {

            initializationError = true;
            autoFinished = true;

            telemetry.addLine("ERRO DURANTE O AUTONOMO");
            telemetry.addData("Erro", e.getMessage());
        }

        telemetry.update();
    }
}
