package frc.robot;
import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Knead;
import edu.wpi.first.wpilibj.DigitalOutput;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.RunCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;


public class RobotContainer {
  Knead kneading = new Knead();
  DriveTrain drive = new DriveTrain();
  XboxController pilot = new XboxController(0);
  Timer timer = new Timer();
  DigitalOutput digitalPin = new DigitalOutput(0);
  boolean luz;

  public RobotContainer() {
    configureBindings();
  }
  

  private void configureBindings() {
    kneading.setDefaultCommand(new RunCommand(() -> {
      kneading.Speed(pilot.getAButton(), pilot.getYButton());
    }, kneading));

    drive.setDefaultCommand(new RunCommand(() -> {
      drive.Speed(pilot.getRightX(), pilot.getLeftY(), pilot.getLeftX(), pilot.getLeftTriggerAxis());
    }, drive));
    
  }

  public Command getAutonomousCommand() {
  return null;
  }
}

  

