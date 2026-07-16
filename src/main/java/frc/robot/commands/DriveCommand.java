// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveBaseSubsystem;

/** An example command that uses an example subsystem. */
public class DriveCommand extends Command {
  @SuppressWarnings("PMD.UnusedPrivateField")
  private final DriveBaseSubsystem m_DriveBaseSubsystem;

  private final double speed;
  private final double rot;

  public DriveCommand(DriveBaseSubsystem subsystem, double speed, double rot) {
    m_DriveBaseSubsystem = subsystem;
    // Use addRequirements() here to declare subsystem dependencies.
    addRequirements(subsystem);

    this.rot = rot;
    this.speed = speed;
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    m_DriveBaseSubsystem.arcade(this.speed, this.rot);
  }

  @Override
  public boolean isFinished() {
    return true;
  }
}
