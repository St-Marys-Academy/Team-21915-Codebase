package org.firstinspires.ftc.teamcode.FlywheelAdvanced;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class kPTuner extends OpMode {
    Flywheel shooter = new Flywheel();

    public static double kV = 0.000208;
    public double kS = 0.098;
    public double kP = 0.0;
    public double goalRPM = 2500;

    double[] increments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrementIdx = 2;

    @Override
    public void init() {
        shooter.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadRightWasPressed() && incrementIdx < 4) {
            incrementIdx++;
        }
        else if (gamepad1.dpadLeftWasPressed() && incrementIdx > 0) {
            incrementIdx--;
        }

        double currentStep = increments[incrementIdx];

        // change kP
        if (gamepad1.dpadUpWasPressed()) { kP += currentStep; }
        if (gamepad1.dpadDownWasPressed()) { kP -= currentStep; }

        double feedForward = (kV * goalRPM) + kS;
        double error = goalRPM - shooter.getRPM();
        double feedBack = error * kP;

        shooter.setMotorPower(feedForward + feedBack);

        telemetry.addData("Step", "%.6f", currentStep);
        telemetry.addData("kV", "%.6f", kP);
        telemetry.addData("Error", error);
        telemetry.addData("RPM", shooter.getRPM());
    }
}
