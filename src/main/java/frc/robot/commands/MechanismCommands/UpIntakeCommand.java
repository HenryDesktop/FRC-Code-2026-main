
package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.MechanismConstants;
import frc.robot.subsystems.MechanismsSubsystem.ArmSubsystem;

public class UpIntakeCommand extends Command {

  public UpIntakeCommand() {

    addRequirements(ArmSubsystem.getInstance());
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {

    if(ArmSubsystem.getInstance().encoderGiros() > MechanismConstants.kIntakeUp){

      ArmSubsystem.getInstance().armUp();
    }
    else{

      ArmSubsystem.getInstance().stopArm();
    }
  }

  @Override
  public void end(boolean interrupted) {

    ArmSubsystem.getInstance().stopArm();
  }

  @Override
  public boolean isFinished() {
    return !(ArmSubsystem.getInstance().encoderGiros() > MechanismConstants.kIntakeUp);
  }
}
