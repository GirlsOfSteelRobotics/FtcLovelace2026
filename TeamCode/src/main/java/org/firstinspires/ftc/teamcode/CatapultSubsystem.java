package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class CatapultSubsystem {
    private final DcMotor catapult_right; //Lovelace Catapult
    private final DcMotor catapult_left;


    public CatapultSubsystem(HardwareMap hardwareMap) {


        catapult_left = hardwareMap.get(DcMotor.class, "catapult_left");
        catapult_right = hardwareMap.get(DcMotor.class, "catapult_right");
        catapult_right.setDirection(DcMotorSimple.Direction.FORWARD);
        catapult_left.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void on() {
        catapult_right.setPower(1.0);
        catapult_left.setPower(1.0);
    }

    public void reverse() {
        catapult_right.setPower(-1.0);
        catapult_left.setPower(-1.0);
    }

    public void off() {
        catapult_right.setPower(0);
        catapult_left.setPower(0);
    }


}

