
package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MechanismsSubsystem.ShooterSubsystem;

public class ShooterCommandNOPID extends Command {
  public ShooterCommandNOPID() {
    addRequirements(ShooterSubsystem.getInstance());
  }

  @Override
  public void initialize() {

    ShooterSubsystem.getInstance().enablePID(false);

  }

  @Override
  public void execute() {
    ShooterSubsystem.getInstance().Shoot();
  }

  @Override
  public void end(boolean interrupted) {
    ShooterSubsystem.getInstance().Stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
