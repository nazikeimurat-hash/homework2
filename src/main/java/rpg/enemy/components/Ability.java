package rpg.enemy.components;
public class Ability {
    public String name;
    public AbilityType type;
    public int power;
    public Ability(String name, AbilityType type, int power) {
        this.name = name; this.type = type; this.power = power;
    }
    @Override
    public String toString() { return name + " (" + power + " dmg)"; }
}