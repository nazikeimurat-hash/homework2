package rpg.enemy.builder;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.ElementType;
import rpg.enemy.core.Enemy;
import rpg.enemy.core.EnemyType;
import rpg.enemy.core.Stats;

public interface EnemyBuilder {
    void reset();
    void buildName(String name);
    void buildType(EnemyType type);
    void buildElement(ElementType element);
    void buildStats(Stats stats);
    void buildAbility(Ability ability);
    void buildLootTable(LootTable lootTable); // Тапсырмаға сай қосылды
    void buildAI(AIBehavior ai);

    Enemy build();
}