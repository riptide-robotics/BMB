package org.firstinspires.ftc.teamcode.UnitTests;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Config
@TeleOp(name = "Motor Tuner")
public class TestBlocker extends LinearOpMode {

    //public ElapsedTime timer;
    DcMotor motor;

    @Override
    public void runOpMode() throws InterruptedException {
        motor = hardwareMap.dcMotor.get("motor");

        waitForStart();
        //timer.reset();
        //timer.startTime();

        while (opModeIsActive()) {
            if (gamepad1.right_bumper) {
                motor.setPower(0.5);
            } else if (gamepad1.left_bumper) {
                motor.setPower(-0.5);
            } else {
                motor.setPower(0);
            }
        }

    }
}
