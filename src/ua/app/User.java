package ua.app;

import ua.util.Utils;
import java.util.logging.Level;
import java.util.logging.Logger; // НОВИЙ ІМПОРТ

// Record з ЛР 2
public record User(String internalId, String firstName, String lastName, String email) {

    private static final Logger LOGGER = Logger.getLogger(User.class.getName()); // НОВЕ ПОЛЕ

    // Компактний конструктор для валідації
    public User {
        if (internalId == null || internalId.trim().isEmpty()) {
            throw new IllegalArgumentException("Internal ID не може бути порожнім.");
        }
        if (firstName == null || firstName.trim().isEmpty()) {
            throw new IllegalArgumentException("Ім'я не може бути порожнім.");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Некоректний формат email.");
        }

        // Нормалізація
        firstName = Utils.formatName(firstName);
        lastName = Utils.formatName(lastName);

        LOGGER.log(Level.INFO, "Створено User: {0}", firstName); // НОВЕ ЛОГУВАННЯ
    }
}