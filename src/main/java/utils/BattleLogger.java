package utils;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class BattleLogger {

    /* Список, у який записуються усі події бою */
    private List<String> logs = new ArrayList<>();

    /* Метод для додавання повідомлення в лог.
    Одночасно виводить повідомлення у консоль */
    public void log(String message) {
        System.out.println(message);
        logs.add(message);
    }

    /* Збереження усіх записів логів у текстовий файл.
    Файл створюється у вказаній директорії */
    public void saveToFile(String filename){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Загрузки\\Java\\Code_for_LR3\\" + filename))) {

            /* Записуємо кожен рядок із логів у файл */
            for (String line : logs) {
                writer.write(line);
                writer.newLine(); /* перехід на новий рядок */
            }
            System.out.println("Battle saved to file: " + filename);
        }
        catch (IOException e) {

            /* Якщо виникла помилка при записі файлу */
            System.out.println("Error saving battle: " + e.getMessage());
        }
    }

    /* Відтворення бою з файлу.
    Зчитує кожен рядок і показує його у консоль із паузою,
    щоб створити ефект "повторного перегляду" бою */
    public void replayFromFile(String filename) {
        System.out.println("\nReplaying battle from file: " + filename + "\n");
        try (BufferedReader reader = new BufferedReader(new FileReader("D:\\Загрузки\\Java\\Code_for_LR3\\" + filename))) {

            String line;
            /* Зчитуємо рядок за рядком */
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
                try {
                    Thread.sleep(500); /* для ефекту “повтору”, пауза між повідомленнями */
                } catch (InterruptedException ignored) {}
            }
        } catch (IOException e) {

            /* Якщо файл не знайдено або інша помилка вводу/виводу */
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /* Повертає список усіх логів (наприклад, для перегляду або тестів) */
    public List<String> getLogs() {
        return logs;
    }
}
