// rpg/enemy/core/Enemy.java
package rpg.enemy.core;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;

import java.util.ArrayList;
import java.util.List;

public class Enemy implements Cloneable {
    public String name;
    public EnemyType type;
    public ElementType element;
    public Stats stats;
    public List<Ability> abilities = new ArrayList<>();
    public LootTable lootTable;
    public AIBehavior ai;

    // Барлық Setter-лер (Builder осыларды қолданады)
    public void setName(String name) { this.name = name; }
    public void setType(EnemyType type) { this.type = type; }
    public void setElement(ElementType element) { this.element = element; }
    public void setStats(Stats stats) { this.stats = stats; }
    public void addAbility(Ability ability) { this.abilities.add(ability); }
    public void setLootTable(LootTable lootTable) { this.lootTable = lootTable; } // Қатені түзететін метод
    public void setAi(AIBehavior ai) { this.ai = ai; } // Қатені түзететін метод


    @Override
    public Enemy clone() {
        try {
            Enemy cloned = (Enemy) super.clone();
            if (this.stats != null) cloned.stats = this.stats.clone(); // Статтарды көшіру
            cloned.abilities = new ArrayList<>(this.abilities);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }



    public void display() {
        System.out.println("=== " + name + " (" + type + ") ===");
        if (stats != null) System.out.println("Статтары: " + stats.toString());

        if (!abilities.isEmpty()) System.out.println("Негізгі қабілеті: " + abilities.get(0).name);

        if (lootTable != null) System.out.println("Олжа (Лут): " + lootTable.items.size() + " зат түседі");
        if (ai != null) System.out.println("Мінез-құлқы: " + ai.getClass().getSimpleName());
        System.out.println("===============================\n");
    }}