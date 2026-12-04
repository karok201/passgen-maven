package ru.sfedu.passgen;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PasswordGeneratorTest {
    private static final String LETTERS = "abcdefghijkmnopqrstuvwxyzABCDEFGHJKLMNPQRSTUVWXYZ";

    @Test
    void defaultPasswordUsesTwelveLetters() {
        assertEquals(new PasswordOptions(12, false, false), PasswordOptions.parse());
    }

    @Test
    void parsesLengthAndFlagsInAnyOrder() {
        assertEquals(new PasswordOptions(16, true, false),
                PasswordOptions.parse("--length", "16", "--digits"));
        assertEquals(new PasswordOptions(24, true, true),
                PasswordOptions.parse("--symbols", "--length", "24", "--digits"));
    }

    @ParameterizedTest
    @CsvSource({"false,false", "true,false", "false,true", "true,true"})
    void usesOnlyTheSelectedAlphabet(boolean digits, boolean symbols) {
        String allowed = LETTERS + (digits ? "23456789" : "") + (symbols ? "!@#$%&*" : "");
        assertEquals(allowed, PasswordGenerator.alphabet(digits, symbols));
        String password = PasswordGenerator.generate(new PasswordOptions(16, digits, symbols));
        assertEquals(16, password.length());
        assertTrue(password.chars().allMatch(c -> allowed.indexOf(c) >= 0));
    }

    @Test
    void acceptsLengthOne() {
        assertEquals(1, PasswordGenerator.generate(PasswordOptions.parse("--length", "1")).length());
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "-1", "abc", "2147483648"})
    void rejectsInvalidLengths(String value) {
        assertThrows(IllegalArgumentException.class, () -> PasswordOptions.parse("--length", value));
    }

    @Test
    void rejectsMissingLengthAndUnknownOption() {
        assertThrows(IllegalArgumentException.class, () -> PasswordOptions.parse("--length"));
        assertThrows(IllegalArgumentException.class, () -> PasswordOptions.parse("--unknown"));
    }
}
