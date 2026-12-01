package org.firstinspires.ftc.teamcode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ServoImpl;
import com.qualcomm.robotcore.hardware.ServoImplEx;
import com.qualcomm.robotcore.util.ElapsedTime;

@TeleOp
public class ManualRobotCentric extends OpMode {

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
    /**
     * Basic mecanum driving
     */
    private void mecanum_drive() {

        // Y and X are combined to make a fraction that creates the power values for the motors. RX is for rotating the robot and only applies to the right stick
        double y = -gamepad1.left_stick_y;
        // Factor to counteract imperfect strafing
        double x = gamepad1.left_stick_x * 1.1;
        double rx = gamepad1.right_stick_x;
        // Denominator is the largest motor power (absolute value) or 1.
        // This ensures all powers maintain the same ratio, but only if one is outside of the range [-1, 1].
        double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1.3);
        // This is the final fraction that calculates the motor powers.
        leftFront.setPower((y + x + rx) / denominator);
        leftBack.setPower(((y - x) + rx) / denominator);
        rightFront.setPower(((y - x) - rx) / denominator);
        rightBack.setPower(((y + x) - rx) / denominator);
    }
    @Override
    public void init() {
        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        leftBack = hardwareMap.get(DcMotor.class, "leftBack");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooter = hardwareMap.get(DcMotor.class, "shooter");
        adjusterLeft = hardwareMap.get(Servo.class, "adjusterLeft");
        adjusterRight = hardwareMap.get(Servo.class, "adjusterRight");
        aim = hardwareMap.get(Servo.class, "aim");
        flowerBarLeft = hardwareMap.get(Servo.class, "flowerBarLeft"); // BROKEN RIGHT NOW FIX THIS
        flowerBarRight = hardwareMap.get(Servo.class, "flowerBarRight");
        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        adjusterLeft.setDirection(Servo.Direction.REVERSE);
        flowerBarLeft.setDirection(Servo.Direction.REVERSE);
    }
    @Override
    public void loop() {
        mecanum_drive();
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
