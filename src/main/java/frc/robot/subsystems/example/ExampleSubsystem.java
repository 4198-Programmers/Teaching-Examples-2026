/* Always put a subsystem in the 'subsystems' folder */
package frc.robot.subsystems.example;

/* Make sure you add the REVLib dependency before making a motor move. */
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

/* Make sure your subsystem extends the SubsystemBase class so it gets registered as 
 * a subsystem 
 */
public class ExampleSubsystem extends SubsystemBase {

    /*
     * Here we make a new motor controller. For NEO, NEO 2.0, and NEO 550 motors, we
     * use a SparkMax object to control the motors. For a NEO Vortex we would use a
     * SparkFlex object (They both do the same thing but with different names).
     * 
     * 1. Set the scope to private. We make it private and not public because it
     *  will not be accessed by other classes.
     * 2. Make it final because we will not be reassigning this variable.
     * 3. Put the variable type; in this case the type will be 'SparkMax'
     * 4. Add a name; it can be anything.
     * 5. Set it equal to a new SparkMax object.
     * 6. Add parameters
     *  - Make a constant in ExampleConstants to store the motor id because it will
     *      not change.
     *  - Set the motor type to kBrushless. We only have one brushed motor in the
     *      shop and I refuse to use it.
     */
    private final SparkMax motorController = new SparkMax(ExampleConstants.MOTOR_ID, MotorType.kBrushless);

    /* Just put the constructor here so we can make an object of the ExampleSubsystem if needed */
    public ExampleSubsystem() {}

    /*
     * Here we will make a method to rotate the motor at a given speed
     * 
     * 1. Set the scope to public. It will be used when setting bindings in the
     *  RobotContainer.
     * 2. Set the return type of the method to Command. We want the rotate method to
     *  be a command to give to the robot.
     * 3. Set the name. In this case, I put 'rotate'
     * 4. Add the parameters. I defined the variable 'speed' as a double to put the
     *  motor to. When putting a motor to a percent speed, it must be on the interval
     *  [-1.0, 1.0] where -1.0 is full throttle backwards and 1.0 is full throttle
     *  forwards.
     */
    public Command rotate(double speed) {
        /* Put the keyword 'return' here because we must return a Command. Use the
         * 'runEnd()' method built into the SubsystemBase for simplicity. 
         */
        return runEnd(
            /* If you ctrl + left click on the runEnd method or hover over it, you 
             * can see the required parameters 
             */

            /* Here is the first parameter: the run. This is what you want the 
             * command to do when running. We use '() -> {...}' (a lambda expression) 
             * to make the parameter a runnable.
             */
            () -> motorController.set(speed),

            /* Here is the second parameter: the end. This is what you want the 
             * command to do when it ends/interrupts. We use '::'(the method 
             * reference operator) as another way of creating a runnable just like a
             * lambda expression. You can only use the method reference operator on 
             * a method that has no parameters. For example: 
             * motorController.stopMotor() has no parameters so we can remove the 
             * parenthesis and replace the '.' with '::' to make it a runnable.
             */
            motorController::stopMotor
        );
    }
}
