package frc.robot.subsystems.example;

public class ExampleConstants {

    public static final int MOTOR_ID = 0; // TODO: Set motor id

    /* ---- Basic config (explained in the motor-config example) ---- */
    public static final int CURRENT_LIMIT_AMPS = 40;
    public static final double NOMINAL_VOLTAGE = 12.0;
    public static final double FORWARD_SOFT_LIMIT_ROTATIONS = 10.0;
    public static final double REVERSE_SOFT_LIMIT_ROTATIONS = -10.0;

    /* ---- Position control (slot 0) ---- */

    /* Position targets, in motor rotations. Both are inside the soft limits above. */
    public static final double EXTENDED_POSITION_ROTATIONS = 5.0;
    public static final double HOME_POSITION_ROTATIONS = 0.0;

    /* How close (in rotations) counts as 'there'. A motor almost never lands on 
     * the exact number, so we always check within a tolerance. 
     */
    public static final double POSITION_TOLERANCE_ROTATIONS = 0.1;

    /* kP is how hard the motor pushes per unit of error. The error is in rotations
     * and the output is a fraction of full power, so 0.1 means 10% power for each
     * rotation we are away from the target. TODO: Tune this on the real mechanism.
     */
    public static final double POSITION_KP = 0.1;
    public static final double POSITION_KD = 0.0;

    /* ---- Velocity control (slot 1) ---- */

    /* Speed target, in RPM (rotations per minute) */
    public static final double TARGET_VELOCITY_RPM = 2000.0;

    /* How close (in RPM) counts as 'at speed' */
    public static final double VELOCITY_TOLERANCE_RPM = 50.0;

    /* kV is a feedforward: the volts needed to hold one RPM. Its units are 
     * volts per RPM by default. A NEO spins at about 5676 RPM at 12 volts, so 
     * kV is about 12 / 5676 = 0.0021. Other motors will be different.
     * kS is the volts needed just to overcome friction and start moving. 
     * TODO: Tune kS on the real mechanism.
     */
    public static final double VELOCITY_KS = 0.0;
    public static final double VELOCITY_KV = 0.0021;

    /* kP is much smaller than for position because the error here is in RPM, 
     * which gives much bigger numbers than rotations. The feedforward above does 
     * most of the work, so kP only has to correct small mistakes.
     */
    public static final double VELOCITY_KP = 0.0001;
}