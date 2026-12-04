package ru.sfedu.passgen;

import org.apache.commons.lang3.RandomStringUtils;

public final class PasswordGenerator {
    private PasswordGenerator() { }

    static String alphabet(boolean digits, boolean symbols) {
        String letters = "abcdefghijkmnopqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ";
        return letters + (digits ? "23456789" : "") + (symbols ? "!@#$%&*" : "");
    }

    static String generate(PasswordOptions options) {
        return RandomStringUtils.secure().next(
                options.length(), alphabet(options.digits(), options.symbols()));
    }
}
