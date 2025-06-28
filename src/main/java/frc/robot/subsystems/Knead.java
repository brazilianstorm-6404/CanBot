package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.VictorSPXControlMode;
import com.ctre.phoenix.motorcontrol.can.VictorSPX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Knead extends SubsystemBase {
  // chamar objetos
   Encoder kneadencoder;
   PIDController pid;
   double setpoint;
   boolean contador = false;
   boolean isblocked = false;
   VictorSPX kened;

  public Knead() {
// criar objetos
     /*pid = new PIDController(0.0000125, 0.0000001, 0.0000125);
     pid.setTolerance(250);
     kneadencoder = new Encoder(1, 2);
     kneadencoder.reset();*/
     kened = new VictorSPX(5);
     
  }

    
  public void Speed(boolean button1, boolean button2){
    if (button1) {
      kened.set(VictorSPXControlMode.PercentOutput, 1);
    } else if (button2){
      kened.set(VictorSPXControlMode.PercentOutput, -1);
    } else {
      kened.set(VictorSPXControlMode.PercentOutput, 0);
    }
  /*
if(block){
  isblocked = true;
}

if(button && !isblocked){
  contador = true;
}

if(pid.atSetpoint() && pid.getSetpoint() == 160000){
  contador = false;
}

if(contador){
  pid.setSetpoint(160000);
} 
else{
  pid.setSetpoint(0);
}
*/
  
}


  @Override
  //precisa ser chamado varias vezes
  public void periodic() {
    //victorMotor.set(pid.calculate(kneadencoder.get()));
    
    
  }

}



