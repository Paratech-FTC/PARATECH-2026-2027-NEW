
package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;

import static com.pedropathing.api.Paths.*;

public class BluePaths {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    // Posições
    private final Pose start = poseFactory.of(85.9159, 132.686, 90);

    private final Pose path1 = poseFactory.of(85.9159, 119.6335, 270);

    private final Pose point2Start = poseFactory.of(85.9159, 119.6335, 0);
    private final Pose point2 = poseFactory.of(133.3041, 132.0619, 90);
    private final Pose point2Control1 = poseFactory.of(123.3883, 111.4567, 0);

    private final Pose point3 = poseFactory.of(133.4333, 137.0122, 90);

    private final Pose point4Start = poseFactory.of(133.4333, 137.0122, 90);
    private final Pose point4 = poseFactory.of(134.5763, 125.9406, 270);

    // Path 1: Linha reta
    public Path path1() {
        return line(start, path1).constant(path1);
    }

    // Path 2: Curva Bezier
    public Path path2() {
        return curve(point2Start, point2Control1, point2)
                .linear(point2Start, point2);
    }

    // Path 3: Linha reta
    public Path path3() {
        return line(point2, point3).constant(point3);
    }

    // Path 4: Linha reta
    public Path path4() {
        return line(point4Start, point4)
                .linear(point4Start, point4);
    }

    // Posição inicial
    public Pose getStartPose() {
        return start;
    }

    // Sequência completa
    public Path[] getAllPaths() {
        return new Path[] {
                path1(),
                path2(),
                path3(),
                path4()
        };
    }
}
