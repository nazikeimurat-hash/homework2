package rpg.enemy.factory;

import rpg.enemy.ai.*;
import rpg.enemy.components.*;
import rpg.enemy.core.Stats;

public class PoisonEnemyFactory implements EnemyComponentFactory {
    @Override
    public Stats createBaseStats() {
        return new Stats(90, 18, 12, 12);
    }

    @Override
    public Ability createSignatureAbility() {
        return new Ability("Токсичный плевок", AbilityType.MAGIC, 25);
    }

    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Флакон с ядом"));
        return loot;
    }

    @Override
    public AIBehavior createAIBehavior() {
        return new DefensiveAI();
    }
}