package arenas;

import droids.Droid;

/* Арена "Магнітне поле".
На цій арені відбуваються енергетичні збурення,
через які дроїд має 15% шанс пропустити хід */
public class MagneticFieldArena extends Arena {

    public MagneticFieldArena() {
        super("Magnetic Field Zone", "Random energy fluctuations — 15% chance to skip turn");
    }

    /* Із шансом 15% атакуючий дроїд пропускає хід —
    його точність обнуляється (вважається, що він не може атакувати) */
    @Override
    public void applyEffect(Droid attacker, Droid defender) {
        if (Math.random() < 0.15) {
            System.out.println(attacker.getName() +
                    " is disrupted by magnetic field and skips turn!");
            attacker.setAccuracy(0); /* дроїд не може атакувати цього разу */
        }
    }
}
