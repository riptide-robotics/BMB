package org.firstinspires.ftc.teamcode.UnitTests;

import static org.firstinspires.ftc.teamcode.riptideUtil.intakeServoDown;
import static org.firstinspires.ftc.teamcode.riptideUtil.intakeServoUp;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Modules.Sequencer.SequencedOpMode;

@TeleOp(name = "QuickTest")
public class QuickTest extends SequencedOpMode {
    @Override
    public void onStart() {

    }

    @Override
    public void onLoop() {
        if (gamepad2.right_bumper){
            robot.getIntake().setIntakePosition(intakeServoDown);
        }
        if (gamepad2.left_bumper){
            robot.getIntake().setIntakePosition(intakeServoUp);
        }
    }
}
