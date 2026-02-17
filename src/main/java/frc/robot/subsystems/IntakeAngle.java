package frc.robot.subsystems;

import java.io.ObjectInputFilter.Config;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.servohub.ServoHub.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.CounterBase;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.Spark;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class IntakeAngle extends SubsystemBase {
    private final SparkMax MotorHorarioAngle;  
    private final SparkMax MotorAntiHorarioAngle;
    private final DutyCycleEncoder encoder;
    private static final double m_fullRange = 36;
    private static final double m_expectedZero = 0;


    public IntakeAngle() {
    MotorHorarioAngle = new SparkMax(11, MotorType.kBrushless);
    MotorAntiHorarioAngle = new SparkMax(12, MotorType.kBrushless);
    
    encoder = new DutyCycleEncoder(9, m_fullRange, m_expectedZero);
    encoder.setAssumedFrequency(967.8);
    }

    public double getEncoderDistance() {
        return encoder.get();
    }

    public void setIntakeMotors(double speed) {
        MotorHorarioAngle.set(speed);
        MotorAntiHorarioAngle.set(-speed);
    }


    // public void setZero() {
    //     encoder.re();
    // }

    @Override
    public void periodic() {
        SmartDashboard.putNumber("Encoder", getEncoderDistance());
    }
}