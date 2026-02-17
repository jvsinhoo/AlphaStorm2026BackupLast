// package frc.robot.subsystems;

// import java.io.ObjectInputFilter.Config;

// import com.revrobotics.RelativeEncoder;
// import com.revrobotics.servohub.ServoHub.ResetMode;
// import com.revrobotics.spark.SparkFlex;
// import com.revrobotics.spark.SparkBase.PersistMode;
// import com.revrobotics.spark.SparkLowLevel.MotorType;
// import com.revrobotics.spark.config.SparkFlexConfig;
// import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

// import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;

// public class Elevator extends SubsystemBase {
//     SparkFlex elevatorRight, elevatorLeft;
//     RelativeEncoder encoderElevador, encoderElevatorLeft;
//     SparkFlexConfig elevatorRightConfig, elevatorLeftConfig, configElevator;

//     public Elevator() {
//         elevatorRight = new SparkFlex(11, MotorType.kBrushless);
//         elevatorLeft = new SparkFlex(12, MotorType.kBrushless);
//         configElevator = new SparkFlexConfig();

//         // configElevator.follow(12, true);

//         elevatorRightConfig = new SparkFlexConfig();
//         elevatorRightConfig.idleMode(IdleMode.kBrake);
//         elevatorRightConfig.inverted(false);

//         elevatorLeftConfig = new SparkFlexConfig();
//         elevatorLeftConfig.idleMode(IdleMode.kBrake);
//         elevatorLeftConfig.inverted(true);

//         encoderElevador = elevatorRight.getEncoder();
//         encoderElevatorLeft = elevatorLeft.getEncoder();
//     }

//     public double getEncoder() {
//         return encoderElevador.getPosition();
//     }

//     public double getEncoderLeft() {
//         return encoderElevatorLeft.getPosition();
//     }

//     public void setSpeed(double speed) {
//         elevatorRight.set(speed);
//         elevatorLeft.set(-speed);
//     }

//     public void setZero() {
//         encoderElevador.setPosition(0);
//         encoderElevatorLeft.setPosition(0);
//     }

//     @Override
//     public void periodic() {
//         SmartDashboard.putNumber("Encoder Right", getEncoder());
//         SmartDashboard.putNumber("Encoder Left", getEncoderLeft());
//     }
// }
