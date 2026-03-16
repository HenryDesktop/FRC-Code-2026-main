package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.subsystems.MechanismsSubsystem.ShooterSubsystem;
import frc.robot.subsystems.SubsystemSwerve.SwerveSubsystem;
import frc.robot.commands.MechanismCommands.IntakeCommand;
import frc.robot.commands.MechanismCommands.BeltCommand;
import frc.robot.commands.MechanismCommands.DownIntakeCommand;
import frc.robot.commands.MechanismCommands.ShooterCommand;
import frc.robot.commands.MechanismCommands.ShooterCommandNOPID;
import frc.robot.commands.MechanismCommands.UpIntakeCommand;
import swervelib.SwerveInputStream;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.auto.NamedCommands;

import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;


public class RobotContainer {

private final SwerveSubsystem drivebase = new SwerveSubsystem();

  private final SendableChooser<Command> autoChooser;
  private final CommandXboxController driverController = new CommandXboxController(OperatorConstants.kDriverControllerPort);
  private final CommandXboxController mechaController = new CommandXboxController(OperatorConstants.kMechaControllerPort);


  public RobotContainer() {

    configureBindings();

    NamedCommands.registerCommand("Shoot", new ShooterCommand());
    NamedCommands.registerCommand("Belt", new BeltCommand());
    NamedCommands.registerCommand("IntakeUp", new UpIntakeCommand());
    NamedCommands.registerCommand("IntakeDown", new DownIntakeCommand());
    NamedCommands.registerCommand("Intake", new IntakeCommand(false));

     autoChooser = AutoBuilder.buildAutoChooser();

     SmartDashboard.putData("Auto Chooser", autoChooser);
      
  }

  SwerveInputStream driveAngularVelocity =
  SwerveInputStream.of(drivebase.getSwerveDrive(),
                        () -> -driverController.getLeftY(),
                        () -> -driverController.getLeftX())
                        .withControllerRotationAxis(() -> -driverController.getRightX())
                        .deadband(OperatorConstants.DEADBAND)
                        .scaleTranslation(1.5)
                        .scaleRotation(1)
                        .allianceRelativeControl(true);

 SwerveInputStream driveDirectAngle =
      SwerveInputStream.of(drivebase.getSwerveDrive(),
                                                () -> -driverController.getLeftY(),
                                                  () -> -driverController.getLeftX())
                                              .withControllerHeadingAxis(
                                                  driverController::getRightX,
                                                  driverController::getRightY)
                                                .deadband(OperatorConstants.DEADBAND)
                                                .scaleTranslation(1.5)
                                                .scaleRotation(1)
                                                .headingWhile(true)
                                                .allianceRelativeControl(true);

Command driveFieldOrientedDirectAngle = drivebase.driveFieldOriented(driveDirectAngle);
Command driveFieldOrientedAngularVelocity = drivebase.driveFieldOriented(driveAngularVelocity);


private void configureBindings() {
  
    drivebase.setDefaultCommand(driveFieldOrientedAngularVelocity);

    //----------------------------------MechanismController-----------------------------------
    mechaController.pov(90).whileTrue(new ShooterCommandNOPID());
    new Trigger(() -> mechaController.getLeftTriggerAxis() > 0.1).whileTrue(new BeltCommand());
    new Trigger(() -> mechaController.getRightTriggerAxis() > 0.1).whileTrue(new ShooterCommand());
    mechaController.x().toggleOnTrue(new IntakeCommand(false));
    mechaController.pov(0).whileTrue(new IntakeCommand(true));
    mechaController.rightBumper().onTrue(new DownIntakeCommand());
    mechaController.rightBumper().whileTrue( new IntakeCommad(true).alongwith(new BeltCommand(), new ShooterCommand())); //Parallel Command Group
    mechaController.leftBumper().onTrue(new UpIntakeCommand());
    mechaController.a().toggleOnTrue(new InstantCommand(() -> ShooterSubsystem.getInstance().toggleSetpoint()));
    //----------------------------------DriverController-----------------------------------
    driverController.x().onTrue(new InstantCommand (drivebase::zeroGyro, drivebase));

    driverController.leftBumper().toggleOnTrue(
    drivebase.run(() -> 
        drivebase.autoAlign(
            -driverController.getLeftY()*1.5,
            -driverController.getLeftX()*1.5
        )
    )
);
    

  }

    public Command getAutonomousCommand() {
      return autoChooser.getSelected();
  }

}
