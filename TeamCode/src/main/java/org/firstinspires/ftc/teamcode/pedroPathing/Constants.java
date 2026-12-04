package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class Constants {

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("Pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-2.5149434007058935);
        c.yPodOffset.set(0.038491968564161164);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("FL Motor");
        c.frontRightName.set("FR Motor");
        c.backLeftName.set("BL Motor");
        c.backRightName.set("BR Motor");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.25963497217223785);
                Controller secondaryTranslationalForward = Controller.proportional(0.09592818464341431);
                Controller primaryTranslationalLateral = Controller.proportional(0.33264792288652284);
                Controller secondaryTranslationalLateral = Controller.proportional(0.1229045189903685);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.012114096209634927));
                c.brake.set(Controller.proportionalFeedforward(0.010296981778189688));

                c.headingFeedback.set(Controller.proportional(3.573310296002921));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.051744221848045134, 0.004678175132920805));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11272510369983069, 0.07151357904167496));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001179890918344839, 0.0016484388337099627));

                c.maxAchievableForwardVelocity.set(81.51431321446498);
                c.maxAchievableStrafeVelocity.set(68.39488304131618);
                c.naturalForwardDeceleration.set(28.628100838831898);
                c.naturalStrafeDeceleration.set(54.662195466120224);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

}


