package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public class ConveyorBelt extends Command {

    private final SparkMax ConveyorBeltHorario = new SparkMax(14, MotorType.kBrushless);
    private final SparkMax ConveyorBeltAntiHorario = new SparkMax(15, MotorType.kBrushless);

    public ConveyorBelt() {
        // Configuração do motor seguidor
        SparkMaxConfig config = new SparkMaxConfig();
        config.follow(14, true); // O motor 15 seguirá o motor 14 com inversão de direção
        ConveyorBeltAntiHorario.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    // CONFIGURAR O SHUTTER PARA RODAR NO SENTIDO HORÁRIO

    public void setConveyorBeltHorario(double speed) {
        ConveyorBeltHorario.set(speed);
    }
    
    public Command runConveyorBeltHorario(double speed) {
        return Commands.runOnce(() -> setConveyorBeltHorario(speed));
    }
    
    public Command stopConveyorBeltHorario() {
        return Commands.runOnce(() -> ConveyorBeltHorario.stopMotor());
    }
    
    //CONFIGURAR O SHUTTER PARA RODAR NO SENTIDO Anti HORÁRIO
    
    public void setConveyorBeltAntiHorario(double speed) {
        ConveyorBeltAntiHorario.set(speed);
    }
    
    public Command runConveyorBeltAntiHorario(double speed) {
        return Commands.runOnce(() -> runConveyorBeltAntiHorario(speed));
    }
    
    public Command stopConveyorBeltAntiHorario() {
        return Commands.runOnce(() -> ConveyorBeltAntiHorario.stopMotor());
    }
    
}
