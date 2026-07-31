package com.airtribe.learntrack.util;

public class InputValidator {

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        return !isNullOrEmpty(email) && email.contains("@") && email.contains(".");
    }

    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }
}