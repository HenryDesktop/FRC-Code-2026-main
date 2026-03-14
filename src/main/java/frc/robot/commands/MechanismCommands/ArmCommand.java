
package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.MechanismsSubsystem.ArmSubsystem;

public class ArmCommand extends Command {

  boolean up;

  public ArmCommand(boolean Up) {
    this.up = Up;
    addRequirements(ArmSubsystem.getInstance());
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    if (up){
      ArmSubsystem.getInstance().armUp();
    }
    else{
      ArmSubsystem.getInstance().armDown();
    }
  }

  @Override
  public void end(boolean interrupted) {
    ArmSubsystem.getInstance().stopArm();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
