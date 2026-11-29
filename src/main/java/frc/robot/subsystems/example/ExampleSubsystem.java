package frc.robot.subsystems.example;

import com.revrobotics.PersistMode;
import com.revrobotics.RelativeEncoder;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class ExampleSubsystem extends SubsystemBase {

    private final SparkMax motorController = new SparkMax(ExampleConstants.MOTOR_ID, MotorType.kBrushless);

    /* 
     * The encoder is the sensor inside the NEO that measures how far it has turned
     * and how fast. Closed loop control needs it: without a measurement there is no 
     * feedback to correct against.
     *  - getPosition() is in rotations
     *  - getVelocity() is in RPM
     */
    private final RelativeEncoder encoder = motorController.getEncoder();

    /* 
     * This is the object we use to give the SparkMax a target. The PID math runs 
     * on the SparkMax itself, 1000 times a second, which is much faster and more 
     * consistent than doing it in our robot code. Our code just says what the 
     * target is.
     */
    private final SparkClosedLoopController closedLoopController = motorController.getClosedLoopController();

    private final SparkMaxConfig config = new SparkMaxConfig();

    /* We remember the last position target so we can check if we have reached it */
    private double targetPosition = ExampleConstants.HOME_POSITION_ROTATIONS;

    public ExampleSubsystem() {
        /* Basic config, explained in the motor-config example */
        config.idleMode(IdleMode.kBrake);
        config.smartCurrentLimit(ExampleConstants.CURRENT_LIMIT_AMPS);
        config.voltageCompensation(ExampleConstants.NOMINAL_VOLTAGE);
        config.softLimit
            .forwardSoftLimit(ExampleConstants.FORWARD_SOFT_LIMIT_ROTATIONS)
            .forwardSoftLimitEnabled(true)
            .reverseSoftLimit(ExampleConstants.REVERSE_SOFT_LIMIT_ROTATIONS)
            .reverseSoftLimitEnabled(true);

        /*
         * A closed loop slot is one saved set of gains. A SparkMax has four (0 to 3).
         * Position control and velocity control need very different gains, so we
         * put each in its own slot and pick one when we give a target.
         *
         * Slot 0: position control. This is a plain PID controller:
         *  - P: pushes harder the further we are from the target
         *  - I: adds up error over time. Almost never needed, leave it at 0.
         *  - D: slows the motor down as it approaches the target to reduce overshoot
         */
        config.closedLoop.pid(
            ExampleConstants.POSITION_KP, 
            0, 
            ExampleConstants.POSITION_KD, 
            ClosedLoopSlot.kSlot0
        );

        /*
         * Slot 1: velocity control. 
         * 
         * Feedforward is a guess of the output needed, based on what we know about 
         * the motor. PID only reacts after there is an error, but feedforward 
         * gives it a head start. ALWAYS tune feedforward BEFORE PID. Then PID 
         * only has to fix small mistakes.
         *  - kS: volts to overcome friction
         *  - kV: volts per RPM to hold a speed
         */
        config.closedLoop.feedForward.sv(
            ExampleConstants.VELOCITY_KS, 
            ExampleConstants.VELOCITY_KV, 
            ClosedLoopSlot.kSlot1
        );
        config.closedLoop.pid(ExampleConstants.VELOCITY_KP, 0, 0, ClosedLoopSlot.kSlot1);

        /* ALWAYS APPLY THE CONFIG AFTER YOU ADD TO IT */
        motorController.configure(
            config, 
            ResetMode.kResetSafeParameters, 
            PersistMode.kPersistParameters
        );
    }

    /* ---------------------------- Position control ---------------------------- */

    /*
     * Moves to a position, in rotations, and finishes once it gets there. 
     * 
     * startRun() takes two parts: one that runs one time when the command starts 
     * and one that runs over and over. We only need to send the target one 
     * time because the SparkMax keeps working towards it by itself, so the second 
     * part does nothing.
     * 
     * .until() ends the command when we are within tolerance. This lets us chain 
     * it with other commands, like 'go to the position, THEN run the rollers'. 
     * The motor keeps holding the position after the command ends.
     */
    public Command goToPosition(double rotations) {
        return startRun(
            () -> {
                targetPosition = rotations;
                closedLoopController.setSetpoint(rotations, ControlType.kPosition, ClosedLoopSlot.kSlot0);
            },
            () -> {}
        ).until(this::atTargetPosition);
    }

    public boolean atTargetPosition() {
        return Math.abs(encoder.getPosition() - targetPosition) < ExampleConstants.POSITION_TOLERANCE_ROTATIONS;
    }

    /*
     * The encoder starts at 0 when the robot turns on, wherever the mechanism 
     * happens to be. If you know it is at its home spot, this tells the encoder 
     * that this place is 0. ignoringDisable(true) lets it run while the robot is 
     * disabled, when you will usually do this.
     */
    public Command zeroPosition() {
        return runOnce(() -> encoder.setPosition(0)).ignoringDisable(true);
    }

    /* ---------------------------- Velocity control ---------------------------- */

    /*
     * Spins at a speed, in RPM, until the command ends. 
     * 
     * Compare this to rotate() in the motor-config example. set(0.5) is a percent of 
     * power, so the real speed changes with load. A velocity setpoint changes 
     * the power as needed to hold the speed, even if the load changes.
     */
    public Command spinAtVelocity(double rpm) {
        return runEnd(
            () -> closedLoopController.setSetpoint(rpm, ControlType.kVelocity, ClosedLoopSlot.kSlot1),
            motorController::stopMotor
        );
    }

    /* True when the speed is close enough to the target to be useful, for example 
     * to wait for a shooter to get up to speed before feeding it a game piece. 
     */
    public boolean atTargetVelocity() {
        return Math.abs(encoder.getVelocity() - ExampleConstants.TARGET_VELOCITY_RPM) < ExampleConstants.VELOCITY_TOLERANCE_RPM;
    }

    /* Publish values so we can watch the loop work and tune the gains. */
    @Override
    public void periodic() {
        SmartDashboard.putNumber("Position (rotations)", encoder.getPosition());
        SmartDashboard.putNumber("Position Target (rotations)", targetPosition);
        SmartDashboard.putNumber("Velocity (RPM)", encoder.getVelocity());
    }

}