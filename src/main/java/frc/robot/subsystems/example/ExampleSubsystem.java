package frc.robot.subsystems.example;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ExampleSubsystem extends SubsystemBase {

    private final SparkMax motorController = new SparkMax(ExampleConstants.MOTOR_ID, MotorType.kBrushless);

    private final SparkMaxConfig config = new SparkMaxConfig();
    
    public ExampleSubsystem() {
        /* Setting a reverse soft limit to 5.0 rotations. Make sure to enable it. */
        config.softLimit
            .reverseSoftLimit(-5.0)
            .reverseSoftLimitEnabled(true);

        /* This right here sets the feedforwards values. Know what they do and the types. */
        /* Also make sure you adjust feedforward values BEFORE pid values. pid values are only for fine tuning. */
        config.closedLoop.feedForward
            .sv(0, 0);

        /* This is where you set the pid values. Know what they are and what they do. */
        config.closedLoop.pid(0.001, 0, 0.0001);

        /* ALWAYS APPLY THE CONFIG AFTER YOU ADD TO IT */
        motorController.configure(
            config, 
            ResetMode.kResetSafeParameters, 
            PersistMode.kPersistParameters
        );
    }

    public Command rotate() {
        return runEnd(
            () -> motorController.set(0.5),
            motorController::stopMotor
        );
    }

}
