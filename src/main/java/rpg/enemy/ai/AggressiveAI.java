package rpg.enemy.ai;
public class AggressiveAI implements AIBehavior {
    @Override
    public void act() { System.out.println("ИИ: Атакует без остановки!"); }
}