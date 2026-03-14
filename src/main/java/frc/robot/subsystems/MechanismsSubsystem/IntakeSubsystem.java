package frc.robot.subsystems.MechanismsSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkFlex;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkFlexConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MechanismConstants;

public class IntakeSubsystem extends SubsystemBase {

  private SparkFlex m_IntakeMotor;

  public static IntakeSubsystem instance;
  private SparkFlexConfig m_IntakeConfig;


  public IntakeSubsystem() {

    m_IntakeMotor = new SparkFlex(MechanismConstants.kIntakeID, MotorType.kBrushless); 

    m_IntakeConfig = new SparkFlexConfig();
    m_IntakeConfig.smartCurrentLimit(40);
    m_IntakeMotor.configure(m_IntakeConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

  }

  public static IntakeSubsystem getInstance(){

    if(instance == null){
      instance = new IntakeSubsystem();
    }
    return instance;
  }

  public void Feed(){
    m_IntakeMotor.set(0.7);
  }

  public void Reverse(){
    m_IntakeMotor.set(-0.75);
  }

  public void StopFeed(){
    m_IntakeMotor.set(0);
  }
  
  @Override
  public void periodic() {
  }
}
