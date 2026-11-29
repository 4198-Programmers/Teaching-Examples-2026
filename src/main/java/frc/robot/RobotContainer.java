// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.example.ExampleConstants;
import frc.robot.subsystems.example.ExampleSubsystem;

public class RobotContainer {

	private final ExampleSubsystem example = new ExampleSubsystem();

	private final CommandXboxController controller = new CommandXboxController(0);

	public RobotContainer() {
		configureBindings();
	}

	private void configureBindings() {
		/* Position control: 'a' goes out and 'b' comes back home. onTrue() starts 
		 * the command once per press. The motor holds the position afterwards. 
		 */
		controller.a().onTrue(example.goToPosition(ExampleConstants.EXTENDED_POSITION_ROTATIONS));
		controller.b().onTrue(example.goToPosition(ExampleConstants.HOME_POSITION_ROTATIONS));

		/* Velocity control: hold 'x' to spin at the target speed */
		controller.x().whileTrue(example.spinAtVelocity(ExampleConstants.TARGET_VELOCITY_RPM));

		/* Press 'start' to set the current position as 0 */
		controller.start().onTrue(example.zeroPosition());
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