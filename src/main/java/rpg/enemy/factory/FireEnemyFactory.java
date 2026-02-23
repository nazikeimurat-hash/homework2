package rpg.enemy.factory;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.ai.AggressiveAI;
import rpg.enemy.components.Ability;
import rpg.enemy.components.AbilityType;
import rpg.enemy.components.LootItem;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Stats;

public class FireEnemyFactory implements EnemyComponentFactory {
    @Override
    public Stats createBaseStats() {

        return new Stats(150, 25, 10, 15);
    }

    @Override
    public Ability createSignatureAbility() {
        return new Ability("Огненный шар (Fireball)", AbilityType.MAGIC, 40);
    }

    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Огненная чешуя"));
        loot.addItem(new LootItem("Зелье защиты от огня"));
        return loot;
    }

    @Override
    public AIBehavior createAIBehavior() {
        return new AggressiveAI();
    }
}