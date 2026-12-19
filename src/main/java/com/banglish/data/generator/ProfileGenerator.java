package com.banglish.data.generator;

import com.banglish.data.generator.data.BanglaNumerals;
import com.banglish.data.generator.data.ProfileData;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Generator for Bangladeshi personal, contact, demographic, educational, and professional
 * form input fields in both English/Banglish and Bengali Unicode script (বাংলা).
 */
public class ProfileGenerator {

    private static final DateTimeFormatter BANGLA_DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private final Random random;
    private final NameGenerator nameGenerator;

    /**
     * Constructs a ProfileGenerator with a specific random number generator.
     *
     * @param random random source
     */
    public ProfileGenerator(Random random) {
        this.random = Objects.requireNonNull(random, "Random generator must not be null");
        this.nameGenerator = new NameGenerator(random);
    }

    // =========================================================================
    // Digital Identity (Email & Username)
    // =========================================================================

    /**
     * Generates a synthetic email address based on Bangladeshi names (e.g. {@code tanvir.ahmed42@gmail.com}).
     *
     * @return synthetic email address
     */
    public String getEmail() {
        String first = sanitizeAscii(nameGenerator.getFirstName());
        String last = sanitizeAscii(nameGenerator.getLastName());
        int suffix;
        String domain;
        synchronized (random) {
            suffix = 10 + random.nextInt(90);
            domain = ProfileData.EMAIL_DOMAINS.get(random.nextInt(ProfileData.EMAIL_DOMAINS.size()));
        }
        return first + "." + last + suffix + "@" + domain;
    }

    /**
     * Generates a synthetic username based on Bangladeshi names (e.g. {@code tanvir_ahmed42}).
     *
     * @return synthetic username
     */
    public String getUsername() {
        String first = sanitizeAscii(nameGenerator.getFirstName());
        String last = sanitizeAscii(nameGenerator.getLastName());
        int suffix;
        synchronized (random) {
            suffix = 10 + random.nextInt(990);
        }
        return first + "_" + last + suffix;
    }

    // =========================================================================
    // Family & Demographic Fields
    // =========================================================================

    public String getFatherName() {
        return nameGenerator.getMaleName();
    }

    public String getBanglaFatherName() {
        return nameGenerator.getBanglaMaleName();
    }

    public String getMotherName() {
        return nameGenerator.getFemaleName();
    }

    public String getBanglaMotherName() {
        return nameGenerator.getBanglaFemaleName();
    }

    public String getGender() {
        return pickRandom(ProfileData.GENDERS);
    }

    public String getBanglaGender() {
        return pickRandom(ProfileData.BANGLA_GENDERS);
    }

    public String getBloodGroup() {
        return pickRandom(ProfileData.BLOOD_GROUPS);
    }

    public String getBanglaBloodGroup() {
        return pickRandom(ProfileData.BANGLA_BLOOD_GROUPS);
    }

    /**
     * Generates a synthetic adult date of birth in ISO-8601 format ({@code yyyy-MM-dd}).
     *
     * @return date of birth string (e.g. {@code "1995-07-18"})
     */
    public String getDateOfBirth() {
        return randomBirthDate().toString();
    }

    /**
     * Generates a synthetic adult date of birth in Bengali Unicode digits ({@code dd-MM-yyyy}).
     *
     * @return Bangla date of birth string (e.g. {@code "১৮-০৭-১৯৯৫"})
     */
    public String getBanglaDateOfBirth() {
        return BanglaNumerals.toBanglaDigits(randomBirthDate().format(BANGLA_DATE_FORMAT));
    }

    public String getMaritalStatus() {
        return pickRandom(ProfileData.MARITAL_STATUSES);
    }

    public String getBanglaMaritalStatus() {
        return pickRandom(ProfileData.BANGLA_MARITAL_STATUSES);
    }

    public String getReligion() {
        return pickRandom(ProfileData.RELIGIONS);
    }

    public String getBanglaReligion() {
        return pickRandom(ProfileData.BANGLA_RELIGIONS);
    }

    public String getNationality() {
        return ProfileData.NATIONALITY;
    }

    public String getBanglaNationality() {
        return ProfileData.BANGLA_NATIONALITY;
    }

    // =========================================================================
    // Professional & Educational Fields
    // =========================================================================

    public String getOccupation() {
        return pickRandom(ProfileData.OCCUPATIONS);
    }

    public String getBanglaOccupation() {
        return pickRandom(ProfileData.BANGLA_OCCUPATIONS);
    }

    public String getEducationLevel() {
        return pickRandom(ProfileData.EDUCATION_LEVELS);
    }

    public String getBanglaEducationLevel() {
        return pickRandom(ProfileData.BANGLA_EDUCATION_LEVELS);
    }

    public String getCompanyName() {
        return pickRandom(ProfileData.COMPANY_NAMES);
    }

    public String getBanglaCompanyName() {
        return pickRandom(ProfileData.BANGLA_COMPANY_NAMES);
    }

    // =========================================================================
    // Helpers
    // =========================================================================

    private LocalDate randomBirthDate() {
        int year;
        int dayOfYear;
        synchronized (random) {
            year = 1961 + random.nextInt(47); // 1961 to 2007
            dayOfYear = 1 + random.nextInt(365);
        }
        return LocalDate.ofYearDay(year, dayOfYear);
    }

    private String sanitizeAscii(String name) {
        return name.toLowerCase().replaceAll("[^a-z]", "");
    }

    private String pickRandom(List<String> items) {
        int index;
        synchronized (random) {
            index = random.nextInt(items.size());
        }
        return items.get(index);
    }
}
