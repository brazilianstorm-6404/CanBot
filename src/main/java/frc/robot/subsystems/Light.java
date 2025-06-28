package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj.DigitalOutput;
import edu.wpi.first.wpilibj.Timer;

public class Light extends SubsystemBase {
    Timer timer = new Timer();
    DigitalOutput digitalPin = new DigitalOutput(0);
    boolean luz;

    public Light() {

    }

    public void Digital(boolean button) {

        if (button) {
            if (timer.get() > 0.5) {
                luz = !luz;
                timer.reset();
            }
            digitalPin.set(luz);
        }
    }
}