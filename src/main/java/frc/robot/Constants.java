// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class HardwareConstants {
    public static final int kDriverControllerPort = 0;
    public static final int kOperatorControllerPort = 1;
  }

  public static class DriveBaseConstants {
    public static final int kFrontLeftID  = 1;
    public static final int kFrontRightID = 2;
    public static final int kBackLeftID   = 3;
    public static final int kBackRightID  = 4;

    public static final int kMaxStallCurrent = 40;
  }

  public static class ShooterConstants {
    public static final int kShooterID = 5;
    public static final double kShooterP = 0.01;
    public static final double kShooterI = 0;
    public static final double kShooterD = 0.001;

    public static final double kTargetShootRPM = 4500d;
    public static final double kStopRPM = 0;
  }

  public static class IntakeConstants {
    public static final int kIntakeMotorID = 6;
    public static final int kIntakeSensorID = 7;
  }
}
