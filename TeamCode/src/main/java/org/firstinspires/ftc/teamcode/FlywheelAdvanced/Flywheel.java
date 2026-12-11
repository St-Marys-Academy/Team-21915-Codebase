package org.firstinspires.ftc.teamcode.FlywheelAdvanced;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Flywheel {
    private DcMotorEx shooter;
    private double encoderCPM = 28;
    private double kS = 0.098, kV = 0.000209, kP = 0.0023;
    public void init(HardwareMap hwMap) {
        shooter = hwMap.get(DcMotorEx.class, "shooter");
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        shooter.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void setMotorPower(double power) {
        shooter.setPower(power);
    }

    public void stopMotors() {
        shooter.setPower(0);
    }

    public void reverseMotors() {
        shooter.setPower(-1);
    }

    public void setMotorRPM(double targetRpm) {
        // call this every loop
        double error = targetRpm - getRPM();
        double ff = (kV * targetRpm) + kS;
        double fb = error * kP;
        double power = ff + fb;

        setMotorPower(power);
    }

    public double getTicksPerSec() {
        return shooter.getVelocity();
    }

    public double getRPM() {
        return (getTicksPerSec() / encoderCPM) * 60;
    }
}
