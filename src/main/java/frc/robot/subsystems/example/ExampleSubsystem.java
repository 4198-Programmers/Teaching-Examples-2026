package frc.robot.subsystems.example;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ExampleSubsystem extends SubsystemBase {

    private final SparkMax motorController = new SparkMax(ExampleConstants.MOTOR_ID, MotorType.kBrushless);

    /* 
     * A config object is just a list of settings. Making it does nothing to the 
     * motor controller by itself. We fill it in, then send it to the SparkMax all 
     * at once at the end of the constructor. 
     */
    private final SparkMaxConfig config = new SparkMaxConfig();

    public ExampleSubsystem() {
        /* 
         * Idle mode is what the motor does when we give it 0% output.
         *  - kBrake: the motor resists turning, so it stops quickly and holds 
         *      mechanisms like arms. Use this for most mechanisms.
         *  - kCoast: the motor spins freely. Good for flywheels and for drivetrains 
         *      you want to push around by hand.
         */
        config.idleMode(IdleMode.kBrake);

        /* 
         * If the motor spins the wrong way, flip it here instead of putting minus 
         * signs everywhere in the code. Do this once and forget about it. 
         */
        config.inverted(false);

        /* The current limit protects the motor from burning out when it stalls. */
        config.smartCurrentLimit(ExampleConstants.CURRENT_LIMIT_AMPS);

        /* Makes the same speed command give the same behavior as the battery drains. */
        config.voltageCompensation(ExampleConstants.NOMINAL_VOLTAGE);

        /* Open loop means we are just giving a percent output with set(). This 
         * ramp rate smooths out how fast that percent is allowed to change. 
         */
        config.openLoopRampRate(ExampleConstants.RAMP_RATE_SECONDS);

        /* 
         * Soft limits stop the motor from moving past a position, in rotations. Make 
         * sure to enable them or the limits do nothing. The motor can still 
         * move backwards out of the limit.
         * 
         * A soft limit only works if the encoder position is correct. The position 
         * starts at 0 when the robot turns on, so it will be wrong if the 
         * mechanism does not start where you expect.
         */
        config.softLimit
            .forwardSoftLimit(ExampleConstants.FORWARD_SOFT_LIMIT_ROTATIONS)
            .forwardSoftLimitEnabled(true)
            .reverseSoftLimit(ExampleConstants.REVERSE_SOFT_LIMIT_ROTATIONS)
            .reverseSoftLimitEnabled(true);

        /* 
         * ALWAYS APPLY THE CONFIG AFTER YOU ADD TO IT. Nothing above happens until 
         * this call.
         * 
         * ResetMode decides what happens to the SparkMax's old settings first:
         *  - kResetSafeParameters: set everything back to factory defaults, then 
         *      apply our config. This means no old settings from a previous 
         *      program (or a REV Hardware Client change) can sneak in. Use this one.
         *  - kNoResetSafeParameters: keep the old settings and only change what 
         *      we set above.
         * 
         * PersistMode decides if the settings are saved to the SparkMax's memory:
         *  - kPersistParameters: saved, so they survive a power cycle. Only do this 
         *      once at startup, never in a loop, because the memory wears out.
         *  - kNoPersistParameters: kept until the next power cycle only.
         */
        motorController.configure(
            config, 
            ResetMode.kResetSafeParameters, 
            PersistMode.kPersistParameters
        );
    }

    /* 
     * Spins the motor at a percent output while the command is running, and stops 
     * it when the command ends. Give it a negative speed to go in reverse. Try 
     * holding the button long enough to hit a soft limit and watch the motor stop.
     */
    public Command rotate(double speed) {
        return runEnd(
            () -> motorController.set(speed),
            motorController::stopMotor
        );
    }

    /* 
     * Publishes the position to the dashboard so we can watch the motor approach 
     * a soft limit. We read it from the motor's built-in encoder, which counts 
     * rotations by default. Encoders get their own example.
     */
    @Override
    public void periodic() {
        SmartDashboard.putNumber("Motor Position (rotations)", motorController.getEncoder().getPosition());
    }

}