// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of

// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.Controle;
import frc.robot.commands.EncoderMove;
import frc.robot.subsystems.ShooterGamePieceSub;
import frc.robot.subsystems.CollectorSub;
import frc.robot.subsystems.ConveyorBelt;
import frc.robot.subsystems.Impulser;
import frc.robot.subsystems.SwerveSubsystem;
import swervelib.SwerveInputStream;

import java.io.File;
import java.util.stream.Collector;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;
import com.pathplanner.lib.commands.PathPlannerAuto;
import com.pathplanner.lib.path.PathPlannerPath;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.Filesystem;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.PrintCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.POVButton;

public class RobotContainer {

    // public final ConveyorBelt conveyorBeltSub = new ConveyorBelt();
    // public final ShooterGamePieceSub shooterSub = new ShooterGamePieceSub();
    // public final Impulser impulser = new Impulser();
    // public final CollectorSub collector = new CollectorSub();
    
    // Aqui iniciamos o swerve
    private SwerveSubsystem swerve = new SwerveSubsystem(new File(Filesystem.getDeployDirectory(), "swerve"));

    // É criado o escolhedor de autônomo
    private final SendableChooser<Command> autoChooser;
    // private final SendableChooser<String> m_Chooser;

    // Controle de Xbox, troque para o qual sua equipe estará utilizando

    private CommandXboxController xboxMovimentacao = new CommandXboxController(Controle.xboxControle);

    private CommandXboxController xboxSubSystems = new CommandXboxController(Controle.xboxAlga);

    SwerveInputStream driveAngularVelocity = SwerveInputStream.of(swerve.getSwerveDrive(),
            () -> xboxMovimentacao.getLeftY() * 1,
            () -> xboxMovimentacao.getLeftX() * 1)
            .withControllerRotationAxis(() -> xboxMovimentacao.getRightX() * -1)
            .deadband(Constants.Controle.DEADBAND)
            .scaleTranslation(0.8)
            .allianceRelativeControl(true);

    

    // SwerveInputStream driveDirectAngle = driveAngularVelocity.copy()
    // .withControllerHeadingAxis(() -> xboxMovimentacao.getRightX() * 1,
    // () -> xboxMovimentacao.getRightY() * -1)
    // .headingWhile(true);

    public RobotContainer() {

        // NamedCommands.registerCommand("CollectorSub", Commands.runOnce(() -> {collector.runCollectorHorario(1);}));
        // NamedCommands.registerCommand("ShooterGamePieceSub", Commands.runOnce(() -> {shooterSub.runShooterHorario(1);}));
        // autoChooser = new SendableChooser<>();
        autoChooser = AutoBuilder.buildAutoChooser();
        SmartDashboard.putData("Choose Auto: ", autoChooser);
        // autoChooser.addOption("BlueTopAuto", "BlueTopAuto");
        // autoChooser.addOption("TestAuto", "TestAuto");


        // Configure the trigger bindings
        configureBindings();
    }

    // Função onde os eventos (triggers) são configurados
    private void configureBindings() {

        Command driveFieldOrientedAngularVelocity = swerve.driveFieldOriented(driveAngularVelocity);
        swerve.setDefaultCommand(driveFieldOrientedAngularVelocity);

        xboxMovimentacao.a().onTrue(Commands.runOnce(swerve::zeroGyro, swerve));

        // xboxMovimentacao.rightBumper().whileTrue(swerve.alignInDegress(
        // () -> MathUtil.applyDeadband(xboxMovimentacao.getLeftY(),
        // Constants.Controle.DEADBAND),
        // () -> MathUtil.applyDeadband(xboxMovimentacao.getLeftX(),
        // Constants.Controle.DEADBAND),
        // 45));

        // xboxMovimentacao.leftBumper().whileTrue(swerve.alignInDegress(
        // () -> MathUtil.applyDeadband(xboxMovimentacao.getLeftY(),
        // Constants.Controle.DEADBAND),
        // () -> MathUtil.applyDeadband(xboxMovimentacao.getLeftX(),
        // Constants.Controle.DEADBAND),
        // -45));

        // if (!Robot.isReal()) {
        // xboxMovimentacao.start()
        // .onTrue(Commands.runOnce(() -> swerve.resetOdometry(new Pose2d(3, 3, new
        // Rotation2d()))));
        // }


        /*---------- PARTE DO Shooter DO CORAL ----------*/

        // xboxSubSystems.rightTrigger().whileTrue((ShooterSubsystem.runShooterHorario(-.7))) // LIGAR O Shooter NA
        //                                                                                    // VELOCIDADE ALTA
        //             .onFalse(ShooterSubsystem.stopShooterHorario());

        // xboxSubSystems.leftBumper().whileTrue((ShooterSubsystem.runShooterHorario(.3)))   // LIGAR Os Shooters AO
        //                                                                                         // CONTRÁRIO
        //         .whileFalse(ShooterSubsystem.stopShooterHorario());


        // xboxSubSystems.leftBumper().whileTrue(shooterCoralSub.runShooterHorario(1));

        // xboxSubSystems.leftBumper().whileTrue(Commands.sequence(shooterSub.runShooterHorario(1), 
        //                                                         Commands.waitSeconds(0.5),
        //                                                         conveyorBeltSub.runConveyorBeltHorario(.3),
        //                                                         Commands.waitSeconds(0.5),  
        //                                                         impulser.runImpulser(1)))
        //                                                         .whileFalse(Commands.sequence(
        //                                                         shooterSub.stopShooterHorario(),
        //                                                         conveyorBeltSub.stopConveyorBeltHorario(),
        //                                                         impulser.stopImpulser()));

        // //*--------------------------PARTE DO INTAKE--------------------------*/
        // xboxSubSystems.a().onTrue(new EncoderMove(intakeAngle, 9));
        // xboxSubSystems.b().onTrue(new EncoderMove(intakeAngle, 0));
        // xboxSubSystems.x().whileTrue(collector.runCollectorHorario(1)).whileFalse(collector.stopCollectorHorario());
        // xboxSubSystems.y().whileTrue(collector.runCollectorHorario(1)).whileFalse(collector.stopCollectorHorario());
    }

    // Função que retorna o autônomo
    public Command getAutonomousCommand() {
        // Aqui retornamos o comando que está no selecionador
        return autoChooser.getSelected();
    }

    // Define os motores como coast ou brake
    public void setMotorBrake(boolean brake) {
        swerve.setMotorBrake(brake);
    }

    public void setHeadingCorrection(boolean heading) {
        swerve.setHeadingCorrection(heading);
    }
}
