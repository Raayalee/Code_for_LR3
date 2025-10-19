package droids;

/* Droideka має шанс на дабл-атаку */
public class Droideka extends Droid{
    public Droideka(){
        super("Droideka", 100, 20, 0.75);
    }

    @Override
    public void attack(Droid target) {
        super.attack(target);
        if (Math.random() < 0.25){ /* 25% шанс на ще один удар */
            System.out.println(name + " performs a double attack!");
            super.attack(target);
        }
    }
}
