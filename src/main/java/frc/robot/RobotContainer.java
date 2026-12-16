// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.hardware.Pigeon2;

import edu.wpi.first.math.kinematics.SwerveModulePosition;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.Constants.ButtonConstants;
import frc.robot.Constants.InputConstants;
import frc.robot.Constants.PigeonConstants;
import frc.robot.Commands.Drive.SwerveDrive.SwerveDriveCommand;

import frc.robot.Subsystems.Drive.Swerve.SwerveDriveSubsystem;
import frc.robot.Subsystems.GlobalPose.SwerveGlobalRobotPoseEstimatorSubsystem;
import frc.robot.Subsystems.Input.Input;
import frc.robot.Subsystems.Vision.VisionSubsystem;

/**
 * This class is where the bulk of the robot should be declared. Since Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of the robot (including
 * subsystems, commands, and trigger mappings) should be declared here.
 */
public class RobotContainer {
  // The robot's subsystems and commands are defined here...



  //VisionSubsystem visionSubsystem;
  SwerveDriveSubsystem swerveDriveSubsystem;

 
  
  Pigeon2 gyro;
  Joystick joystick;
  XboxController xboxController;
  GenericHID buttonBoard;
  Input input;

  //SwerveGlobalRobotPoseEstimatorSubsystem swerveGlobalRobotPoseEstimatorSubsystem;

  /** The container for the robot. Contains subsystems, OI devices, and commands. */
  public RobotContainer(SendableChooser<Command> autonChooser) {
    SmartDashboard.putData(autonChooser);

    //Instantiate Subsystems here
    
    joystick = new Joystick(InputConstants.JOYSTICK_PORT);
    xboxController = new XboxController(InputConstants.XBOX_CONTROLLER_PORT);
    buttonBoard = new GenericHID(InputConstants.BUTTON_BOARD_PORT);
    input = new Input(joystick, xboxController);
    gyro = new Pigeon2(PigeonConstants.PIGEON_2_ID); //obviouslly set the id to something else


    swerveDriveSubsystem = new SwerveDriveSubsystem(gyro);
    
   // visionSubsystem = new VisionSubsystem(gyro);
    
    //swerveGlobalRobotPoseEstimatorSubsystem = new SwerveGlobalRobotPoseEstimatorSubsystem(visionSubsystem, gyro, swerveDriveSubsystem.getKinematics(), () -> swerveDriveSubsystem.getModulePositions());
    
    // Configure the trigger bindings
    configureBindings();
  }

  /**
   * Use this method to define your trigger->command mappings. Triggers can be created via the
   * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with an arbitrary
   * predicate, or via the named factories in {@link
   * edu.wpi.first.wpilibj2.command.button.CommandGenericHID}'s subclasses for {@link
   * CommandXboxController Xbox}/{@link edu.wpi.first.wpilibj2.command.button.CommandPS4Controller
   * PS4} controllers or {@link edu.wpi.first.wpilibj2.command.button.CommandJoystick Flight
   * joysticks}.
   */
  private void configureBindings() {
    //make sure to actually set the button numbers for the button board and xbox controller, the current numbers are just placeholders
    


    //SWERVE DRIVE
    swerveDriveSubsystem.setDefaultCommand(new SwerveDriveCommand(swerveDriveSubsystem, input));
    new JoystickButton(buttonBoard,ButtonConstants.TOGGLE_FIELD_RELATIVE).onTrue(Commands.runOnce(() -> input.toggleFieldRelative())); //toggle field relative driving
   
    //XBOX Controller Buttons 
    new JoystickButton(xboxController, XboxController.Button.kLeftBumper.value).onTrue(Commands.runOnce(()-> input.incrementControllerTranslationSpeed()));
    new JoystickButton(xboxController, XboxController.Button.kBack.value).onTrue(Commands.runOnce(()-> input.decrementControllerTranslationSpeed()));
    new JoystickButton(xboxController, XboxController.Button.kRightBumper.value).onTrue(Commands.runOnce(()-> input.incrementControllerTwistSpeed()));
    new JoystickButton(xboxController, XboxController.Button.kStart.value).onTrue(Commands.runOnce(()-> input.decrementControllerTwistSpeed()));

    //VISION Buttons
    //new JoystickButton(xboxController, 1).onTrue(Commands.runOnce(()-> visionSubsystem.setLEDs(false)));
    //new JoystickButton(xboxController, 1).onTrue(Commands.runOnce(()-> visionSubsystem.setLEDs(true)));


    //SysID buttons
    new JoystickButton(xboxController, XboxController.Button.kA.value).whileTrue(swerveDriveSubsystem.driveSysIdQuasistatic(SysIdRoutine.Direction.kForward));
    new JoystickButton(xboxController, XboxController.Button.kB.value).whileTrue(swerveDriveSubsystem.driveSysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    new JoystickButton(xboxController, XboxController.Button.kY.value).whileTrue(swerveDriveSubsystem.driveSysIdDynamic(SysIdRoutine.Direction.kForward));
    new JoystickButton(xboxController, XboxController.Button.kX.value).whileTrue(swerveDriveSubsystem.driveSysIdDynamic(SysIdRoutine.Direction.kReverse));

    new JoystickButton(xboxController, ButtonConstants.QUASI_FORWARD).whileTrue(swerveDriveSubsystem.driveSysIdQuasistatic(SysIdRoutine.Direction.kForward));
    new JoystickButton(xboxController, ButtonConstants.QUASI_REVERSE).whileTrue(swerveDriveSubsystem.driveSysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    new JoystickButton(xboxController, ButtonConstants.DYNAMIC_FORWARD).whileTrue(swerveDriveSubsystem.driveSysIdDynamic(SysIdRoutine.Direction.kForward));
    new JoystickButton(xboxController, ButtonConstants.DYNAMIC_REVERSE).whileTrue(swerveDriveSubsystem.driveSysIdDynamic(SysIdRoutine.Direction.kReverse));
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand(SendableChooser<Command> autonChooser) 
  {

    return autonChooser.getSelected(); 
  }
}