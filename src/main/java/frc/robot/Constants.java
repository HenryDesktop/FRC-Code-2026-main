package frc.robot;

import edu.wpi.first.math.util.Units;

public final class Constants {
  public static class OperatorConstants {

    public static final int kDriverControllerPort = 0;
    public static final int kMechaControllerPort = 1;
    public static final double DEADBAND = .05;
    
  }
  /*
   * IDs for motors and PID values for mechanisms.
   * Mixed some autonomous values also in here, would be good to move
   */
  public static class MechanismConstants{

    public static final int kBeltID = 9;
    public static final int kIntakeID = 10;
    public static final int kArmID1 = 11;
    public static final int kArmID2 = 12;
    public static final int kBallsID = 13;
    public static final int kShootmotor1 = 14; //9
    public static final int kShootmotor2 = 15; //10  

    public static final double kPShoot = 0.0003; //0.0003
    public static final double kIShoot = 0.002; //0.002
    public static final double kDShoot = 0.00005; //0.00005

    public static final double kPAuto = 5.0; 
    public static final double kIAuto = 0.0; //0.00019
    public static final double kDAuto = 0.0;  

    public static final double kPAutoAngle = 5.0; 
    public static final double kIAutoAngle = 0.0; //0.00019
    public static final double kDAutoAngle = 0.0; 

    public static final double kIntakeUp = 0;
    public static final double kIntakeDown = 6.1;
  }

  public static class ClimberConstants{

    public static final int kClimbMotorID = 16;
    public static final double kP = 0.0; 
    public static final double kI = 0.0; 
    public static final double kD = 0.0; 
    public static final int kClimberSetpoint = 0;

  }

  public static class FieldConstants {
    public static final double aprilTagHubHeight = 1.12395 - 0.15;
    
  }


public static final double maxSpeed = Units.feetToMeters(8.5);

}