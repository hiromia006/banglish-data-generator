package com.banglish.data.generator.data;

/**
 * Utility for converting between ASCII digits ({@code 0-9}) and Bengali Unicode digits ({@code ০-৯}).
 */
public final class BanglaNumerals {

    private static final char BANGLA_ZERO = '\u09E6'; // '০'

    private BanglaNumerals() {
        // static utility
    }

    /**
     * Converts every ASCII digit ({@code '0'}–{@code '9'}) in {@code input} to its Bengali Unicode
     * equivalent ({@code '০'}–{@code '৯'}). Non-digit characters are preserved unchanged.
     *
     * @param input source string
     * @return string with Bengali digits, or {@code null} if {@code input} is {@code null}
     */
    public static String toBanglaDigits(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        StringBuilder sb = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch >= '0' && ch <= '9') {
                sb.append((char) (BANGLA_ZERO + (ch - '0')));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * Converts every Bengali Unicode digit ({@code '০'}–{@code '৯'}) in {@code input} to its ASCII
     * digit equivalent ({@code '0'}–{@code '9'}). Non-Bengali-digit characters are preserved unchanged.
     *
     * @param input source string
     * @return string with ASCII digits, or {@code null} if {@code input} is {@code null}
     */
    public static String toAsciiDigits(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }
        StringBuilder sb = new StringBuilder(input.length());
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch >= '\u09E6' && ch <= '\u09EF') {
                sb.append((char) ('0' + (ch - BANGLA_ZERO)));
            } else {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}
