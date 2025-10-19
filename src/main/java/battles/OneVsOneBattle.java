package battles;

import arenas.Arena;
import droids.Droid;
import utils.BattleLogger;
import java.util.Random;

/* Клас, що реалізує поєдинок 1 на 1 між двома дроїдами */
public class OneVsOneBattle extends Battle{
    private Droid droid1;
    private Droid droid2;
    private BattleLogger logger;
    private Arena arena;

    /* Конструктор, що задає учасників бою, арену та логер */
    public OneVsOneBattle(Droid d1, Droid d2, Arena arena, BattleLogger logger){
        this.droid1 = d1;
        this.droid2 = d2;
        this.arena = arena;
        this.logger = logger;
    }

    /* Метод, який запускає сам бій 1 на 1.
    Випадковим чином вибирається, хто атакує першим.
    Після кожної атаки ролі змінюються */
    @Override
    public void start() {
        logger.log("Battle start: " + droid1.getName() + " vs " + droid2.getName());
        Random random = new Random();

        /* Випадковий вибір першого атакуючого */
        Droid attacker = random.nextBoolean() ? droid1 : droid2;
        Droid defender = (attacker == droid1) ? droid2 : droid1;

        /* Бій триває, поки обидва дроїди живі */
        while (!droid1.isDestroyed() && !droid2.isDestroyed()){
            logger.log("\n" + attacker.getName() + " attacks!");

            /* Арена може впливати на дроїдів (наприклад, зменшення або збільшення урону) */
            arena.applyEffect(attacker, defender);

            /* Виконується атака */
            attacker.attack(defender);

            /* Якщо захисник знищений — бій завершується */
            if(defender.isDestroyed()){
                logger.log(defender.getName() + " is destroyed!");
                break;
            }

            /* Зміна ролей: тепер атакує інший дроїд */
            Droid temp = attacker;
            attacker = defender;
            defender = temp;
        }

        /* Оголошення переможця */
        logger.log("\nWinner: " + (droid1.isDestroyed() ? droid2.getName() : droid1.getName()));
    }
}
