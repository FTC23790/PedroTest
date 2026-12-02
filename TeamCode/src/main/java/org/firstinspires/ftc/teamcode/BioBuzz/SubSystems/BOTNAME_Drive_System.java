package org.firstinspires.ftc.teamcode.BioBuzz.SubSystems;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.BioBuzz.Setup.Motor_Servo_Def.Motor_Def;

public class BOTNAME_Drive_System {
    private double MathX;
    private double DriveX;
    private double MathY;
    private double DriveY;
    private double DriveR;
    private double MathIMUY;
    private double Theta;
    private double NTheta;
    private double rad;
    private double robotAngle;
    private double Power;
    private double RawFR;
    private double RawBR;
    private double RawFL;
    private double RawBL;
    private double MaxRaw;
    private double FR;
    private double FL;
    private double BR;
    private double BL;
    private double DriveTPS;


    Motor_Def FRDrive1 = new Motor_Def();
    // FR motor object
    Motor_Def FLDrive2 = new Motor_Def();
    // BR motor object
    Motor_Def BRDrive3 = new Motor_Def();
    // FL motor object
    Motor_Def BLDrive4 = new Motor_Def();
    // FR motor object
    //varible asighment

    public void Drive_MotorCal (HardwareMap hardwareMap) {
        //TODO
        // need to check and confirm the motor direction
        FRDrive1.init(hardwareMap, "CH0FRDrive");
        FLDrive2.init(hardwareMap, "CH1FLDrive");
        BRDrive3.init(hardwareMap, "CH2BRDrive");
        BLDrive4.init(hardwareMap, "CH3BLDrive");
        //FRDrive1.setDirection(DcMotorSimple.Direction.REVERSE);
        //FLDrive2.setDirection(DcMotorSimple.Direction.FORWARD);
        //BRDrive3.setDirection(DcMotorSimple.Direction.FORWARD);
        //BLDrive4.setDirection(DcMotorSimple.Direction.REVERSE);
        //setup block
        DriveTPS = 2787.625;
        // 2,787.625 ticks per second for drive motors 435 RPM
    }

    public void Drive_Grabber (double StickX, double StickY, double StickR, double PowerMod, double IMUY) {
        MathX = StickX;
        MathY = StickY;
        DriveR = StickR;
        MathIMUY = IMUY;
        Power = PowerMod;
        // feed in info from opmode
    }
    private void Drive_Maths () {
        robotAngle = MathIMUY;
        Theta = Math.atan2(MathY, MathX);
        rad = Math.hypot(MathY, MathX);
        NTheta = AngleUnit.normalizeRadians(Theta - robotAngle);
        DriveY = rad * Math.sin(NTheta);
        DriveX = rad * Math.cos(NTheta);
        // field centraic moduel

        RawFR = +1 * (DriveY - DriveX - DriveR);
        RawFL = +1 * (DriveY + DriveX + DriveR);
        RawBR = -1 * (DriveY + DriveX - DriveR);
        RawBL = -1 * (DriveY - DriveX + DriveR);
        MaxRaw = 1;
        //Dircetion matrix

        if (MaxRaw < Math.abs(RawFR)) {
            MaxRaw = Math.abs(RawFR);
        }
        if (MaxRaw < Math.abs(RawFL)) {
            MaxRaw = Math.abs(RawFL);
        }
        if (MaxRaw < Math.abs(RawBR)) {
            MaxRaw = Math.abs(RawBR);
        }
        if (MaxRaw < Math.abs(RawBL)) {
            MaxRaw = Math.abs(RawBL);
        }
        //speed matrix
    }

    public void Drive_Running () {
        Drive_Maths();
        FR = ( (RawFR / MaxRaw) * Power);
        FL = ( (RawFL / MaxRaw) * Power);
        BR = ( (RawBR / MaxRaw) * Power);
        BL = ( (RawBL / MaxRaw) * Power);
        FRDrive1.setMotorVelocity(FR * DriveTPS);
        FLDrive2.setMotorVelocity(FL * DriveTPS);
        BRDrive3.setMotorVelocity(BR * DriveTPS);
        BLDrive4.setMotorVelocity(BL * DriveTPS);
    }

}

