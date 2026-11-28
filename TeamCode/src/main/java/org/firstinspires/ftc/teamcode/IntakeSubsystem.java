package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class IntakeSubsystem {
    private final DcMotor intake;
    private final Servo ball_grabber;
    public IntakeSubsystem (HardwareMap hardwareMap) {


        intake = hardwareMap.get(DcMotor.class, "intake");
        intake.setDirection(DcMotorSimple.Direction.FORWARD);

        ball_grabber = hardwareMap.get(Servo.class, "ball_grabber");
        ball_grabber.setDirection(Servo.Direction.FORWARD);
    }

    public void on() {
        intake.setPower(0.4);
    }

    public void reverse() {
        intake.setPower(-0.4);
    }

    public void off() {
        intake.setPower(0);
    }

    public void down(){ball_grabber.setPosition(-0.85);}

    public void pollen(){ball_grabber.setPosition(-0.45);}

    public void nectar(){ball_grabber.setPosition(-0.3);}

    public void up(){ball_grabber.setPosition(-0.1);}
}

