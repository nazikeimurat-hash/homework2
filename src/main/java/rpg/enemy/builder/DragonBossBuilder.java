package rpg.enemy.builder;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.*;
import rpg.enemy.enemy.DragonBoss;

public class DragonBossBuilder implements EnemyBuilder {
    private DragonBoss boss;

    @Override public void reset() { this.boss = new DragonBoss(); }
    @Override public void buildName(String name) { boss.setName(name); }
    @Override public void buildType(EnemyType type) { boss.setType(type); }
    @Override public void buildElement(ElementType element) { boss.setElement(element); }
    @Override public void buildStats(Stats stats) { boss.setStats(stats); }
    @Override public void buildAbility(Ability ability) { boss.addAbility(ability); }


    @Override public void buildLootTable(LootTable lootTable) { boss.setLootTable(lootTable); }

    @Override public void buildAI(AIBehavior ai) { boss.setAi(ai); }


    @Override public Enemy build() { return this.boss; }
}