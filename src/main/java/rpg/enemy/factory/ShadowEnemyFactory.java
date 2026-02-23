package rpg.enemy.factory;

import rpg.enemy.ai.*;
import rpg.enemy.components.*;
import rpg.enemy.core.Stats;

public class ShadowEnemyFactory implements EnemyComponentFactory {
    @Override
    public Stats createBaseStats() {
        return new Stats(80, 25, 10, 25); // Мало ХП, но очень быстрые
    }

    @Override
    public Ability createSignatureAbility() {
        return new Ability("Удар из тени", AbilityType.MELEE, 45);
    }

    @Override
    public LootTable createLootTable() {
        LootTable loot = new LootTable();
        loot.addItem(new LootItem("Кинжал ассасина"));
        loot.addItem(new LootItem("Теневая пыль"));
        return loot;
    }

    @Override
    public AIBehavior createAIBehavior() {
        return new AggressiveAI();
    }
}