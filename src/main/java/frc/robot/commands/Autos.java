// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import frc.robot.subsystems.DriveBaseSubsystem;
import frc.robot.subsystems.ShooterSubsystem;

public final class Autos {
  /** Example static factory for an autonomous command. */
  public static Command moveForwardAndShoot(DriveBaseSubsystem drive, ShooterSubsystem shooter) {
    return Commands.sequence(
      new DriveCommand(drive, -0.5, 0),  // start moving away from hub (assumes starting at hub)
      new DriveCommand(drive, 0, 0), // stop the robot
      new ShootCommand(shooter), // begin shooting
      Commands.waitSeconds(10), // keep shooting for 5 seconds
      new StopShootingCommand(shooter) // stop the shooter
      );
  }

  private Autos() {
    throw new UnsupportedOperationException("This is a utility class!");
  }
}
