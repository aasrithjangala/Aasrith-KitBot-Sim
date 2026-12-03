// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.AutoLog;

public interface ElevatorIO {

  @AutoLog
  public class ElevatorIOInputs {
    public double positionMeters;
    public double velocityMetersPerSecond;
    public double voltage;
    public double setpointMeters;
  }

  default void updateInputs(ElevatorIOInputs inputs) {}

  default void setPosition(double setpointMeters) {}

  default void setVoltage(double voltage) {}

  default void stop() {}
}