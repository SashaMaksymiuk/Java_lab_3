package ua;

import ua.service.DataFileProcessor;
import ua.test.WorkoutTest;
import ua.app.User;
import ua.app.Plan;
import ua.app.Workout; // Для setupTestDataFile
import ua.app.Intensity;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.List;

public class Main {

    // Ініціалізація логера для Main
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    private static final String TEST_FILE_PATH = "workout_data.csv";

    public static void main(String[] args) {

        // 1. Створення файлу з тестовими даними (демонстрація IOException)
        setupTestDataFile();

        // 2. Запуск базових тестів
        WorkoutTest.runTests();

        // 3. Створення об'єкта User та Plan для демонстрації логування
        try {
            User user1 = new User("ID007", "James", "Bond", "007@mi6.gov");
            Workout w1 = new Workout("Пробіжка", 30, Intensity.MEDIUM);
            Plan p1 = new Plan(user1, w1);
            System.out.println("Створено об'єкт Plan: " + p1);
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Помилка при створенні об'єкта User/Plan: " + e.getMessage());
        }

        System.out.println("\n--- Обробка файлу та Обробка Виключень ---");
        LOGGER.log(Level.INFO, "Запуск обробки даних з файлу: {0}", TEST_FILE_PATH);

        DataFileProcessor processor = new DataFileProcessor();

        // 4. Зчитування та обробка даних
        List<Workout> workouts = processor.processWorkoutData(TEST_FILE_PATH);

        System.out.println("\n--- Успішно створені об'єкти (після обробки помилок) ---");

        if (workouts.isEmpty()) {
            System.out.println("Список тренувань порожній. Перевірте лог.");
        } else {
            workouts.forEach(w -> {
                System.out.printf("-> %s (%s), %d хв. Калорії: %.0f%n",
                        w.title(),
                        w.intensity().getUkrainianName(),
                        w.durationMinutes(),
                        w.calculateCaloriesBurned());
            });
        }

        LOGGER.log(Level.INFO, "Програма завершила роботу.");
    }

    /**
     * Створює тестовий файл для демонстрації коректних та некоректних даних.
     */
    private static void setupTestDataFile() {
        String data = """
                Біг;30;HIGH
                Плавання;45;MEDIUM
                Стрибки;0;HIGH  // Некоректні дані: duration <= 0
                Розтяжка;20;LOW
                Тай чи;15;VERY_LOW // Некоректні дані: неіснуючий enum (InvalidDataException)
                НЕКОРЕКТНИЙ РЯДОК З ПЕРЕВИЩЕННЯМ ПОЛІВ;10
                """;
        try (java.io.FileWriter fw = new java.io.FileWriter(TEST_FILE_PATH)) {
            fw.write(data);
            LOGGER.log(Level.INFO, "Успішно створено тестовий файл.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Не вдалося створити тестовий файл: {0}", e.getMessage());
        }
    }
}