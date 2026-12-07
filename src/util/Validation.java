package util;

public class Validation {

    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }
}