package frc.robot.subsystems.MechanismsSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MechanismConstants;

public class BeltSubsystem extends SubsystemBase {

  private static BeltSubsystem m_subIndex;
  private SparkMax m_belt;
  private SparkMax m_balls;
  private SparkMaxConfig m_beltConfig;

  public BeltSubsystem() {

    m_belt = new SparkMax(MechanismConstants.kBeltID, MotorType.kBrushless);
    m_balls = new SparkMax(MechanismConstants.kBallsID, MotorType.kBrushless);

    m_beltConfig = new SparkMaxConfig();
    

    m_beltConfig.smartCurrentLimit(40).idleMode(IdleMode.kBrake);

    m_belt.configure(m_beltConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
 }

  public static BeltSubsystem getInstance(){

    if(m_subIndex == null)
      m_subIndex = new BeltSubsystem();
    return m_subIndex;
  }

  public void transportFuel(){
    m_belt.set(.7);
  }

    public void UpFuel(){
    m_balls.set(-.9);
  }

  public void stop(){
    m_belt.set(0.0);
    m_balls.set(0);
  }

  @Override
  public void periodic() {

    SmartDashboard.putNumber("Motor Ampers", m_belt.getAppliedOutput());
    SmartDashboard.putNumber("Pico", m_belt.getBusVoltage());


  }
}
