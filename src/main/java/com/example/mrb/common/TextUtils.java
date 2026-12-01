package com.example.mrb.common;

/** Small text helpers shared by other mrb-* libraries. */
public final class TextUtils {
    private TextUtils() {}

    /** "edwin" -> "Edwin". Null/blank returns "". */
    public static String capitalize(String s) {
        if (s == null || s.isBlank()) return "";
        String t = s.strip();
        return Character.toUpperCase(t.charAt(0)) + t.substring(1).toLowerCase();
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
