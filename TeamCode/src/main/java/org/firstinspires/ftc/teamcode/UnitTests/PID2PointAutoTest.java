package org.firstinspires.ftc.teamcode.UnitTests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Autonomous.AutonomousScripts.Meet1Auto.PID2pointAuto;

@TeleOp (name = "PID2PointRunner")
public class PID2PointAutoTest {
    public void runThing() {
        PID2pointAuto pid2Point = new PID2pointAuto();

        pid2Point.addPoint(10, 10, 0);

        pid2Point.run(0, 0, 0);
    }

}
