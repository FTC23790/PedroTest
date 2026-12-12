package org.firstinspires.ftc.teamcode.BioBuzz.SubSystems;


import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Decode.Setup.Motor_Servo_Setup.Cont_Servo_Setup;
import org.firstinspires.ftc.teamcode.Decode.Setup.Motor_Servo_Setup.Drive_Motor_Setup;
public class BOTNAME_Scoring_System {
    Cont_Servo_Setup ServoDeploy = new Cont_Servo_Setup();
    Drive_Motor_Setup CH1IN = new Drive_Motor_Setup();
    Drive_Motor_Setup EH0OUT = new Drive_Motor_Setup();

    public double OutTPS;
    private boolean InTake_Button;
    private boolean Dropped;
    private boolean Back;
    private boolean DeployPrevious;
    private boolean DeployCurrent;
    private boolean DeployOutput;
    public void Score_MotorCal (HardwareMap hardwareMap) {
        Dropped = false;
        ServoDeploy.init(hardwareMap,"EHS0Deploy");
        CH1IN.init(hardwareMap,"CH1IN");
        EH0OUT.init(hardwareMap,"EH0OUT");
        //EHS1P.init(hardwareMap,"EHS1Pass");
        ServoDeploy.setDirection(DcMotorSimple.Direction.FORWARD);
        CH1IN.setDirection(DcMotorSimple.Direction.REVERSE);
        EH0OUT.setDirection(DcMotorSimple.Direction.REVERSE);
        //EHS1P.setDirection(DcMotorSimple.Direction.FORWARD);
        // setup
        OutTPS = 2800;
        // 2,800 ticks per second for outtake motor
    }

    public void Scoring_Grabber (boolean Intake) {
        InTake_Button = Intake;
    }

    public void Scoring_Running () {

        DeployPrevious = DeployCurrent;
        DeployCurrent = InTake_Button;
        if ((DeployCurrent == true) && (DeployPrevious == false)) {
            DeployOutput = true;
        } else {DeployOutput = false;}

        if (DeployOutput == true) {
            ServoDeploy.setPower(1);
            //TODO find a way to make it wait
            Dropped = true;
        }

        if (Dropped == true) {
            CH1IN.setMotorPower(OutTPS * 1.00);
        };
        // Intake Power to full once dropped
    }
    public void OuttakeSeting (double Percent) {
        EH0OUT.setMotorVelocity(OutTPS * Percent);
        // Outake "Power" to fed in double
    }
}
