// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.drive.DriveSubsystem;

public class RobotContainer {

	private final DriveSubsystem drive = new DriveSubsystem();

	private final CommandXboxController controller = new CommandXboxController(0);

	public RobotContainer() {
		configureBindings();
	}

	private void configureBindings() {
		drive.setDefaultCommand(
			drive.driveWith(
				() -> -controller.getLeftY(), 
				() -> -controller.getRightX()
			)
		);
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
