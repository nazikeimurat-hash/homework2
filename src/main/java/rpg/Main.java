package rpg;

import rpg.enemy.builder.DragonBossBuilder;
import rpg.enemy.builder.EnemyBuilder;
import rpg.enemy.builder.GoblinBuilder;
import rpg.enemy.core.Enemy;
import rpg.enemy.core.EnemyType;
import rpg.enemy.director.EnemyDirector;
import rpg.enemy.factory.EnemyComponentFactory;
import rpg.enemy.factory.FireEnemyFactory;
import rpg.enemy.factory.IceEnemyFactory;
import rpg.enemy.prototype.EnemyRegistry;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== RPG Enemy System (Capstone)  ===\n");

        EnemyDirector director = new EnemyDirector();
        EnemyRegistry registry = new EnemyRegistry();

        EnemyComponentFactory fireFactory = new FireEnemyFactory();
        EnemyComponentFactory iceFactory = new IceEnemyFactory();

        EnemyBuilder bossBuilder = new DragonBossBuilder();
        EnemyBuilder goblinBuilder = new GoblinBuilder();



        Enemy fireDragonBoss = director.constructEnemy(bossBuilder, fireFactory, "Огненный Дракон-Босс", EnemyType.BOSS);
        registry.register("FireDragon", fireDragonBoss);
        fireDragonBoss.display();

        Enemy iceGoblin = director.constructEnemy(goblinBuilder, iceFactory, "Ледяной Гоблин", EnemyType.NORMAL);
        registry.register("IceGoblin", iceGoblin);
        iceGoblin.display();


        System.out.println(">>> 2.Prototype <<<");


        Enemy clonedGoblin1 = registry.getEnemy("IceGoblin");
        clonedGoblin1.setName("Ледяной Гоблин - Жауынгер 1");
        clonedGoblin1.display();

        Enemy clonedGoblin2 = registry.getEnemy("IceGoblin");
        clonedGoblin2.setName("Ледяной Гоблин - Жауынгер 2");
        clonedGoblin2.display();


    }
}