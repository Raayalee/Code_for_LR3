package arenas;

import droids.Droid;

/* Арена "Піщана буря на Татуїні".
Через погану видимість точність атак знижується на 20% */
public class SandstormArena extends Arena {

    /* Конструктор задає назву та опис арени */
    public SandstormArena() {
        super("Tatooine Sandstorm", "Visibility reduced — accuracy -20%");
    }

    /* Зменшує точність атакуючого дроїда на 20% */
    @Override
    public void applyEffect(Droid attacker, Droid defender) {
        attacker.setAccuracy(attacker.getAccuracy() * 0.8);
    }
}
