
package frc.robot.subsystems.MechanismsSubsystem;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.MechanismConstants;

public class ArmSubsystem extends SubsystemBase {
    private SparkMax m_ArmMotor;
    private SparkMax m_ArmMotor2;
    private SparkMaxConfig m_ArmConfig1;
    private SparkMaxConfig m_ArmConfig2;

    public static ArmSubsystem instance;


  public ArmSubsystem() {

    m_ArmMotor = new SparkMax(MechanismConstants.kArmID1, MotorType.kBrushless);
    m_ArmMotor2 = new SparkMax(MechanismConstants.kArmID2, MotorType.kBrushless);
    
    m_ArmConfig1 = new SparkMaxConfig();
    m_ArmConfig1.smartCurrentLimit(40).idleMode(IdleMode.kBrake);
    m_ArmConfig2 = new SparkMaxConfig();
    m_ArmConfig2.smartCurrentLimit(40).idleMode(IdleMode.kBrake);

    m_ArmConfig2.follow(m_ArmMotor, true);
    m_ArmMotor.configure(m_ArmConfig1, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    m_ArmMotor2.configure(m_ArmConfig2, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public static ArmSubsystem getInstance(){

    if(instance == null){
      instance = new ArmSubsystem();
    }
    return instance;
  }

  public double encoderGiros(){

    return m_ArmMotor.getEncoder().getPosition();
  }

  public void armDown(){
      m_ArmMotor.set(.20);
      m_ArmMotor2.set(.20);
  }
  public void armUp(){
      m_ArmMotor.set(-.35);
      m_ArmMotor2.set(-.35);
  }

  public void stopArm(){
    m_ArmMotor.set(0);
    m_ArmMotor2.set(0);

  }

  
  @Override
  public void periodic() {
    SmartDashboard.putNumber("Arm Encoder Position:", m_ArmMotor.getEncoder().getPosition());
    SmartDashboard.putNumber("Arm Encoder Position 2:", m_ArmMotor2.getEncoder().getPosition());

  }
}
