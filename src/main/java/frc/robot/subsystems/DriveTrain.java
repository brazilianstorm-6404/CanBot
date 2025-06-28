package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;
import com.ctre.phoenix.motorcontrol.can.WPI_TalonSRX;


public class DriveTrain extends SubsystemBase {
    VictorSPX front_left;
    VictorSPX front_right;
    VictorSPX back_left;
    VictorSPX back_right;

    public DriveTrain (){
      
        front_left = new VictorSPX(2);
        front_right = new VictorSPX(1);
        back_left = new VictorSPX(4);
        back_right = new VictorSPX(3);
 
    }
    public void Speed(double rx, double ly, double lx, double t){

      front_left.set(VictorSPXControlMode.PercentOutput, -((-ly  + lx) + rx)*(1 - t));
      front_right.set(VictorSPXControlMode.PercentOutput, ((-ly - lx) - rx)*(1 - t));
      back_left.set(VictorSPXControlMode.PercentOutput, -((-ly   - lx) + rx)*(1 - t));
      back_right.set(VictorSPXControlMode.PercentOutput, ((-ly  + lx) - rx)*(1 - t));

       /*
        FL.setPower(((y + x) * turretF + turn) * vel);
        FR.setPower(((y - x) * turretF - turn) * vel);
        BL.setPower(((y - x) * turretF + turn) * vel);
        BR.setPower(((y + x) * turretF - turn) * vel);
       */

    }

}


   



