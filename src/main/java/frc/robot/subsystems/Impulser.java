package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public class Impulser extends Command {

    private final SparkMax Impulser = new SparkMax(14, MotorType.kBrushless);
    
    public Impulser() {
    }

    // CONFIGURAR O SHUTTER PARA RODAR NO SENTIDO HORÁRIO

    public void setImpulser(double speed) {
        Impulser.set(speed);
    }
    
    public Command runImpulser(double speed) {
        return Commands.runOnce(() -> setImpulser(speed));
    }
    
    public Command stopImpulser() {
        return Commands.runOnce(() -> Impulser.stopMotor());
    }
}
