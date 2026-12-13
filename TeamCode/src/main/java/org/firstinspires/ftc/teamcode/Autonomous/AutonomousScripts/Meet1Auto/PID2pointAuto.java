package org.firstinspires.ftc.teamcode.Autonomous.AutonomousScripts.Meet1Auto;

import static org.firstinspires.ftc.teamcode.Autonomous.AutonomousScripts.Meet1Auto.PinpointPositionHold.P_HEADING;
import static org.firstinspires.ftc.teamcode.Autonomous.AutonomousScripts.Meet1Auto.PinpointPositionHold.P_TRANSLATION;

import android.annotation.SuppressLint;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Modules.PIDController;
import org.firstinspires.ftc.teamcode.Modules.Utils.EditablePose2D;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.riptideUtil;
import org.opencv.core.Mat;

import java.util.ArrayList;
import java.util.List;
import java.util.jar.Attributes;
import java.util.zip.DeflaterInputStream;

@Config
@TeleOp(name="PID2PointAuto")
public class PID2pointAuto extends LinearOpMode {
    ArrayList<EditablePose2D> points = new ArrayList<EditablePose2D>(List.of(
            new EditablePose2D(12, -12, Math.toRadians(90), DistanceUnit.INCH),
            new EditablePose2D(-12, 24, Math.toRadians(270), DistanceUnit.INCH),
            new EditablePose2D(-24, 12, Math.toRadians(0), DistanceUnit.INCH)
    ));
    Robot robot;
    private GoBildaPinpointDriver pinpoint;
    double targetX;
    double targetY;
    double targetHeading;
    @Override
    public void runOpMode() {
        robot = new Robot(hardwareMap);

        PIDController xController = new PIDController(riptideUtil.LAT_KP, riptideUtil.LAT_KI, riptideUtil.LAT_KD);
        PIDController yController = new PIDController(riptideUtil.VERT_KP, riptideUtil.VERT_KI, riptideUtil.VERT_KD);
        PIDController hController = new PIDController(riptideUtil.TURN_KP, riptideUtil.TURN_KI, riptideUtil.TURN_KD);

        pinpoint = hardwareMap.get(GoBildaPinpointDriver.class, "pinpoint");

        pinpoint.setEncoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        pinpoint.setEncoderDirections(GoBildaPinpointDriver.EncoderDirection.FORWARD, GoBildaPinpointDriver.EncoderDirection.FORWARD);
        pinpoint.setOffsets(0.0, 3.5, DistanceUnit.INCH);
        pinpoint.resetPosAndIMU();

        int i  = 0;
        waitForStart();
        while (opModeIsActive()) {
            targetX = points.get(i).getX(DistanceUnit.INCH);
            targetY = points.get(i).getY(DistanceUnit.INCH);
            targetHeading = points.get(i).getH();

            double currentX = pinpoint.getPosX(DistanceUnit.INCH);
            double currentY = pinpoint.getPosY(DistanceUnit.INCH);
            double currentHeading = pinpoint.getHeading(AngleUnit.RADIANS);

            double dh;
            if (targetHeading - currentHeading > 360/(2 * (Math.PI))) {dh = (targetHeading - currentHeading) - 360;}
            else dh = targetHeading - currentHeading;

            double turn = hController.calculate(0, dh);

            double fx = xController.calculate(currentX, targetX);
            double fy = yController.calculate(currentY, targetY);

            double rotX = fx * Math.cos(currentHeading) + fy * Math.sin(currentHeading);
            double rotY = -fx * Math.sin(currentHeading) + fy * Math.cos(currentHeading);

            double flPower = rotY + rotX + turn;
            double blPower = rotY - rotX + turn;
            double frPower = rotY - rotX - turn;
            double brPower = rotY + rotX - turn;

            double max = Math.max(Math.max(Math.abs(flPower), Math.abs(blPower)),
                    Math.max(Math.abs(frPower), Math.abs(brPower)));
            if (max > 1.0) {
                flPower /= max;
                blPower /= max;
                frPower /= max;
                brPower /= max;
            }

            robot.getDrivetrain().setWheelPowers(flPower, frPower, brPower, blPower);

            telemetry.addData("Mode", "GOING TO POSITION");
            telemetry.addData("Target (X, Y)", "%.1f, %.1f", targetX, targetY);

            if (Math.abs(currentX - targetX) <= 0.5 &&
                    Math.abs(currentY - targetY) <= 0.5 &&
                    Math.abs(currentHeading - targetHeading) <= 0.5 &&
                    i < points.size())
                i++;
        }

    }
























    //    private static ArrayList <EditablePose2D> points;
//    private int pointIndex = 0;
//    private boolean ifDone = false;
//
//    public PID2pointAuto() {
//        points = new ArrayList<EditablePose2D>();
//
//    }

//    public double[] run(double currentX, double currentY, double currentHeading) {
//        if (pointIndex >= points.size()) {
//            ifDone = true;
//            return new double[] {0, 0, 0, 0};
//        }
//
//
//        double errorX = points.get(pointIndex).getX(DistanceUnit.INCH) - currentX;
//        double errorY = points.get(pointIndex).getY(DistanceUnit.INCH) - currentY;
//        double errorHeading = points.get(pointIndex).getH() - currentHeading;
//
//        if (Math.hypot(errorX, errorY ) <= 1.5) pointIndex++;
//
//        if (pointIndex >= points.size()) {
//            ifDone = true;
//            return new double[] {0, 0, 0, 0};
//        }
//
//        while (errorHeading > Math.PI) errorHeading -= 2 * Math.PI;
//        while (errorHeading < -Math.PI) errorHeading += 2 * Math.PI;
//
//        double fx = errorY * P_TRANSLATION;
//        double fy = -errorX * P_TRANSLATION;
//        double turn = errorHeading * P_HEADING;
//
//        double rotX = fx * Math.cos(currentHeading) + fy * Math.sin(currentHeading);
//        double rotY = -fx * Math.sin(currentHeading) + fy * Math.cos(currentHeading);
//
//        double lfPower = rotY + rotX + turn;
//        double lrPower = rotY - rotX + turn;
//        double rfPower = rotY - rotX - turn;
//        double rrPower = rotY + rotX - turn;
//
//        double max = Math.max(Math.max(Math.abs(lfPower), Math.abs(lrPower)),
//                    Math.max(Math.abs(rfPower), Math.abs(rrPower)));
//        if (max > 1.0) {
//            lfPower /= max;
//            lrPower /= max;
//            rfPower /= max;
//            rrPower /= max;
//        }
//
//        return new double[] {lfPower, lrPower, rfPower, rrPower};
//
//    }

//    public static void addPoint(double x, double y, double h) {points.add(new EditablePose2D(x, y, h, DistanceUnit.INCH));}
//    public void addPose(EditablePose2D pose) {points.add(pose);}
//    public double getPosX(int index) {
//        return points.get(index).getX(DistanceUnit.INCH);
//    }
//    public double getPosY(int index) {
//        return points.get(index).getX(DistanceUnit.INCH);
//    }
//    public void setPosX(int index, double newVal) {points.get(index).setX(newVal, DistanceUnit.INCH);}
//    public void setPosY(int index, double newVal) {points.get(index).setY(newVal, DistanceUnit.INCH);}
//    public void removePoint(int index) {points.remove(index);}
//    public boolean isDone() {
//        return ifDone;
//    }
}
