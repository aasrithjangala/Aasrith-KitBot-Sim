package frc.robot.subsystems.elevator;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.wpilibj.simulation.ElevatorSim;

public class ElevatorIOSim implements ElevatorIO {
  private final PIDController pid = new PIDController(ElevatorConstants.K_P, ElevatorConstants.K_I, ElevatorConstants.K_D);
  private final ElevatorSim sim = new ElevatorSim(DCMotor.getNEO(2), ElevatorConstants.GEARING, ElevatorConstants.CARRIAGE_MASS_KG, ElevatorConstants.DRUM_RADIUS_METERS, ElevatorConstants.MIN_HEIGHT_METERS, ElevatorConstants.MAX_HEIGHT_METERS, true, ElevatorConstants.MIN_HEIGHT_METERS);
  private double setpointMeters = ElevatorConstants.MIN_HEIGHT_METERS;
  private double voltage;
  private boolean voltageMode;

  @Override
  public void updateInputs(ElevatorIOInputs inputs) {
    if (!voltageMode) {
      double positionMeters = sim.getPositionMeters();
      double gravityFeedforward = positionMeters > ElevatorConstants.MIN_HEIGHT_METERS || setpointMeters > ElevatorConstants.MIN_HEIGHT_METERS? ElevatorConstants.K_G: 0.0;
      voltage = Math.max(-12.0, Math.min(12.0, pid.calculate(positionMeters, setpointMeters) + gravityFeedforward));
    }

    sim.setInputVoltage(voltage);
    sim.update(0.02);
    inputs.positionMeters = sim.getPositionMeters();
    inputs.velocityMetersPerSecond = sim.getVelocityMetersPerSecond();
    inputs.voltage = voltage;
    inputs.setpointMeters = setpointMeters;
  }

  @Override
  public void setPosition(double setpointMeters) {
    double boundedSetpointMeters = Math.max(ElevatorConstants.MIN_HEIGHT_METERS, Math.min(ElevatorConstants.MAX_HEIGHT_METERS, setpointMeters));
    if (!voltageMode && Math.abs(this.setpointMeters - boundedSetpointMeters) < 1e-9) {
      return;
    }

    voltageMode = false;
    this.setpointMeters = boundedSetpointMeters;
    pid.reset();
  }

  @Override
  public void setVoltage(double voltage) {
    voltageMode = true;
    this.voltage = Math.max(-12.0, Math.min(12.0, voltage));
    pid.reset();
  }

  @Override
  public void stop() {
    voltageMode = false;
    setpointMeters = sim.getPositionMeters();
    pid.reset();
  }
}