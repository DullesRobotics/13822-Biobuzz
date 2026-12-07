package org.firstinspires.ftc.teamcode;



import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;


@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "RobovikingsTeleOp", group = "Testing")

public class RobovikingsTeleOp extends OpMode {

  DcMotor FLM;
  DcMotor FRM;
  DcMotor BLM;
  DcMotor BRM;
  CRServo intake;
  DcMotor outtake;
  Gamepad prev;
  Gamepad current;
  boolean outtoggle;
  private ElapsedTime runtime = new ElapsedTime();



  /**
   * This method will be called once, when the INIT button is pressed.
   */
  @Override
  public void init() {
    FLM = hardwareMap.get(DcMotor.class, "motor0");
    FRM = hardwareMap.get(DcMotor.class, "motor1");
    BLM = hardwareMap.get(DcMotor.class, "motor2");
    BRM = hardwareMap.get(DcMotor.class, "motor3");
    intake = hardwareMap.get(CRServo.class, "intake");
    outtake = hardwareMap.get(DcMotor.class, "outtake");
    prev = new Gamepad();
    current=new Gamepad();
    telemetry.addData("Status", "Initialized");
    outtoggle = false;

  }



  @Override
  public void start() {
    FLM.setPower(0);
    FRM.setPower(0);
    BLM.setPower(0);
    BRM.setPower(0);
    intake.setPower(0);
    outtake.setPower(0);

    runtime.reset();

  }

  @Override
  public void loop() {


    double ly = -gamepad1.left_stick_y;
    double ry = -gamepad1.right_stick_y;

    double y = -gamepad1.left_stick_y; // Remember, Y stick is reversed!
    double x = gamepad1.left_stick_x * 1.1; // Counteract imperfect strafing
    double rx = gamepad1.right_stick_x;
    prev.copy(current);
    current.copy(gamepad1);

    double denominator = Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
    double frontLeftPower = -(y + x + rx) / (denominator);
    double backLeftPower = -(y - x + rx) / (denominator);
    double frontRightPower = (y - x - rx) / (denominator);
    double backRightPower = (y + x - rx) / (denominator);
    FLM.setPower(frontLeftPower);
    BLM.setPower(backLeftPower);
    FRM.setPower(frontRightPower);
    BRM.setPower(backRightPower);
    if (!(prev.right_trigger > .5) && current.right_trigger > .5) {
      outtoggle = !outtoggle;
    }
    if (outtoggle) {
      outtake.setPower(-.8);
    } else if(gamepad1.right_bumper){
      outtake.setPower(.1);
    } else {
      outtake.setPower(0);
    }
    if (gamepad1.left_trigger > .5) {
      intake.setPower(1);
    } else if(gamepad1.left_bumper){
      intake.setPower(-1);
    }
    else {
      intake.setPower(0);
    }
    telemetry.addData("Outtake",outtoggle);

  }
}