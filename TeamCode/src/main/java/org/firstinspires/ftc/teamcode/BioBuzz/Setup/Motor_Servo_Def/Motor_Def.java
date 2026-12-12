package org.firstinspires.ftc.teamcode.BioBuzz.Setup.Motor_Servo_Def;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Motor_Def {

    private DcMotorEx motorEx;
    public void init(HardwareMap hwMap, String motorID) {
        motorEx = hwMap.get(DcMotorEx.class, motorID);
        motorEx.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorEx.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
    }

    public void setMotorVelocity (double V) {
        motorEx.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorEx.setVelocity(V);
    }

    public double getMotorVelocity () {
        return motorEx.getVelocity();
    }
    public void setMotorPower (double pow) {
        motorEx.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motorEx.setPower(pow);
    }

    public double getMotorPower () {
        return motorEx.getPower();
    }

    public void setDirection(DcMotorSimple.Direction direction){
        motorEx.setDirection(direction);
    }

    public void setPosition(int pos, double DegPSec) {
        motorEx.setVelocity(DegPSec, AngleUnit.DEGREES);
        motorEx.setTargetPosition(pos);
        motorEx.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }
    public void setPositionUpKick(int pos, double DegPSec) {
        motorEx.setVelocity(DegPSec, AngleUnit.DEGREES);
        motorEx.setTargetPosition(pos);
        motorEx.setPositionPIDFCoefficients(100);
        motorEx.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }
    public void setPositionDownKick(int pos, double DegPSec) {
        motorEx.setVelocity(DegPSec, AngleUnit.DEGREES);
        motorEx.setTargetPosition(pos);
        motorEx.setPositionPIDFCoefficients(10);
        motorEx.setMode(DcMotor.RunMode.RUN_TO_POSITION);
    }

    public int getPosition(){
        return motorEx.getCurrentPosition();
    }
}
