package battles;

import arenas.Arena;
import droids.Droid;
import utils.BattleLogger;
import java.util.List;
import java.util.Random;

/* Клас для реалізації командного бою "Команда 1" проти "Команди 2".
У кожній команді може бути кілька дроїдів */
public class TeamBattle extends Battle {

    private List<Droid> team1;
    private List<Droid> team2;
    private BattleLogger logger;
    private Arena arena;

    /* Конструктор, який задає обидві команди, арену та логер */
    public TeamBattle(List<Droid> team1, List<Droid> team2, Arena arena, BattleLogger logger) {
        this.team1 = team1;
        this.team2 = team2;
        this.arena = arena;
        this.logger = logger;
    }

    /* Перевіряє, чи є живі дроїди в команді */
    private boolean hasAlive(List<Droid> team) {
        for (Droid d : team) {
            if (!d.isDestroyed()) return true;
        }
        return false;
    }

    /* Повертає випадкового живого дроїда з команди */
    private Droid getRandomAlive(List<Droid> team, Random r) {
        Droid d;
        do {
            d = team.get(r.nextInt(team.size()));
        } while (d.isDestroyed() && hasAlive(team));
        return d.isDestroyed() ? null : d;
    }

    /* Основний метод, який запускає командний бій.
    Кожного разу випадкові живі дроїди атакують один одного.
    Після кожного раунду команди міняються місцями */
    @Override
    public void start() {
        logger.log("Team battle start: ");
        Random random = new Random();

        /* Поки обидві команди мають живих дроїдів — бій триває */
        while (hasAlive(team1) && hasAlive(team2)) {
            Droid attacker = getRandomAlive(team1, random);
            Droid defender = getRandomAlive(team2, random);

            /* Якщо хтось не залишився живим — кінець бою */
            if (attacker == null || defender == null) break;

            logger.log("\n" + attacker.getName() + " attacks " + defender.getName());
            arena.applyEffect(attacker, defender);
            attacker.attack(defender);

            if (defender.isDestroyed()) {
                logger.log(defender.getName() + " is destroyed!");
            }

            /* Зміна сторін — команди міняються місцями */
            List<Droid> temp = team1;
            team1 = team2;
            team2 = temp;
        }

        /* Визначення переможця */
        logger.log("\nWinner: " + (hasAlive(team1) ? "Team 1" : "Team 2"));
    }
}
