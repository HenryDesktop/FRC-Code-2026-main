
package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MechanismsSubsystem.ShooterSubsystem;

public class ShooterCommand extends Command {

  public ShooterCommand() {

    addRequirements(ShooterSubsystem.getInstance());
  }

  @Override
  public void initialize() {

    ShooterSubsystem.getInstance().enablePID(true);
  }

  @Override
  public void execute() {

    
  }

  @Override
  public void end(boolean interrupted) {

    ShooterSubsystem.getInstance().enablePID(false);
    ShooterSubsystem.getInstance().Stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
