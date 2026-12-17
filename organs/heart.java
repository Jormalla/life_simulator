package organs;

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
        this.capacity = capacity;
        this.chambers = chambers;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public int getChambers() {
        return chambers;
    }

    public void setChambers(int chambers) {
        this.chambers = chambers;
    }
    
    
}
