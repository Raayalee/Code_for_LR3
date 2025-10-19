package droids;

/* MagnaGuard має критичний удар */
public class IG100MagnaGuard extends Droid {
    public IG100MagnaGuard() {
        super("IG-100 MagnaGuard", 110, 22, 0.9);
    }

    @Override
    public void attack(Droid target) {
        if (Math.random() <= accuracy) {
            boolean critical = Math.random() < 0.2; /* 20% шанс на крит */
            int dmg = critical ? damage * 2 : damage;
            target.health -= dmg;
            if (target.health < 0) target.health = 0;
            System.out.println(name + (critical ? " lands a CRITICAL HIT!" : " attacks.") +
                    " " + target.name + " loses " + dmg + " HP (" + target.health + " HP left)");
        } else {
            System.out.println(name + " missed the attack!");
        }
    }
}
