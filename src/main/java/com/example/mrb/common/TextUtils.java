package com.example.mrb.common;

/** Small text helpers shared by other mrb-* libraries. */
public final class TextUtils {
    private TextUtils() {}

    /**
     * "edwin" -> "Edwin". Every part of a multi-part name is capitalized:
     * "mary-jane" -> "Mary-Jane", "anne marie" -> "Anne Marie", "o'brien" -> "O'Brien".
     * Null/blank returns "".
     */
    public static String capitalize(String s) {
        if (s == null || s.isBlank()) return "";
        String t = s.strip().toLowerCase();
        StringBuilder out = new StringBuilder(t.length());
        boolean startOfPart = true;
        for (char c : t.toCharArray()) {
            out.append(startOfPart ? Character.toUpperCase(c) : c);
            startOfPart = c == ' ' || c == '-' || c == '\'';
        }
        return out.toString();
    }

    /** "hello" -> "HELLO!". Null/blank returns "". */
    public static String shout(String s) {
        if (s == null || s.isBlank()) return "";
        return s.strip().toUpperCase() + "!";
    }

    /** Wraps text in a simple ASCII box. */
    public static String banner(String text) {
        String line = "+" + "-".repeat(text.length() + 2) + "+";
        return line + System.lineSeparator() + "| " + text + " |" + System.lineSeparator() + line;
    }
}
