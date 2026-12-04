package ru.sfedu.passgen;

public record PasswordOptions(int length, boolean digits, boolean symbols) {
    public PasswordOptions {
        if (length < 1) {
            throw new IllegalArgumentException("Длина должна быть положительной");
        }
    }

    static PasswordOptions parse(String... args) {
        int length = 12;
        boolean digits = false;
        boolean symbols = false;
        for (int i = 0; i < args.length; i++) {
            switch (args[i]) {
                case "--length" -> {
                    if (++i == args.length) {
                        throw new IllegalArgumentException("После --length укажите число");
                    }
                    try {
                        length = Integer.parseInt(args[i]);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Некорректная длина: " + args[i]);
                    }
                }
                case "--digits" -> digits = true;
                case "--symbols" -> symbols = true;
                default -> throw new IllegalArgumentException("Неизвестный аргумент: " + args[i]);
            }
        }
        return new PasswordOptions(length, digits, symbols);
    }
}
