package frc.robot;

import edu.wpi.first.math.geometry.Translation3d;
import frc.robot.CustomTypes.MotorData;
import frc.robot.CustomTypes.PID;
import frc.robot.Subsystems.Drive.Swerve.SwerveModuleLocations;

public class Constants {

  

    //#region Button Constants
    /*
      * this is where button ID contstants should be defined
      */
    public static final class ButtonConstants{
        
    }

    public static final class PigeonConstants{
        public static final int PIGEON_2_ID = 9; 
    }

    //#region Controller Constants
    public static final class ControllerConstants {
      public static final int XBOX_CONTROLLER_PORT = 0;
      public static final int JOYSTICK_PORT = 1;
      public static final double DEADZONE_DRIVE    = 0.1;
      public static final double DEADZONE_STEER    = 0.3;
    }

    //#region Input Constants
    public class InputConstants {

      public static final int JOYSTICK_PORT = 0;
      public static final int XBOX_CONTROLLER_PORT = 0;
      public static final int BUTTON_BOARD_PORT = 1;

    }


    //#region Swerve Drive Constants
    public static final class SwerveDriveConstants {
      // Final Robot Constants
      // 11.875 for 29" side (front)
      // 12.375 for 30" side (side)
      //+x forward, +y left,
      public static final SwerveModuleLocations Robot2026SwerveLocations = new SwerveModuleLocations(
        11.875  * MathConstants.INCH_TO_METER, // LEFT_FRONT_WHEEL_X
        12.375  * MathConstants.INCH_TO_METER,   // LEFT_FRONT_WHEEL_Y
        11.875   * MathConstants.INCH_TO_METER, // RIGHT_FRONT_WHEEL_X
        -12.375 * MathConstants.INCH_TO_METER,   // RIGHT_FRONT_WHEEL_Y
        -11.875  * MathConstants.INCH_TO_METER, // RIGHT_REAR_WHEEL_X
        -12.375 * MathConstants.INCH_TO_METER,   // RIGHT_REAR_WHEEL_Y
        -11.875  * MathConstants.INCH_TO_METER, // LEFT_REAR_WHEEL_X
        11.375  * MathConstants.INCH_TO_METER    // LEFT_REAR_WHEEL_Y
      ); 
      // in case the autofill doesnt show, the can ids go as follows.
      // L/R F/B D/S M for left/right front/back drive/steer motor. it goes in order of lf,rf,lr,rr with drive first 
  
      
      
      public static final SwerveModuleLocations ROBOT_SWERVE_LOCATIONS = Robot2026SwerveLocations;

      public static final double WHEEL_RADIUS = 2.0 * MathConstants.INCH_TO_METER; // meters * 0.98 //TODO: measure wheel radius
      public static final double WHEEL_CIRCUMFERENCE = 2.0 * Math.PI * WHEEL_RADIUS; // meters/revolution 
      public static final double MAX_DRIVE_SPEED = 5.5; // meters/second
      public static final double MAX_STEER_RATE = .5; // rotations/second of a wheel for steer.
      public static final double MAX_TWIST_RATE = .6 * 2.0 * Math.PI; // radians/second of the robot rotation.

      public static final double CONTROLLER_TWIST_RATE = 2; // constant turn rate for using controller

      public static final int PIGEON_2_ID = 9; 

      public static final double DRIVE_GEAR_RATIO = 1.0/5.9;//.169; //TODO: measure gear ratio
      public static final double STEER_GEAR_RATIO = .05333333333;

      public static final double AUTO_ODOMETRY_DRIVE_MIN_SPEED = .1;
      public static final double AUTO_ODOMETRY_DRIVE_MAX_SPEED = 2;

      public static final double AUTO_ODOMETRY_DRIVE_TARGET_ALLOWED_ERROR = .1; // in meters
      public static final double AUTO_ODOMETRY_DRIVE_SLOWDOWN_DISTANCE = .6; // in meters

      public static final int DRIVE_FREE_LIMIT = 45; 
      public static final int DRIVE_STALL_LIMIT = 60; 

      /**
       * Inverts the steer motor so that positive motor motion = counter-clockwise wheel rotation
       * (the same direction the CANcoder and WPILib use). The old code achieved this by negating
       * the velocity setpoint. If a wheel spins away from its target, flip this.
       */
      public static final boolean STEER_MOTOR_INVERTED = true;

