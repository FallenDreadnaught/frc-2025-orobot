package frc.robot;

import static edu.wpi.first.units.Units.MetersPerSecond;
import edu.wpi.first.units.measure.LinearVelocity;

/** Constants used throughout the robot code. */
public final class Constants {
  private Constants() {
  }

  /** Constants for basic robot characteristics. */
  public static final class RobotConstants {
    private RobotConstants() {
    }

    /** Maximum speed of the robot in meters per second. */
    public static final LinearVelocity MAX_SPEED = MetersPerSecond.of(4.0);
  }

  /*************
   * TODO: figure out real constant values for robot
   ********************/

  /* Constants for operator interface (OI). */
  public static final class OIConstants {
    private OIConstants() {
    }

    /** Driver controller port. */
    public static final int DRIVER_CONTROLLER_PORT = 0;

    /** Deadband for driver controller input. */
    public static final double DRIVER_DEADBAND = 0.002;
  }

  /** Constants for field positions and points of interest */
  public static final class FieldConstants {
    private FieldConstants() {
    }

    /** Field dimensions for 2025 Reefscape */
    public static final double FIELD_LENGTH_METERS = 17.548;

    /** Field width in meters. */
    public static final double FIELD_WIDTH_METERS = 8.052;
  }
}
