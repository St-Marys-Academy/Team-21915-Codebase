package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;


public class RobotHardware extends OpMode {

    ElapsedTime flowerTimer = new ElapsedTime();
    boolean waitingForFlower = false;
    private DcMotor leftFront;
    private DcMotor leftBack;
    private DcMotor rightFront;
    private DcMotor rightBack;
    private DcMotor intake;
    private DcMotor shooter;
    private Servo adjusterLeft;
    private Servo adjusterRight;
    private Servo aim;
    private ServoImplEx flowerBarLeft;
    private ServoImplEx flowerBarRight;

    public void motorInit() {
        // Motors
        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        leftBack = hardwareMap.get(DcMotor.class, "leftBack");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooter = hardwareMap.get(DcMotor.class, "shooter");

        // Servos
        adjusterLeft = hardwareMap.get(Servo.class, "adjusterLeft");
        adjusterRight = hardwareMap.get(Servo.class, "adjusterRight");
        aim = hardwareMap.get(Servo.class, "aim");
        flowerBarLeft = hardwareMap.get(ServoImplEx.class, "flowerBarLeft");
        flowerBarRight = hardwareMap.get(ServoImplEx.class, "flowerBarRight");


        // Directions
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        adjusterLeft.setDirection(Servo.Direction.REVERSE);
    }

    public void gamepadControls() {
        if (gamepad1.a) {
            intake.setPower(1.0);
        }
        else if (gamepad1.b) {
            intake.setPower(-1.0);
        }
        else {
            intake.setPower(0);
        }
        if (gamepad1.right_bumper) {
            shooter.setPower(1.0);
        }
        else {
            shooter.setPower(0);
        }
        if (gamepad1.dpad_up) {
            adjusterLeft.setPosition(0.5);
            adjusterRight.setPosition(0.5);
        }
        else if (gamepad1.dpad_down) {
            adjusterLeft.setPosition(0.0);
            adjusterRight.setPosition(0.0);
        }
        if (gamepad1.dpad_right) {
            aim.setPosition(0.5);
        }
        else if (gamepad1.dpad_left) {
            aim.setPosition(0);
        }
        if (gamepad1.right_trigger > 0.1) {
            flowerBarLeft.setPwmEnable();
            flowerBarRight.setPwmEnable();
            flowerBarLeft.setPosition(0.5);
            flowerBarRight.setPosition(0.5);
        }
        else if (gamepad1.left_trigger > 0.1 && !waitingForFlower) {
            flowerBarLeft.setPosition(0);
            flowerBarRight.setPosition(0);
            flowerTimer.reset();
        }
        if (waitingForFlower && flowerTimer.seconds() >= 0.5) {
            flowerBarLeft.setPwmDisable();
            flowerBarRight.setPwmDisable();
            waitingForFlower = false;
        }
    }
}
