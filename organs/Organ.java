package organs;

import config.Config;
/**
 * Class which simulate an organ
 * Organ
 */
public abstract class Organ implements Runnable {
    private String name;
    private String functions;
    private int health;
    private Thread functioning;

    public Organ(String name, String functions){
        this.name = name;
        this.functions = functions;
        this.health = Config.MAX_HEALTH;
        this.functioning = new Thread(this);
        this.functioning.start();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFunctions() {
        return functions;
    }

    public void setFunctions(String functions) {
        this.functions = functions;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public abstract void function();
    
    @Override
    public void run() {
        function();
    }
    
}
