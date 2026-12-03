package frc.robot.subsystems.elevator;

import org.littletonrobotics.junction.Logger;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Elevator extends SubsystemBase {
  private final ElevatorIO io;
  private final ElevatorIOInputsAutoLogged inputs = new ElevatorIOInputsAutoLogged();

  public Elevator(ElevatorIO io) {
    this.io = io;
  }

  public void setTargetPositionMeters(double positionMeters) {
    io.setPosition(Math.max(ElevatorConstants.MIN_HEIGHT_METERS, Math.min(ElevatorConstants.MAX_HEIGHT_METERS, positionMeters)));
  }

  public double getPositionMeters() {
    return inputs.positionMeters;
  }

  public boolean atSetpoint() {
    return MathUtil.isNear(
        inputs.setpointMeters, inputs.positionMeters, ElevatorConstants.POSITION_TOLERANCE_METERS);
  }

  public Command setPositionCommand(double positionMeters) {
    return Commands.runOnce(() -> setTargetPositionMeters(positionMeters), this);
  }

  public Command setVoltageCommand(double voltage) {
    return Commands.runEnd(() -> io.setVoltage(voltage), io::stop, this);
  }

  public Command stopCommand() {
    return Commands.runOnce(this::stop, this);
  }

  public void stop() {
    io.stop();
  }

  @Override
  public void periodic() {
    io.updateInputs(inputs);
    Logger.processInputs("Elevator", inputs);
    SmartDashboard.putNumber("/Elevator/PositionMeters", inputs.positionMeters);
    SmartDashboard.putNumber("/Elevator/SetpointMeters", inputs.setpointMeters);
    SmartDashboard.putNumber("/Elevator/VelocityMetersPerSecond", inputs.velocityMetersPerSecond);
    SmartDashboard.putNumber("/Elevator/Voltage", inputs.voltage);
  }
}