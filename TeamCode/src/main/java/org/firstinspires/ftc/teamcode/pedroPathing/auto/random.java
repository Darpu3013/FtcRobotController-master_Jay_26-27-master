package org.firstinspires.ftc.teamcode.pedroPathing.auto;

import static com.pedropathing.api.Paths.line;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous(name = "Auto2", group = "Auto")
public class random extends OpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private int pathState = 0;
    private final Pose startPose = poseFactory.of(85, 132, 270);
    private final Pose path1Pose = poseFactory.of(125, 35, 180);

    private Path path1() {
        return line(startPose, path1Pose).linear(startPose, path1Pose);
    }

    private void autonomousPathUpdate() {
        switch (pathState) {
            case 0:
                follower.follow(path1());
                pathState = 1;
                break;

            case 1:
                if (!follower.isBusy()) {

                    pathState = -1;
                }
                break;

            default:
                break;
        }
    }

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void start() {
        pathState = 0;
    }

    @Override
    public void loop() {
        follower.update();
        autonomousPathUpdate();

        telemetry.addData("Path State", pathState);
        telemetry.addData("X", follower.pose().x());
        telemetry.addData("Y", follower.pose().y());
        telemetry.addData("Heading", Math.toDegrees(follower.pose().heading()));
        telemetry.update();
    }
}
