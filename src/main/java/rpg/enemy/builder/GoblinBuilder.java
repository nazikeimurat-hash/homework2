package rpg.enemy.builder;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.*;
import rpg.enemy.enemy.Goblin;

public class GoblinBuilder implements EnemyBuilder {
    private Goblin goblin;

    @Override public void reset() { this.goblin = new Goblin(); }
    @Override public void buildName(String name) { goblin.setName(name); }
    @Override public void buildType(EnemyType type) { goblin.setType(type); }
    @Override public void buildElement(ElementType element) { goblin.setElement(element); }
    @Override public void buildStats(Stats stats) { goblin.setStats(stats); }
    @Override public void buildAbility(Ability ability) { goblin.addAbility(ability); }

    @Override public void buildLootTable(LootTable lootTable) { goblin.setLootTable(lootTable); }
    @Override public void buildAI(AIBehavior ai) { goblin.setAi(ai); }


    @Override public Enemy build() { return this.goblin; }
}