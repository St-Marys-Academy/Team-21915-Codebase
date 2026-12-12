package org.firstinspires.ftc.teamcode;

import static java.lang.Thread.sleep;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.FlywheelAdvanced.Flywheel;

@Autonomous
public class Auto extends LinearOpMode {
    ElapsedTime pauseTimer = new ElapsedTime();
    private DcMotor leftFront, leftBack, rightFront, rightBack;
    private DcMotor intake;
    private Flywheel shooter = new Flywheel();
    private Servo adjusterLeft, adjusterRight;
    private Servo aim;
    private Servo flap;

    @Override
    public void runOpMode() {
        leftFront = hardwareMap.get(DcMotor.class, "leftFront");
        leftBack = hardwareMap.get(DcMotor.class, "leftBack");
        rightFront = hardwareMap.get(DcMotor.class, "rightFront");
        rightBack = hardwareMap.get(DcMotor.class, "rightBack");
        intake = hardwareMap.get(DcMotor.class, "intake");
        shooter.init(hardwareMap);
        adjusterLeft = hardwareMap.get(Servo.class, "adjusterLeft");
        adjusterRight = hardwareMap.get(Servo.class, "adjusterRight");
        aim = hardwareMap.get(Servo.class, "aim");
        flap = hardwareMap.get(Servo.class, "flap");

        leftFront.setDirection(DcMotor.Direction.REVERSE);
        leftBack.setDirection(DcMotor.Direction.REVERSE);
        adjusterLeft.setDirection(Servo.Direction.REVERSE);
        aim.setDirection(Servo.Direction.REVERSE);

        waitForStart();

        flap.setPosition(0.025);
        pauseTimer.reset();
        while (opModeIsActive() && pauseTimer.seconds() < 3) {
            shooter.setMotorRPM(2400);
            telemetry.addData("RPM", shooter.getRPM());
            telemetry.update();
        }
        flap.setPosition(0.18);
        intake.setPower(1);
        pauseTimer.reset();
        while (opModeIsActive() && pauseTimer.seconds() < 2) {
            shooter.setMotorRPM(2400);
            telemetry.addData("RPM", shooter.getRPM());
            telemetry.update();
        }
        intake.setPower(0);
        shooter.stopMotors();
        backward(500);
//        left(2500);
    }
    public void backward(int time) {
        leftFront.setPower(-0.5);
        leftBack.setPower(-0.5);
        rightFront.setPower(-0.5);
        rightBack.setPower(-0.5);
        sleep(time);
    }

    public void left(int time) {
        leftFront.setPower(-0.5);
        leftBack.setPower(0.5);
        rightFront.setPower(0.5);
        rightBack.setPower(-0.5);
        sleep(time);
    }
}
