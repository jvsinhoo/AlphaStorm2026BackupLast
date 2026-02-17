package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkBase.PersistMode;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;

public class CollectorSub extends Command {

    private final SparkMax CollectorHorario = new SparkMax(14, MotorType.kBrushless);
    private final SparkMax CollectorAntiHorario = new SparkMax(15, MotorType.kBrushless);

    public CollectorSub() {
        // Configuração do motor seguidor
        SparkMaxConfig config = new SparkMaxConfig();
        config.follow(14, true); // O motor 15 seguirá o motor 14 com inversão de direção
        CollectorAntiHorario.configure(config, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    }

    // CONFIGURAR O SHUTTER PARA RODAR NO SENTIDO HORÁRIO

    public void setCollectorHorario(double speed) {
        CollectorHorario.set(speed);
        CollectorAntiHorario.set(-speed);
    }
    
    public Command runCollectorHorario(double speed) {
        return Commands.runOnce(() -> setCollectorHorario(speed));
    }
    
    public Command stopCollectorHorario() {
        return Commands.runOnce(() -> CollectorHorario.stopMotor());
    }
    
}
