package frc.robot.subsystems.MechanismsSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MechanismConstants;

public class ShooterSubsystem extends SubsystemBase {

  public SparkMax m_shooter1;
  public SparkMax m_shooter2;
  
  private SparkMaxConfig m_shooter1Config;
  private SparkMaxConfig m_shooter2Config;
  private static ShooterSubsystem instance;

  private PIDController m_shoot1PID;
  private double originalSP = -2400;
  private double currentSP = -2400;

  private boolean pidEnabled;

  private double output1;

  private double limitPower = -0.8;
  private double distanceToTag;
  private double sPCalculate;

  public ShooterSubsystem() {

    m_shooter1 = new SparkMax(MechanismConstants.kShootmotor1, MotorType.kBrushless);
    m_shooter2 = new SparkMax(MechanismConstants.kShootmotor2, MotorType.kBrushless);

    m_shooter1Config = new SparkMaxConfig();
    m_shooter2Config = new SparkMaxConfig();
    m_shooter1Config.smartCurrentLimit(40);
    m_shooter2Config.smartCurrentLimit(40);
    
    m_shoot1PID = new PIDController(MechanismConstants.kPShoot, MechanismConstants.kIShoot, MechanismConstants.kDShoot);
    m_shoot1PID.setSetpoint(-2400);
    m_shooter2Config.follow(m_shooter1, true);
    m_shooter1Config.idleMode(IdleMode.kCoast);
    m_shooter2Config.idleMode(IdleMode.kCoast);
    
    m_shooter1.configure(m_shooter1Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_shooter2.configure(m_shooter2Config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

   public static ShooterSubsystem getInstance(){

    if(instance == null){

      instance = new ShooterSubsystem();
    }
    return instance;
  }

  public void setSetpointHalf(){
    currentSP = originalSP / 2;
    m_shoot1PID.setSetpoint(currentSP);
  }
  public void restoreSetpoint(){
    currentSP =  originalSP;
    m_shoot1PID.setSetpoint(originalSP);
  }
  public void toggleSetpoint() {
      if (currentSP == originalSP) {
          setSetpointHalf();
      } else {
          restoreSetpoint();
      }
  }

  public void Stop(){

    m_shooter1.set(0);
    m_shooter2.set(0);
  }

  public void Shoot(){

    m_shooter1.set(-0.5);
    m_shooter2.set(0.5);
  }
  public void enablePID(boolean enable){

    pidEnabled = enable;
  }

  @Override
  public void periodic() {
 
    if(pidEnabled){

      output1 = m_shoot1PID.calculate(m_shooter1.getEncoder().getVelocity());
    }
    else{

      output1 = 0.0;
    }

    if(output1 < limitPower) output1 = limitPower;

      m_shooter1.set(output1);

    SmartDashboard.putNumber("RPM 1", m_shooter1.getEncoder().getVelocity());
    SmartDashboard.putNumber("RPM 2", m_shooter2.getEncoder().getVelocity());

    // if (pidEnabled == true){
    //   if(Math.abs(LimelightHelpers.getBotPose_TargetSpace("")[2]) > 0)
    //   distanceToTag = Math.sqrt(Math.abs(Math.pow(LimelightHelpers.getBotPose_TargetSpace("")[2], 2) - Math.pow(FieldConstants.aprilTagHubHeight, 2)));
    //   SmartDashboard.putNumber("z", LimelightHelpers.getBotPose_TargetSpace("")[2]);  
    //   sPCalculate = Conversions.distanceToRPM(distanceToTag);
    //   m_shoot1PID.setSetpoint(-sPCalculate);
    // }

    SmartDashboard.putNumber("sPCalculate", sPCalculate);
    SmartDashboard.putNumber("DistanceToTag", distanceToTag);
    SmartDashboard.putNumber("Current Setpoint", currentSP);
    
  }
}
