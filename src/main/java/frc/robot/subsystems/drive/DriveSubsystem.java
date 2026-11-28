package frc.robot.subsystems.drive;

import com.revrobotics.spark.SparkLowLevel.MotorType;

import java.util.function.DoubleSupplier;

import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DriveSubsystem extends SubsystemBase {

    private final SparkMax backLeftMotorController = new SparkMax(DriveConstants.BACK_LEFT_MOTOR_ID, MotorType.kBrushless);

    private final SparkMax frontLeftMotorController = new SparkMax(DriveConstants.FRONT_LEFT_MOTOR_ID, MotorType.kBrushless);

    private final SparkMax backRightMotorController = new SparkMax(DriveConstants.BACK_RIGHT_MOTOR_ID, MotorType.kBrushless);

    private final SparkMax frontRightMotorController = new SparkMax(DriveConstants.FRONT_RIGHT_MOTOR_ID, MotorType.kBrushless);

    private final DifferentialDrive drive = new DifferentialDrive(
        (leftSpeed) -> {
            backLeftMotorController.set(leftSpeed);
            frontLeftMotorController.set(leftSpeed);
        },
        (rightSpeed) -> {
            backRightMotorController.set(-rightSpeed);
            frontRightMotorController.set(-rightSpeed);

        }
    );

    public DriveSubsystem() {}

    /**
     * Arcade drive method for differential drive platform. The calculated values will be squared to
     * decrease sensitivity at low speeds.
     *
     * @param xSpeed The robot's speed along the X axis [-1.0..1.0]. Forward is positive.
     * @param zRotation The robot's rotation rate around the Z axis [-1.0..1.0]. Counterclockwise is
     *     positive.
     */
    public Command driveWith(DoubleSupplier xSpeed, DoubleSupplier zRotation) {
        return run(
            () -> drive.arcadeDrive(xSpeed.getAsDouble(), zRotation.getAsDouble())
        );
    }
}
