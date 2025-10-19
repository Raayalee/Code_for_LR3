package arenas;

import droids.Droid;

/* Арена "База з низькою гравітацією".
Через низьку силу тяжіння удари стають потужнішими —
шкода від атак збільшується на 50% */
public class LowGravityArena extends Arena {

    public LowGravityArena() {
        super("Low Gravity Base", "Attacks hit harder — damage +50%");
    }

    /* Збільшує силу атаки (damage) дроїда в 1.5 раза */
    @Override
    public void applyEffect(Droid attacker, Droid defender) {
        attacker.setDamage(attacker.getDamage() * 2);
    }
}
