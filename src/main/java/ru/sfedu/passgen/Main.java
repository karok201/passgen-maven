package ru.sfedu.passgen;

import java.io.IOException;
import java.util.Objects;
import java.util.Properties;

public final class Main {
    private Main() { }

    public static void main(String[] args) throws IOException {
        Properties app = new Properties();
        try (var in = Main.class.getResourceAsStream("/app.properties")) {
            app.load(Objects.requireNonNull(in, "Отсутствует app.properties"));
        }
        System.out.println("Генератор паролей, версия " + app.getProperty("version"));
        try {
            System.out.println(PasswordGenerator.generate(PasswordOptions.parse(args)));
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Использование: passgen [--length N] [--digits] [--symbols]");
            System.exit(2);
        }
    }
}
