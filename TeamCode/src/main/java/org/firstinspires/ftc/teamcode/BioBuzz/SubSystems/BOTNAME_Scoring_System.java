package org.firstinspires.ftc.teamcode.BioBuzz.SubSystems;


import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Decode.Setup.Motor_Servo_Setup.Cont_Servo_Setup;
import org.firstinspires.ftc.teamcode.BioBuzz.Setup.Motor_Servo_Def.Step_Servo_Def;
import org.firstinspires.ftc.teamcode.BioBuzz.Setup.Motor_Servo_Def.Motor_Def;

public class BOTNAME_Scoring_System {
    Cont_Servo_Setup ServoDeploy = new Cont_Servo_Setup();
    Step_Servo_Def ServoSpin = new Step_Servo_Def();
    Motor_Def InScore = new Motor_Def();
    Motor_Def OutScore = new Motor_Def();
    Motor_Def KickScore = new Motor_Def();

    public double DriveTPS;
    public double OutTPS;
    private boolean InTake_Button;
    private boolean Spin_Button;
    private boolean Kick_Button;
    private boolean Dropped;
    private boolean DeployPrevious;
    private boolean DeployCurrent;
    private boolean DeployOutput;
    private boolean SpinPrevious;
    private boolean SpinCurrent;
    private boolean SpinOutput;
    private double SpinLast;
    private double SpinDiff = 0;
    private double SpinNew ;
    private boolean KickPrevious;
    private boolean KickCurrent;
    private boolean KickOutput;
    private int KickExtend;
    private int KickRetract;
    private double DegPSecUp;
    private double DegPSecDown;
    //rotation rate of the kicker motor


    public void Score_MotorCal (HardwareMap hardwareMap) {
        Dropped = false;
        ServoDeploy.init(hardwareMap,"EHS0Deploy");
        ServoSpin.init(hardwareMap, "CHS0Spin");
        InScore.init(hardwareMap,"CH1IN");
        OutScore.init(hardwareMap,"EH0OUT");
        KickScore.init(hardwareMap,"CH3Kick");
        ServoDeploy.setDirection(DcMotorSimple.Direction.FORWARD);
        // no setDirection for ServoSpin
        InScore.setDirection(DcMotorSimple.Direction.REVERSE);
        OutScore.setDirection(DcMotorSimple.Direction.REVERSE);
        KickScore.setDirection(DcMotorSimple.Direction.REVERSE);
        // setup
        DriveTPS = 2800;
        //OutTPS = ???;
        // 2,800 ticks per second for 435 rpm motors
        //TODO need to find out the TPS for the 6k rmp out motor
        KickExtend = 20;
        KickRetract = 0;
        DegPSecUp = 1000;
        DegPSecDown = 20;
        SpinLast=0;
        //set numbers based of starting pos and the needed kick force
    }

    public void Scoring_Grabber (boolean Intake , boolean Spin , boolean Kick) {
        InTake_Button = Intake;
        Spin_Button = Spin;
        Kick_Button = Kick;
    }

    public void Scoring_Running () {

        DeployPrevious = DeployCurrent;
        DeployCurrent = InTake_Button;
        if ((DeployCurrent == true) && (DeployPrevious == false)) {
            DeployOutput = true;
        } else {DeployOutput = false;}
        // rising edge bool wave dectector for the deploy button

        SpinPrevious = SpinCurrent;
        SpinCurrent = Spin_Button;
        if ((SpinCurrent == true) && (SpinPrevious == false)) {
            SpinOutput = true;
        } else {SpinOutput = false;}
        // rising edge bool wave dectector for the spin button

        KickPrevious = KickCurrent;
        KickCurrent = Kick_Button;
        if ((KickCurrent == true) && (KickPrevious == false)) {
            KickOutput = true;
        } else {KickOutput = false;}
        // rising edge bool wave dectector for the kick button

        if (KickOutput == true) {
            KickScore.setPositionUpKick(KickExtend, DegPSecUp);
        } // kick after button

        if ((KickScore.getPosition()) >= (KickExtend)) {
            KickScore.setPositionDownKick(KickRetract, DegPSecDown);
        } //set it back after the kick

        if (SpinOutput == true) {
            SpinLast = ServoSpin.getPosition();
            SpinDiff = 0.333;
            // set aount to be 120 deg to cycle spindexer
            SpinNew = SpinLast + SpinDiff;
            ServoSpin.setPosition(SpinNew);
            // thing to cycle the spindexer
        }

        if (DeployOutput == true) {
            ServoDeploy.setPower(1);
            // servo keeps spining, gives it some flair
            //TODO, starts spining the intake before it drops, make it wait somehow
            Dropped = true;
        }

        if (Dropped == true) {
            InScore.setMotorPower(DriveTPS * 1.00);
        };
        // Intake Power to full once dropped

    }
    public void OuttakeSeting (double Percent) {
        //OutScore.setMotorVelocity(OutTPS * Percent);
        // Outake "Power" to fed in double
        // broken rn due to no tps for 6k rpm
        //TODO fix, need the tps for 6K rpm outtake motor
    }

    public double Spin_telementry () {
        return ServoSpin.getPosition();
    }
    public int Kick_telementry () {
        return KickScore.getPosition();
    }
}
