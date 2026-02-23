package rpg.enemy.director;

import rpg.enemy.builder.EnemyBuilder;
import rpg.enemy.core.*;
import rpg.enemy.factory.EnemyComponentFactory;

public class EnemyDirector {

    public Enemy constructEnemy(EnemyBuilder builder, EnemyComponentFactory factory, String name, EnemyType type) {
        builder.reset();
        builder.buildName(name);
        builder.buildType(type);


        builder.buildStats(factory.createBaseStats());
        builder.buildAbility(factory.createSignatureAbility());
        builder.buildLootTable(factory.createLootTable());
        builder.buildAI(factory.createAIBehavior());

        return builder.build();
    }
}