      public static final double mpsPerRpm = DRIVE_GEAR_RATIO * WHEEL_CIRCUMFERENCE / 60.0;
      public static final double kV_rpm = 0 * mpsPerRpm;  // V per RPM
      public static final double kA_rpm = 0 * mpsPerRpm; // V per RPM/s

      //PIDS
      public static PID STEER_PID = new PID(0.0004,0,0.0001,0.0001);//dont use only use PD and maybe some ks
      public static PID DRIVE_PID = new PID(0.0003,0.0000001,0.005,0,kV_rpm,kA_rpm,0);//dont use I

       
      //LEFT FRONT
      public static final MotorData LEFT_FRONT_DRIVE_MOTOR_DATA = new MotorData(10, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, DRIVE_PID);
      public static final MotorData LEFT_FRONT_STEER_MOTOR_DATA = new MotorData(11, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, STEER_PID);
      public static final int LEFT_FRONT_STEER_ENCODER_ID = 12;

      //LEFT REAR
      public static final MotorData LEFT_REAR_DRIVE_MOTOR_DATA = new MotorData(20, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, DRIVE_PID);
      public static final MotorData LEFT_REAR_STEER_MOTOR_DATA = new MotorData(21, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, STEER_PID);
      public static final int LEFT_REAR_STEER_ENCODER_ID = 22;
      //RIGHT FRONT
      public static final MotorData RIGHT_FRONT_DRIVE_MOTOR_DATA = new MotorData(30, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, DRIVE_PID);
      public static final MotorData RIGHT_FRONT_STEER_MOTOR_DATA = new MotorData(31, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, STEER_PID);
      public static final int RIGHT_FRONT_STEER_ENCODER_ID = 32;

      //RIGHT REAR
      public static final MotorData RIGHT_REAR_DRIVE_MOTOR_DATA = new MotorData(40, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, DRIVE_PID);
      public static final MotorData RIGHT_REAR_STEER_MOTOR_DATA = new MotorData(41, DRIVE_FREE_LIMIT, DRIVE_STALL_LIMIT, STEER_PID);
      public static final int RIGHT_REAR_STEER_ENCODER_ID = 42;
     
    }

    //#region Math Constants
    public static final class MathConstants
    {
      public static final double INCH_TO_METER = 0.0254;
      public static final double EPSILON = 1e-6;
    }

    //#region Vision Constants
    public class VisionConstants {

      public static final int VALUES_TO_AVERAGE = 5; // Number of values to average for smoothing the robot's position and rotation estimates
      
      public static final String LIMELIGHT_NAME = "limelight";

      public static final double HUB_FIELD_SPACE_Z_POSITION = 1.8288;
      public static final double RED_HUB_FIELD_SPACE_X_POSITION = 11.919;
      public static final double RED_HUB_FIELD_SPACE_Y_POSITION = 4.02844;
      public static final double BLUE_HUB_FIELD_SPACE_X_POSITION = 4.626; 
      public static final double BLUE_HUB_FIELD_SPACE_Y_POSITION = 4.02844; 
      public static final Translation3d RED_HUB_POSE = new Translation3d(RED_HUB_FIELD_SPACE_X_POSITION, RED_HUB_FIELD_SPACE_Y_POSITION,HUB_FIELD_SPACE_Z_POSITION);
      public static final Translation3d BLUE_HUB_POSE = new Translation3d(BLUE_HUB_FIELD_SPACE_X_POSITION, BLUE_HUB_FIELD_SPACE_Y_POSITION,HUB_FIELD_SPACE_Z_POSITION);


      /** Ignore MegaTag 2 estimates while the robot spins faster than this (deg/s), since gyro/camera latency makes them unreliable. */
      public static final double MAX_YAW_RATE_DEG_PER_SEC = 720.0;

      //PoseEstimator Queue
      /** Base XY standard deviation (meters) at 1 m with one tag. Raise if the pose jumps, lower if drift corrects too slowly. */
      public static final double BASE_XY_STD_DEV = 0.5;

      /** Huge theta std dev so the estimator ignores vision rotation and trusts the gyro. shouldn't need to be changed, change if gyro unreliable*/
      public static final double IGNORE_THETA_STD_DEV = 9999999;

    }
   
}
