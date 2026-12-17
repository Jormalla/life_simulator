package organs;

import config.Config;
/**
 * Class which simulate an organ
 * Organ
 */
public class Organ {
    private String name;
    private String functions;
    private int health;

    public Organ(String name, String functions){
        this.name = name;
        this.functions = functions;
        this.health = Config.MAX_HEALTH;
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
    
}
