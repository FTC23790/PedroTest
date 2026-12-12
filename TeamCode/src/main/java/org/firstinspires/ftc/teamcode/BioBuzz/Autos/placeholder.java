package org.firstinspires.ftc.teamcode.BioBuzz.Autos;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.BioBuzz.SubSystems.BOTNAME_Drive_System;


@Autonomous(name = "BOTNAME Basic Auto")
public class placeholder extends LinearOpMode {
    BOTNAME_Drive_System DS = new BOTNAME_Drive_System();

    @Override
    public void runOpMode() {
        DS.Drive_MotorCal(hardwareMap);
        waitForStart();
        while (opModeIsActive()) {
            DS.Drive_Grabber(0,-1,0,0.7,0);
            DS.Drive_Running();
            sleep(600);
            DS.Drive_Grabber(0,0,0,0,0);
            DS.Drive_Running();
            sleep(300);
            break;
        }
    }
}
