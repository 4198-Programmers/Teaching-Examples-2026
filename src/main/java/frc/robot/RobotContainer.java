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
		/* 'a' spins the motor forward and 'b' spins it in reverse, but only while held */
		controller.a().whileTrue(example.rotate(ExampleConstants.ROTATE_SPEED));
		controller.b().whileTrue(example.rotate(-ExampleConstants.ROTATE_SPEED));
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