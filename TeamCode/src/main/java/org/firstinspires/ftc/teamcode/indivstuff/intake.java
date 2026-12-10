//vivian 9/26/26 intake!

package org.firstinspires.ftc.teamcode.indivstuff;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class intake {
    //makes the motor
    private DcMotor intakeMotor;
    private DcMotorEx mainIndexer;
    private CRServo servoindexer;

    boolean indexerFlag=false;
    boolean intakeFlag=false;


    //sets the motor direction, name, and sets the run mode (encoder)
    public void init(HardwareMap hwMap) {
        intakeMotor = hwMap.get(DcMotor.class, "intakeMotor");
        intakeMotor.setDirection(DcMotor.Direction.REVERSE);
        intakeMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        mainIndexer = hwMap.get(DcMotorEx.class, "rampMotor");
        mainIndexer.setDirection(DcMotorSimple.Direction.FORWARD);
        mainIndexer.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        servoindexer = hwMap.get(CRServo.class, "rampServo");
        servoindexer.setDirection(CRServo.Direction.FORWARD);
    }
    //method for actually running the code, sets the motor speed to different values
    //depending on which bumper was pressed
//    public void intakeRun(boolean button1, boolean button2){
//            if (button1 == true){
//                intakeMotor.setPower(1);
//            } else if (button2 == true) {
//                intakeMotor.setPower(-1);
//            } else if (button1 != true) {
//                intakeMotor.setPower(0);
//            } else if (button2 != true) {
//                intakeMotor.setPower(0);
//            }
//        }
    public void intakeRun (boolean indexerin) {

        if (indexerin) {
            indexerFlag =!indexerFlag;
            if(indexerFlag){
            mainIndexer.setPower(.5);
            } else {
                mainIndexer.setPower(0);

            }}
    }
    public void servoindexer(boolean indexerservo){
        if (indexerservo) {
            indexerFlag =!indexerFlag;
            if(indexerFlag){
            servoindexer.setPower(.5);
        } else {
            servoindexer.setPower(0);
        }}
    }
}
//front_left_drive = port 0
//front_right_drive = port 1
//back_left drive = port 2
//back_right_drive = port 3
//rampServo = port 0
//port 1 = rights
//pusher = port 2
//all above is for control hub