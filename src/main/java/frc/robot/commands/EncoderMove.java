package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeAngle;

public class EncoderMove extends Command {
    IntakeAngle encoder;
    double setpoint;
    PIDController pid = new PIDController(0.4, 0.0, 0.0);

    public EncoderMove(IntakeAngle encoder, double setpoint) {
        this.encoder = encoder;
        this.setpoint = setpoint;

        pid.setTolerance(1);
    }

    @Override
    public void execute() {
        double output = pid.calculate(encoder.getEncoderDistance(), setpoint);
        output = MathUtil.clamp(output, -.1, .1); 

        encoder.setIntakeMotors(output);
    }

    @Override
    public void end(boolean interrupted) {
        encoder.setIntakeMotors(0);
    }

    
    @Override
    public boolean isFinished() {
        return pid.atSetpoint();
    }
}