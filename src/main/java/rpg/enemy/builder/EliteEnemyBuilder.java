package rpg.enemy.builder;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.*;
import rpg.enemy.enemy.EliteDragon;

public class EliteEnemyBuilder implements EnemyBuilder {
    private EliteDragon eliteEnemy;

    @Override public void reset() { this.eliteEnemy = new EliteDragon(); }
    @Override public void buildName(String name) { eliteEnemy.setName(name); }
    @Override public void buildType(EnemyType type) { eliteEnemy.setType(type); }
    @Override public void buildElement(ElementType element) { eliteEnemy.setElement(element); }
    @Override public void buildStats(Stats stats) { eliteEnemy.setStats(stats); }
    @Override public void buildAbility(Ability ability) { eliteEnemy.addAbility(ability); }


    @Override public void buildLootTable(LootTable lootTable) { eliteEnemy.setLootTable(lootTable); }

    @Override public void buildAI(AIBehavior ai) { eliteEnemy.setAi(ai); }


    @Override public Enemy build() { return this.eliteEnemy; }
}