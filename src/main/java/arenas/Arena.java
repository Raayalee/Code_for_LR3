package arenas;

import droids.Droid;

/* Абстрактний клас Arena — описує бойову арену,
на якій відбувається бій між дроїдами.
Кожна конкретна арена має свої унікальні умови (ефекти),
які впливають на атаку, точність, пошкодження тощо */
public abstract class Arena {

    /* Назва арени (наприклад, "Tatooine Sandstorm") */
    protected String name;

    /* Короткий опис умов бою на цій арені */
    protected String description;

    /*Конструктор ініціалізує назву та опис арени */
    public Arena(String name, String description) {
        this.name = name;
        this.description = description;
    }

    /* Абстрактний метод, який реалізують усі конкретні арени.
    Застосовує ефект арени до атакуючого або захисника */
    public abstract void applyEffect(Droid attacker, Droid defender);

    /* Повертає назву арени */
    public String getName() {
        return name;
    }

    /* Повертає опис арени */
    public String getDescription() {
        return description;
    }
}
