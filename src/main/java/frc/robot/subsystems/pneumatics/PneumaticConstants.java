package frc.robot.subsystems.pneumatics;

import edu.wpi.first.wpilibj.PneumaticsModuleType;

public class PneumaticConstants {

    /* The pneumatics module is the box on the robot that the solenoids and compressor 
     * plug into. There are two kinds, and every object we make below has to be told 
     * which one we have so it talks to the right device:
     *  - CTREPCM: the CTRE Pneumatic Control Module (default CAN ID is 0)
     *  - REVPH: the REV Pneumatic Hub (default CAN ID is 1)
     * If you switch modules, change these two lines and nothing else.
     */
    public static final PneumaticsModuleType MODULE_TYPE = PneumaticsModuleType.CTREPCM;
    public static final int MODULE_ID = 0; // TODO: Set module CAN id

    /* The channel is the numbered port on the module that the solenoid is wired to. */

    /* A single solenoid only needs one channel */
    public static final int SINGLE_SOLENOID_CHANNEL = 0; // TODO: Set solenoid channel

    /* A double solenoid has two coils, so it needs two channels: one that pushes 
     * the piston out (forward) and one that pulls it back in (reverse). If the 
     * piston moves the wrong way, swap these two numbers.
     */
    public static final int DOUBLE_SOLENOID_FORWARD_CHANNEL = 1; // TODO: Set forward channel
    public static final int DOUBLE_SOLENOID_REVERSE_CHANNEL = 2; // TODO: Set reverse channel
    
}
