package rpg.enemy.factory;

import rpg.enemy.ai.AIBehavior;
import rpg.enemy.components.Ability;
import rpg.enemy.components.LootTable;
import rpg.enemy.core.Stats;

public interface EnemyComponentFactory {
    Stats createBaseStats();
    Ability createSignatureAbility();
    LootTable createLootTable();
    AIBehavior createAIBehavior();
}