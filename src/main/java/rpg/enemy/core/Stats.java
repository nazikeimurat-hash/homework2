package rpg.enemy.core;

public class Stats implements Cloneable {
    public int hp, damage, defense, speed; // Добавили speed (скорость)

    public Stats(int hp, int damage, int defense, int speed) {
        this.hp = hp;
        this.damage = damage;
        this.defense = defense;
        this.speed = speed;
    }

    @Override
    public Stats clone() {
        try {
            return (Stats) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    @Override
    public String toString() {
        return String.format("HP:%d | Dmg:%d | Def:%d | Speed:%d", hp, damage, defense, speed);
    }
}