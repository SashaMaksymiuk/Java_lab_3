package ua.app;

import java.util.logging.Level;
import java.util.logging.Logger; // НОВИЙ ІМПОРТ

// Record з ЛР 2
public record Workout(String title, int durationMinutes, Intensity intensity) {

    private static final Logger LOGGER = Logger.getLogger(Workout.class.getName()); // НОВЕ ПОЛЕ

    public Workout {
        if (title == null || title.trim().isEmpty()) {
            LOGGER.log(Level.SEVERE, "Валідація: Назва тренування не може бути порожньою."); // ЗМІНА
            throw new IllegalArgumentException("Назва тренування не може бути порожньою.");
        }
        if (durationMinutes <= 0) {
            LOGGER.log(Level.SEVERE, "Валідація: Тривалість має бути більше 0."); // ЗМІНА
            throw new IllegalArgumentException("Тривалість має бути більше 0.");
        }

        LOGGER.log(Level.INFO, "Створено Workout: {0}", title); // НОВЕ ЛОГУВАННЯ
    }

    // Switch Expression з ЛР 2
    public double calculateCaloriesBurned() {
        double baseCalories = (double) durationMinutes() * 5.0;

        return switch (intensity()) {
            case LOW -> baseCalories * 1.0;
            case MEDIUM -> baseCalories * 1.5;
            case HIGH -> baseCalories * 2.0;
            case EXTREME -> baseCalories * 2.5;
        };
    }
}