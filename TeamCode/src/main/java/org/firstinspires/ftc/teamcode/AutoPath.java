package org.firstinspires.ftc.teamcode;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.FlywheelAdvanced.Flywheel;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "AutoPath", group = "Autonomous")
public class AutoPath extends LinearOpMode {

    private Follower follower;
    private DcMotor intake, topIntake;
    private Flywheel shooter = new Flywheel();
    private Servo flap;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(59.1937, 9.4194, 90);
    private final Pose point1 = poseFactory.of(59.231, 24.3547, 270);
    private final Pose point2 = poseFactory.of(31.6239, 9.1194, 180.1);
    private final Pose point3 = poseFactory.of(9.8066, 9.3039, 180.1);
    private final Pose path4Start = poseFactory.of(9.8066, 9.3039, 180.1);
    private final Pose path4 = poseFactory.of(47.4834, 124.5373, 105);
    private final Pose path4Control1 = poseFactory.of(22.8884, 116.9414, 0);
    private final Pose point5 = poseFactory.of(16.8371, 109.2308, 105);

    // Shooting sequence command (similar to Auto.java)
    private Command shootSequence() {
        return sequential(
                instant(() -> flap.setPosition(0.025)),
                waitMs(3000),
                instant(() -> {
                    flap.setPosition(0.18);
                    intake.setPower(1);
                    topIntake.setPower(0.5);
                }),
                waitMs(3000),
                instant(() -> {
                    flap.setPosition(0.025);
                    intake.setPower(0);
                    topIntake.setPower(0);
                })
        );
    }

    private Command intakeSequence() {
        return sequential(
                instant(() -> {
                    intake.setPower(1);
                    topIntake.setPower(0.5);
                })
        );
    }

    private Command intakeStopSequence() {
        return sequential(
                instant(() -> {
                    intake.setPower(0);
                    topIntake.setPower(0);
                })
        );
    }

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                shootSequence(),
                waitMs(500),
                follow(follower, path1()),
                waitMs(500),
                follow(follower, path2()),
                intakeSequence(),
                waitMs(500),
                follow(follower, path3()),
                intakeStopSequence(),
                follow(follower, path4()),
                shootSequence(),
                follow(follower, path5())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = hardwareMap.get(DcMotor.class, "intake");
        topIntake = hardwareMap.get(DcMotor.class, "topIntake");
        topIntake.setDirection(DcMotor.Direction.REVERSE);
        shooter.init(hardwareMap);
        flap = hardwareMap.get(Servo.class, "flap");

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            shooter.setMotorRPM(2400);
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
        }
    }

    public Path path1() {
        return Paths.line(start, point1).constant(point1);
    }

    public Path path2() {
        return Paths.line(point1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).tangent();
    }

    public Path path4() {
        return Paths.curve(path4Start, path4Control1, path4).linear(path4Start, path4);
    }

    public Path path5() {
        return Paths.line(path4, point5).constant(point5);
    }
}
