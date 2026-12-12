package org.firstinspires.ftc.teamcode.BioBuzz.Setup.Motor_Servo_Def;

import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Step_Servo_Def {
    private Servo servo;

    public void init(HardwareMap hwMap, String servoID) {
        servo = hwMap.get(Servo.class, servoID);
    }
    public void setPosition (double Pos) {
        servo.setPosition(Pos);
    }
    public double getPosition (){
        return servo.getPosition();
    }
}
