// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.RobotBase;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.elevator.Elevator;
import frc.robot.subsystems.elevator.ElevatorIOReal;
import frc.robot.subsystems.elevator.ElevatorIOSim;

public class RobotContainer {
  private final Elevator elevator;
  private final CommandXboxController driverController = new CommandXboxController(0);
  
  public RobotContainer() {
    elevator = new Elevator(new ElevatorIOReal());
    configureBindings();
  }

  private void configureBindings() {
    driverController.a().onTrue(elevator.setPositionCommand(0.0));
    driverController.b().onTrue(elevator.setPositionCommand(0.5));
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }

  private final CommandXboxController m_driverController =
      new CommandXboxController(0);
}