// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.pneumatics.PneumaticSubsystem;

public class RobotContainer {

	private final PneumaticSubsystem pneumatics = new PneumaticSubsystem();

	private final CommandXboxController controller = new CommandXboxController(0);

	public RobotContainer() {
		configureBindings();
	}

	private void configureBindings() {
		/* Single solenoid: the piston is out only while 'a' is held. whileTrue() 
		 * runs the command while the button is down and cancels it on release. 
		 */
		controller.a().whileTrue(pneumatics.extendSingleWhileHeld());

		/* Double solenoid: 'x' extends and 'b' retracts. onTrue() runs the command 
		 * one time when the button is first pressed, which is all we need because 
		 * a double solenoid stays in position. 
		 */
		controller.x().onTrue(pneumatics.extendDouble());
		controller.b().onTrue(pneumatics.retractDouble());

		/* Double solenoid: one button that switches between extended and retracted */
		controller.y().onTrue(pneumatics.toggleDouble());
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
