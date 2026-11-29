package frc.robot.subsystems.pneumatics;

import edu.wpi.first.wpilibj.Compressor;
import edu.wpi.first.wpilibj.DoubleSolenoid;
import edu.wpi.first.wpilibj.DoubleSolenoid.Value;
import edu.wpi.first.wpilibj.Solenoid;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/* Make sure your subsystem extends the SubsystemBase class so it gets registered as 
 * a subsystem 
 */
public class PneumaticSubsystem extends SubsystemBase {

    /*
     * The compressor is what actually makes the compressed air that fills the 
     * tanks. It plugs into the pneumatics module, and we make an object for it so we 
     * can control it and read from it.
     * 
     * We tell it which module we have (the same two constants as the solenoids). 
     * By default, the module turns the compressor on by itself when the pressure 
     * drops below about 95 psi and off again at about 120 psi, using the pressure 
     * switch. That is what we want, so we don't have to write any code to keep 
     * the tanks full.
     */
    private final Compressor compressor = new Compressor(
        PneumaticConstants.MODULE_ID, 
        PneumaticConstants.MODULE_TYPE
    );

    /* 
     * A single solenoid is a physical valve that controls the flow of air: it 
     * either lets the air through or it doesn't. It only has two states:
     *  - on (true): air flows and the piston extends
     *  - off (false): air stops and a spring pushes the piston back in
     * Because a spring does the return, the solenoid has to stay on to stay extended.
     */
    private final Solenoid singleSolenoid = new Solenoid(
        PneumaticConstants.MODULE_ID, 
        PneumaticConstants.MODULE_TYPE, 
        PneumaticConstants.SINGLE_SOLENOID_CHANNEL
    );

    /* 
     * A double solenoid is like two single solenoids in one valve. One side pushes 
     * air in to extend the piston and the other side pushes air in to retract it. 
     * That means it has three states:
     *  - kForward: piston extends
     *  - kReverse: piston retracts
     *  - kOff: neither side is on, so the piston stays where it is
     * Unlike the single solenoid, a double solenoid stays in its last position 
     * even after we stop telling it what to do, which saves air.
     */
    private final DoubleSolenoid doubleSolenoid = new DoubleSolenoid(
        PneumaticConstants.MODULE_ID, 
        PneumaticConstants.MODULE_TYPE, 
        PneumaticConstants.DOUBLE_SOLENOID_FORWARD_CHANNEL, 
        PneumaticConstants.DOUBLE_SOLENOID_REVERSE_CHANNEL
    );

    public PneumaticSubsystem() {
        /* Start the double solenoid in a known state. Otherwise it is kOff at 
         * startup and we don't know where the piston is. 
         */
        doubleSolenoid.set(Value.kReverse);
    }

    /* ---------------------------- Single solenoid ---------------------------- */

    /*
     * Extends the piston only while the command is running. We use runEnd() just 
     * like in the motor example: the first part runs while the button is held and 
     * the second part runs when it is released. Releasing the button turns the 
     * solenoid off so the spring retracts the piston. 
     */
    public Command extendSingleWhileHeld() {
        return runEnd(
            () -> singleSolenoid.set(true),
            () -> singleSolenoid.set(false)
        );
    }

    /*
     * Flips the single solenoid each time the command is run. Use runOnce() when 
     * the command should do its job one time and then finish, instead of 
     * continuing while the button is held.
     */
    public Command toggleSingle() {
        return runOnce(singleSolenoid::toggle);
    }

    /* ---------------------------- Double solenoid ---------------------------- */

    /* Extends the piston. It stays extended after the button is released. */
    public Command extendDouble() {
        return runOnce(() -> doubleSolenoid.set(Value.kForward));
    }

    /* Retracts the piston. It stays retracted after the button is released. */
    public Command retractDouble() {
        return runOnce(() -> doubleSolenoid.set(Value.kReverse));
    }

    /* Switches between extended and retracted, so one button can do both. */
    public Command toggleDouble() {
        return runOnce(doubleSolenoid::toggle);
    }

    /* ------------------------------ Compressor ------------------------------- */

    /* Turn the compressor off, for example to save battery or if it is too loud 
     * in the shop. runOnce() is used because we only need to flip it one time. 
     * The ignoringDisable(true) part lets this command still run when the robot 
     * is disabled, which is when you will usually be working with the robot.
     */
    public Command disableCompressor() {
        return runOnce(compressor::disable).ignoringDisable(true);
    }

    /* Go back to the default behavior of keeping the tank between the minimum and 
     * maximum pressure with the pressure switch. 
     */
    public Command enableCompressor() {
        return runOnce(compressor::enableDigital).ignoringDisable(true);
    }

    /* 
     * periodic() is a method in SubsystemBase that the command scheduler calls 
     * every 20ms. Here we use it to print the compressor info to the dashboard so 
     * we can see if it is working. Open SmartDashboard or Shuffleboard to see these.
     */
    @Override
    public void periodic() {
        SmartDashboard.putBoolean(
            "Compressor Running", compressor.isEnabled()
        );
        SmartDashboard.putNumber(
            "Compressor Current (A)", compressor.getCurrent()
        );
    }
}