package battles;

import droids.Droid;
import java.util.ArrayList;
import java.util.List;

/* Абстрактний клас, що є основою для всіх типів боїв.
Містить базові методи для логування бою та перевірки стану дроїдів. */
public abstract class Battle {

    /* Список для збереження журналу (логу) подій бою */
    private List<String> battleLog = new ArrayList<>();

    /* Абстрактний метод, який реалізують усі конкретні типи боїв */
    public abstract void start();

    /* Додає повідомлення до логу та виводить його на екран */
    private void log(String message){
        System.out.println(message);
        battleLog.add(message);
    }

    /* Повертає журнал бою */
    public List<String> getBattleLog(){
        return battleLog;
    }

    /* Перевіряє, чи дроїд не знищений */
    private boolean isAlive(Droid droid){
        return !droid.isDestroyed();
    }

}
