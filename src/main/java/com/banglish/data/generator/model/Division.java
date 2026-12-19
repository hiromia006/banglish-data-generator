package com.banglish.data.generator.model;

import java.text.Normalizer;

/**
 * Represents the eight administrative divisions of Bangladesh.
 */
public enum Division {
    DHAKA("Dhaka", "ঢাকা"),
    CHATTOGRAM("Chattogram", "চট্টগ্রাম"),
    RAJSHAHI("Rajshahi", "রাজশাহী"),
    KHULNA("Khulna", "খুলনা"),
    BARISHAL("Barishal", "বরিশাল"),
    SYLHET("Sylhet", "সিলেট"),
    RANGPUR("Rangpur", "রংপুর"),
    MYMENSINGH("Mymensingh", "ময়মনসিংহ");

    private final String displayName;
    private final String banglaName;

    Division(String displayName, String banglaName) {
        this.displayName = displayName;
        this.banglaName = banglaName;
    }

    /**
     * Gets the official English display name of the division.
     *
     * @return the division name
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Gets the official Bengali Unicode name of the division.
     *
     * @return the division name in Bangla script
     */
    public String getBanglaName() {
        return banglaName;
    }

    /**
     * Finds a Division enum from an English or Bengali string name (case-insensitive for English).
     *
     * @param name the division name to find
     * @return the matching Division
     * @throws IllegalArgumentException if no division matches the input
     */
    public static Division fromString(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Division name must not be null or blank");
        }
        String cleaned = Normalizer.normalize(name.trim(), Normalizer.Form.NFC);
        for (Division div : values()) {
            if (div.displayName.equalsIgnoreCase(cleaned)
                    || div.banglaName.equals(cleaned)
                    || div.name().equalsIgnoreCase(cleaned)) {
                return div;
            }
        }
        // Also handle legacy/alternative spellings (e.g. Chittagong for Chattogram)
        if (cleaned.equalsIgnoreCase("Chittagong") || cleaned.equals("বরিশাল") || cleaned.equalsIgnoreCase("Barisal")) {
            return cleaned.equalsIgnoreCase("Chittagong") ? CHATTOGRAM : BARISHAL;
        }
        throw new IllegalArgumentException("Unknown Bangladesh division: " + name);
    }
}
