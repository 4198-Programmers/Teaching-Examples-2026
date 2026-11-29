package frc.robot.subsystems.example;

public class ExampleConstants {

    public static final int MOTOR_ID = 0; // TODO: Set motor id

    /* Keep every number that goes into the config here, not buried in the 
     * subsystem. That way you can see and change them all in one place. 
     */

    /* The most current (in amps) the motor is allowed to pull. This protects the motor,
     * the SparkMax, and the robot's breakers. 40 amps is a common choice for a NEO. 
     * Use around 20 for a NEO 550.
     */
    public static final int CURRENT_LIMIT_AMPS = 40;

    /* The battery voltage drops as it drains or when other motors draw power. 
     * Voltage compensation makes the motor act as if the battery always gave this 
     * many volts, so 'set(0.5)' feels the same at the start and end of a match. 
     */
    public static final double NOMINAL_VOLTAGE = 12.0;

    /* How many seconds the motor takes to go from 0 to full speed. This 
     * stops sudden jerks that can tip the robot or strip gears. 0 means no ramp. 
     */
    public static final double RAMP_RATE_SECONDS = 0.1;

    /* Soft limits are measured in motor rotations from where the encoder was last 
     * zeroed (the position when the robot turned on). 
     */
    public static final double FORWARD_SOFT_LIMIT_ROTATIONS = 10.0;
    public static final double REVERSE_SOFT_LIMIT_ROTATIONS = -10.0;

    /* How fast the example command spins the motor, from -1.0 to 1.0 */
    public static final double ROTATE_SPEED = 0.5;
}