package com.airtribe.learntrack.util;

public final class InputValidator {

    private InputValidator() {
        // Prevent instantiation
    }

    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidEmail(String email) {
        if (isNullOrEmpty(email)) {
            return false;
        }
        String trimmed = email.trim();

        int atIndex = trimmed.indexOf('@');
        if (atIndex <= 0 || atIndex != trimmed.lastIndexOf('@')) {
            return false;
        }

        String domain = trimmed.substring(atIndex + 1);
        if (domain.isEmpty() || !domain.contains(".")) {
            return false;
        }

        if (domain.startsWith(".") || domain.endsWith(".")) {
            return false;
        }

        return true;
    }

    public static boolean isPositiveNumber(int number) {
        return number > 0;
    }
}