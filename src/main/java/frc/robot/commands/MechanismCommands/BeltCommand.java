package frc.robot.commands.MechanismCommands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MechanismsSubsystem.BeltSubsystem;

public class BeltCommand extends Command {

  public BeltCommand() {

    addRequirements(BeltSubsystem.getInstance());
  }

  @Override
  public void initialize() {

    BeltSubsystem.getInstance().transportFuel();
    BeltSubsystem.getInstance().UpFuel();
  }


  @Override
  public void execute() {}

  @Override
  public void end(boolean interrupted) {

    BeltSubsystem.getInstance().stop();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
