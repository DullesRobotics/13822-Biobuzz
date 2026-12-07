package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="Leave Auton", group="Auton")
public class RobovikesAutonLeave extends LinearOpMode {
    
    private ElapsedTime runtime = new ElapsedTime();
    private DcMotor FLM;
    private DcMotor FRM;
    private DcMotor BLM;
    private DcMotor BRM;

    double cpr = 103.8;
    double diameter = 96; //mm
    double circ = diameter*Math.PI;
    @Override
    public void runOpMode() {

        FLM = hardwareMap.get(DcMotor.class, "motor0");
        FRM = hardwareMap.get(DcMotor.class, "motor1");
        BLM = hardwareMap.get(DcMotor.class, "motor2");
        BRM = hardwareMap.get(DcMotor.class, "motor3");
        FLM.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        FLM.setTargetPosition((int)(-(1000/circ)*cpr));
        FLM.setMode(DcMotor.RunMode.RUN_TO_POSITION);

        waitForStart();
        runtime.reset();
        FLM.setPower(-.5);
        FRM.setPower(.5);
        BLM.setPower(-.5);
        BRM.setPower(.5);
        while(opModeIsActive()) {
            if(runtime.milliseconds()>10000 || !FLM.isBusy()) {
                FLM.setPower(0);
                FRM.setPower(0);
                BLM.setPower(0);
                BRM.setPower(0);
            }
            telemetry.addData("runtime",runtime.milliseconds());
            telemetry.addData("position",FLM.getCurrentPosition());
            telemetry.addData("target",FLM.getTargetPosition());
            telemetry.addData("running",FLM.isBusy());
        }
    }
}
