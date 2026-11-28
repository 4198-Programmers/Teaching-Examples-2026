// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.example.ExampleSubsystem;

public class RobotContainer {

	/* Here, above the RobotContainer constructor, we will define subsystems, controllers, etc. */
	private final ExampleSubsystem example = new ExampleSubsystem();

	/* Here define a 'CommandXboxController' object so we can use it to run motors and such. */
	private final CommandXboxController controller = new CommandXboxController(0);

	public RobotContainer() {
		configureBindings();
	}

	/* We use this method to set our controller bindings */
	private void configureBindings() {
		/* Here is the binding for rotating our motor. controller.y() retrieves the 
		 * trigger button 'y' on the xbox controller. It's basically a method that 
		 * returns a boolean of if the button is being pressed. The .whileTrue()
		 * part tells the robot what to do while the trigger is true. In this case, 
		 * we put 'example.rotate(0.5)' to tell the robot what to do. It will take 
		 * the method we previously made in ExampleSubystems and use it at a speed 
		 * of 0.5, so, 50% throttle forwards.
		 */
		controller.y().whileTrue(example.rotate(0.5));
	}

	/**
	 * Use this to pass the autonomous command to the main {@link Robot} class.
	 *
	 * @return the command to run in autonomous
	 */
	public Command getAutonomousCommand() {
		return null;
	}
}
