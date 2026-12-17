package organs;

import config.Config;
import exceptions.InvalidValueException;

/**
 * Simulate a heart
 * heart
 */
public class Heart extends Organ {

    private double capacity;
    private int chambers;
    private int beatsPerMinute;

    private Heart(String name, String functions) {
        super(name, functions);
    }

    public Heart(double capacity, int chambers, int beatsPerMinute) {
        this("Corazón", "Bombear sangre al resto del organismo");
        setCapacity(capacity);
        setChambers(chambers);
        this.beatsPerMinute = beatsPerMinute;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        if (capacity <= 0) {
            throw new InvalidValueException(
                    "No se puede poner un número inferior o igual 0 para la capacidad en litros del corazón");
        }
        this.capacity = capacity;
    }

    public int getChambers() {
        return chambers;
    }

    public void setChambers(int chambers) {
        if (chambers < Config.MIN_CHAMBERS) {
            throw new InvalidValueException(
                    "No se puede poner un número inferior a " + Config.MIN_CHAMBERS + "para las cámaras del corazón");
        }
        this.chambers = chambers;
    }

    public int getBeatsPerMinute() {
        return beatsPerMinute;
    }

    public void setBeatsPerMinute(int beatsPerMinute) {
        this.beatsPerMinute = beatsPerMinute;
        if (this.beatsPerMinute == 0) {
            setHealth(0);
        }
    }

    private int waitTime() {
        return (Config.MINUTE / getBeatsPerMinute()) * 1000;
    }

    private String beat() throws InterruptedException {
        Thread.sleep(waitTime());
        return "Pum - Pum";
    }

    @Override
    public void function() {
        try {
            while (getHealth() > 0) {
                System.out.println(beat());
            }
        }catch (InterruptedException e){
            System.out.println("Se interrumpió el corazón");
        }
       
    }

}
