// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator;

public final class ElevatorConstants {
  private ElevatorConstants() {}

  public static final double MIN_HEIGHT_METERS = 0.0;
  public static final double MAX_HEIGHT_METERS = 1.5;
  public static final double POSITION_TOLERANCE_METERS = 0.0254 / 16.0;
  public static final double DRUM_RADIUS_METERS = 0.025;
  public static final double GEARING = 11.25;
  public static final double CARRIAGE_MASS_KG = 8.0;
  public static final double K_P = 8.0;
  public static final double K_I = 0.0;
  public static final double K_D = 0.0;
  public static final double K_G = 0.5;
}