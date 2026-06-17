package com.bajaj.bfhl.util;

/**
 * Utility class for classifying input data elements.
 * Provides O(1) classification for each element.
 */
public final class DataClassifier {

    private DataClassifier() {
        // Utility class - prevent instantiation
    }

    /**
     * Checks if the string is a valid number (integer or decimal, positive or negative).
     * Examples: "10", "-10", "25.5", "-100.75"
     */
    public static boolean isNumber(String value) {
        try {
            Double.parseDouble(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Checks if the string contains only alphabetic characters.
     * Examples: "A", "ABC", "xyz"
     */
    public static boolean isAlphabetic(String value) {
        for (int i = 0; i < value.length(); i++) {
            if (!Character.isLetter(value.charAt(i))) {
                return false;
            }
        }
        return !value.isEmpty();
    }

    /**
     * Checks if the string contains only special characters (no letters or digits).
     * Examples: "$", "#", "@", "&"
     */
    public static boolean isSpecialCharacter(String value) {
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return !value.isEmpty();
    }
}
