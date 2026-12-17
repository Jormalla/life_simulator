package organs;

import config.Config;
import exceptions.InvalidValueException;

/**
 * Simulate a heart
 * heart
 */
public class heart extends Organ {

    double capacity;
    int chambers;

    private heart(String name, String functions) {
        super(name, functions);
    }

    public heart(double capacity, int chambers){
        this("Corazón", "Bombear sangre al resto del organismo");
        setCapacity(capacity);
        setChambers(chambers);
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
         if (capacity < 0) {
            throw new InvalidValueException("No se puede poner un número inferior a 0 para la capacidad en litros del corazón");
        }
        this.capacity = capacity;
    }

    public int getChambers() {
        return chambers;
    }

    public void setChambers(int chambers) {
        if (chambers < Config.MIN_CHAMBERS) {
            throw new InvalidValueException("No se puede poner un número inferior a " + Config.MIN_CHAMBERS + "para las cámaras del corazón");
        }
        this.chambers = chambers;
    }
    
}
