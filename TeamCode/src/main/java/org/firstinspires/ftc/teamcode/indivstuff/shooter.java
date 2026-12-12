//shooter code, not used in the main code yet
//issues with the gamepad

package org.firstinspires.ftc.teamcode.indivstuff;

//2500 and 3500 for shooter speeds


import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;
import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.ftccommon.external.OnCreate;

public class shooter {
    boolean shooterflag = false;
    private DcMotorEx shooter;
    double targetRPM = 1800;

    public void init(HardwareMap hwMap){

        shooter = hwMap.get(DcMotorEx.class, "shooter");
        shooter.setDirection(DcMotorSimple.Direction.FORWARD);
        shooter.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }
    boolean shooterRun = false;
    boolean lastPressed = false;
    public void shooterRun(boolean button1){
        //boolean shootertrue = button1;
        if (button1){
            shooterflag=!shooterflag;
        }


        if (shooterflag) {
            shooter.setVelocity(targetRPM);
        } else {
            shooter.setVelocity(0);
        }
        }
    public double getvelocity() {return Math.abs(shooter.getVelocity()) / 28.0 * 60.0;}
    public void shootatvelocity(double velocity){
        shooter.setVelocity(velocity);
    }
    }




