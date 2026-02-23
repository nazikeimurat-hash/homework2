package rpg.enemy.factory;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.ai.DefensiveAI;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;
import rpg.enemy.components.LootItem;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Stats;

public class IceEnemyFactory implements EnemyComponentFactory {
    @Override
    public Stats createBaseStats() {

        return new Stats(200, 15, 30, 8);
    }

    @Override
    public Ability createSignatureAbility() {
        return new Ability("Ледяной шип (Ice Spike)", AbilityType.MAGIC, 30);
    }

    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Осколок вечного льда"));
        loot.addItem(new LootItem("Ледяной кристалл"));
        return loot;
    }

    @Override
    public AIBehavior createAIBehavior() {
        return new DefensiveAI();
    }
}