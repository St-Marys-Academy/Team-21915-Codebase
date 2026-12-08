package org.firstinspires.ftc.teamcode;

import com.pedropathing.follower.Follower;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.pedro.Constants;

@TeleOp
public class PedroRobotCentric extends OpMode {

    private final int TARGET_RPM = 2500;
    private Follower follower;
    private DcMotor intake;
    private DcMotorEx shooter;
    private Servo adjusterLeft, adjusterRight;
    private Servo aim;
    private Servo flap;

    @Override
    public void init() {
        follower = Constants.create(hardwareMap);
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooter = hardwareMap.get(DcMotorEx.class, "shooter");
        adjusterLeft = hardwareMap.get(Servo.class, "adjusterLeft");
        adjusterRight = hardwareMap.get(Servo.class, "adjusterRight");
        aim = hardwareMap.get(Servo.class, "aim");
        flap = hardwareMap.get(Servo.class, "flap");

        adjusterLeft.setDirection(Servo.Direction.REVERSE);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
        aim.setDirection(Servo.Direction.REVERSE);
    }

    @Override
    public void loop() {
        follower.manual(
                -gamepad2.left_stick_y,
                -gamepad2.left_stick_x,
                -gamepad2.right_stick_x
        );
        follower.update();
        double currentRPM = (shooter.getVelocity() / 28) * 60;
        telemetry.addData("Current RPM", currentRPM);
        if (gamepad2.right_trigger > 0.1) {
            intake.setPower(gamepad2.right_trigger);
        }
        else if (gamepad2.left_trigger > 0.1) {
            intake.setPower(-gamepad2.left_trigger);
        }
        else {
            intake.setPower(0);
        }
        if (gamepad1.right_bumper) {
            shooter.setVelocity((TARGET_RPM / 60.0) * 28);
            if (currentRPM < TARGET_RPM + 50 && currentRPM > TARGET_RPM - 50) {
                gamepad1.rumble(50);
                gamepad2.rumble(50);
            }
        }
        else if (gamepad1.left_bumper) {
            shooter.setPower(-1.0);
        }
        else {
            shooter.setPower(0);
        }
        if (gamepad1.dpad_up) {
            adjusterLeft.setPosition(0.3);
            adjusterRight.setPosition(0.3);
        }
        else if (gamepad1.dpad_down) {
            adjusterLeft.setPosition(0.0);
            adjusterRight.setPosition(0.0);
        }
        if (gamepad1.dpad_right) {
            aim.setPosition(0);
        }
        else if (gamepad1.dpad_left) {
            aim.setPosition(1);
        }
        if (gamepad1.y) {
            flap.setPosition(0.18);
        }
        else if (gamepad1.x) {
            flap.setPosition(0.025);
        }
    }
}