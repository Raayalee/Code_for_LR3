package menu;

import arenas.*;
import battles.*;
import droids.*;
import utils.BattleLogger;
import java.util.*;

public class GameMenu {

    /* Список створених дроїдів */
    private List<Droid> droids = new ArrayList<>();

    /* Список доступних арен */
    private List<Arena> arenas = List.of(
            new SandstormArena(),
            new LowGravityArena(),
            new MagneticFieldArena()
    );

    /* Сканер для введення з клавіатури */
    private Scanner sc = new Scanner(System.in);

    /* Основний цикл роботи програми */
    public void start() {
        while (true) {
            System.out.println("\nDROID BATTLE SIMULATOR");
            System.out.println("1. Create droid");
            System.out.println("2. Repair all droids");
            System.out.println("3. Remove a selected droid");
            System.out.println("4. Remove all droids");
            System.out.println("5. Show all droids");
            System.out.println("6. Start 1 vs 1 battle");
            System.out.println("7. Start team vs team battle");
            System.out.println("8. Replay saved battle");
            System.out.println("9. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            /* Виконання дії залежно від вибору користувача */
            switch (choice) {
                case 1 -> createDroid();
                case 2 -> repairAllDroids();
                case 3 -> removeSelectedDroid();
                case 4 -> removeAllDroids();
                case 5 -> showDroids();
                case 6 -> startOneVsOne();
                case 7 -> startTeamBattle();
                case 8 -> replayBattle();
                case 9 -> { System.out.println("Goodbye!"); return; }
                default -> System.out.println("Invalid option!");
            }
        }
    }

    /* Створення нового дроїда */
    private void createDroid() {
        System.out.println("Choose type:");
        System.out.println("1. B1 Battle Droid");
        System.out.println("2. B2 Super Battle Droid");
        System.out.println("3. Droideka");
        System.out.println("4. IG-100 MagnaGuard");

        /* Вибір типу дроїда */
        int type = sc.nextInt();
        Droid d = switch (type) {
            case 1 -> new B1BattleDroid();
            case 2 -> new B2SuperBattleDroid();
            case 3 -> new Droideka();
            case 4 -> new IG100MagnaGuard();
            default -> null;
        };

        /* Додавання створеного дроїда до списку */
        if (d != null) {
            droids.add(d);
            System.out.println("Created: " + d.getName());
        } else {
            System.out.println("Invalid choice!");
        }
    }

    /* Вибір арени випадковий або ручний */
    private Arena chooseArena() {
        System.out.println("\nArena mode:");
        System.out.println("1. Random arena");
        System.out.println("2. Choose manually");
        System.out.print("Choose: ");
        int mode = sc.nextInt();

        /* Випадковий вибір арени */
        if (mode == 1) {
            Arena randomArena = arenas.get(new Random().nextInt(arenas.size()));
            System.out.println("Random arena selected: " + randomArena.getName() +
                    " — " + randomArena.getDescription());
            return randomArena;
        }

        /* Ручний вибір арени */
        System.out.println("\nAvailable arenas:");
        for (int i = 0; i < arenas.size(); i++) {
            System.out.println((i + 1) + ". " + arenas.get(i).getName() +
                    " — " + arenas.get(i).getDescription());
        }
        System.out.print("Select arena: ");
        int index = sc.nextInt() - 1;

        Arena selected = arenas.get(index);
        System.out.println("Selected arena: " + selected.getName() +
                " — " + selected.getDescription());
        return selected;
    }

    /* Показати всіх створених дроїдів */
    private void showDroids() {
        if (droids.isEmpty()) {
            System.out.println("No droids created!");
            return;
        }
        System.out.println("\nLIST OF DROIDS");
        for (int i = 0; i < droids.size(); i++) {
            System.out.println((i + 1) + ". " + droids.get(i));
        }
    }

    /* Почати бій 1 на 1 */
    private void startOneVsOne() {
        if (droids.size() < 2) {
            System.out.println("Not enough droids!");
            return;
        }
        showDroids();
        System.out.print("Choose first droid: ");
        int i1 = sc.nextInt() - 1;
        System.out.print("Choose second droid: ");
        int i2 = sc.nextInt() - 1;

        Arena arena = chooseArena(); /* вибір арени */
        BattleLogger logger = new BattleLogger(); /* логер для запису бою */

        /* Створення та запуск бою */
        OneVsOneBattle battle = new OneVsOneBattle(droids.get(i1), droids.get(i2), arena, logger);
        battle.start();

        /* Збереження результату (опціонально) */
        System.out.print("Save battle? (y/n): ");
        if (sc.next().equalsIgnoreCase("y")) {
            System.out.print("Enter filename: ");
            logger.saveToFile(sc.next());
        }
    }

    /* Почати командний бій 2 на 2 */
    private void startTeamBattle() {
        if (droids.size() < 4) {
            System.out.println("You need at least 4 droids to form teams!");
            return;
        }
        showDroids();
        System.out.println("Choose 2 droids for Team 1:");
        List<Droid> team1 = selectTeam(2);
        System.out.println("Choose 2 droids for Team 2:");
        List<Droid> team2 = selectTeam(2);

        Arena arena = chooseArena();  /* вибір арени */
        BattleLogger logger = new BattleLogger(); /* логер для запису бою */

        /* Створення та запуск бою */
        TeamBattle battle = new TeamBattle(team1, team2, arena, logger);
        battle.start();

        /* Збереження результату (опціонально) */
        System.out.print("Save battle? (y/n): ");
        if (sc.next().equalsIgnoreCase("y")) {
            System.out.print("Enter filename: ");
            logger.saveToFile(sc.next());
        }
    }

    /* Вибір команди */
    private List<Droid> selectTeam(int size) {
        List<Droid> team = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            System.out.print("Select droid #" + (i + 1) + ": ");
            int idx = sc.nextInt() - 1;
            team.add(droids.get(idx));
        }
        return team;
    }

    /* Переграти збережений бій */
    private void replayBattle() {
        System.out.print("Enter filename to replay: ");
        String file = sc.next();
        new BattleLogger().replayFromFile(file);
    }

    /* Відновити здоров’я всіх дроїдів */
    public void repairAllDroids() {
        for (Droid d : droids) {
            d.restoreHealth();
        }
        System.out.println("All droids have been fully repaired!");
    }

    /* Видалити вибраного дроїда */
    private void removeSelectedDroid() {
        if (droids.isEmpty()) {
            System.out.println("No droids to remove!");
            return;
        }

        System.out.println("Select the droid number to remove:");
        for (int i = 0; i < droids.size(); i++) {
            System.out.println((i + 1) + ". " + droids.get(i).getName() +
                    " (HP: " + droids.get(i).getHealth() + ")");
        }

        System.out.print("Enter number: ");
        int index = sc.nextInt();
        sc.nextLine(); /* очищення буфера */

        if (index < 1 || index > droids.size()) {
            System.out.println("Invalid number!");
            return;
        }

        Droid removed = droids.remove(index - 1);
        System.out.println("Removed droid: " + removed.getName());
    }

    /* Видалити всіх дроїдів */
    private void removeAllDroids() {
        droids.clear();
        System.out.println("All droids have been removed!");
    }
}

