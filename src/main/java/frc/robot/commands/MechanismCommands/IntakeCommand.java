package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MechanismsSubsystem.IntakeSubsystem;

public class IntakeCommand extends Command {

  boolean reverse;
  public IntakeCommand(boolean Reverse) {
    addRequirements(IntakeSubsystem.getInstance());
    this.reverse = Reverse;
  }

  @Override
  public void initialize() {}

  @Override
  public void execute() {
    if (reverse == true){
      IntakeSubsystem.getInstance().Reverse();
    }
    else{
      IntakeSubsystem.getInstance().Feed();
    }
  }

  @Override
  public void end(boolean interrupted) {
    IntakeSubsystem.getInstance().StopFeed();
  }

  @Override
  public boolean isFinished() {

    return false;
  }
}
