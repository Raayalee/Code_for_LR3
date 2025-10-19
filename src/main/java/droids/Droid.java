package droids;

/* Базовий клас для всіх дроїдів (батьківський клас) */
public class Droid {
    /* Статичний лічильник для автоматичної видачі унікальних ID */
    protected static int counter = 1;

    /* Унікальні характеристики кожного дроїда */
    protected int id;
    protected String name;
    protected int health;
    protected int maxHealth;
    protected int damage;
    protected double accuracy;

    /* Конструктор, який створює нового дроїда з переданими параметрами */
    public Droid(String name, int health, int damage, double accuracy){
        this.id = counter++;
        this.name = name + " #" + id;
        this.health = health;
        this.maxHealth = health;
        this.damage = damage;
        this.accuracy = accuracy;
    }

    /* Метод атаки тобто дроїд намагається вдарити ціль */
    public void attack(Droid target){
        if (Math.random() <= accuracy){
            target.health -= damage;
            if (target.health < 0)
                target.health = 0;
            System.out.println(name + " hits " + target.name + " for " + damage + " damage (" + target.health + " HP left)");
        } else {
            System.out.println(name + " missed the attack on " + target.name + "!");
        }
    }

    /* Перевіряє, чи дроїд знищений (HP <= 0) */
    public boolean isDestroyed(){
        return health <= 0;
    }

    /* Відновлює повне здоров’я (перед новим боєм) */
    public void restoreHealth() {
        this.health = this.maxHealth;
    }

    /* Текстове представлення дроїда (для виводу списку, наприклад) */
    public String toString(){
        return "\n name of droid: " + getName() +
                " | HP: " + getHealth() +
                " | DMG: " + getDamage() +
                " | ACC(0-1): " + getAccuracy();
    }

    /* Гетери */
    public String getName() {
        return name;
    }
    public int getHealth() {
        return health;
    }
    public int getDamage() {
        return damage;
    }
    public double getAccuracy() {
        return accuracy;
    }

    /* Сетери */
    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }

}
