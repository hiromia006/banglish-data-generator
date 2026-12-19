package com.banglish.data.generator;

import com.banglish.data.generator.model.CitizenIdentification;
import com.banglish.data.generator.model.Language;
import com.banglish.data.generator.model.UserProfile;

import java.util.List;

/**
 * Public contract for the Banglish Data Generator library.
 * <p>
 * Provides synthetic Banglish text (Roman characters phonetically representing spoken Bengali),
 * direct Bengali Unicode script (বাংলা), and verified Bangladesh-specific test data
 * (names, mobile phone numbers, postal codes, locations, and citizen identification numbers)
 * for software quality assurance, database seeding, automated testing, and development.
 *
 * <p><strong>Disclaimer:</strong> All generated text, names, and contact details are purely synthetic
 * mock data intended exclusively for testing and simulation. Generated phone numbers may coincide with
 * actual subscriber numbers in real life; never use generated numbers to call or send messages to real persons.</p>
 */
public interface Banglish {

    // =========================================================================
    // 0. Language / Script Mode
    // =========================================================================

    /**
     * Returns the active output language mode ({@link Language#BANGLISH} or {@link Language#BANGLA}).
     *
     * @return the configured language mode
     */
    Language getLanguage();

    /**
     * Returns a {@link Banglish} view configured for Romanized Banglish / English ({@link Language#BANGLISH})
     * sharing the underlying random source.
     *
     * @return a Banglish-mode generator view
     */
    Banglish banglish();

    /**
     * Returns a {@link Banglish} view configured for direct Bengali Unicode script ({@link Language#BANGLA})
     * sharing the underlying random source.
     *
     * @return a Bangla-mode generator view
     */
    Banglish bangla();

    /**
     * Returns a {@link Banglish} view configured for the specified {@link Language} mode
     * sharing the underlying random source.
     *
     * @param language target language mode
     * @return generator view for the requested language
     */
    Banglish withLanguage(Language language);

    // =========================================================================
    // 1. Banglish Text Generation (or Bangla when Language == BANGLA)
    // =========================================================================

    /**
     * Generates a single random word in the active language.
     *
     * @return a Banglish word (lower case) or Bangla word
     */
    String getWord();

    /**
     * Generates a string containing between {@code min} and {@code max} words,
     * separated by a single space.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return a space-separated string of words
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    String getWords(int min, int max);

    /**
     * Generates a single readable sentence with proper punctuation.
     *
     * @return a single sentence
     */
    String getSentence();

    /**
     * Generates between {@code min} and {@code max} sentences, separated by a single space.
     *
     * @param min minimum number of sentences (must be &ge; 0)
     * @param max maximum number of sentences (must be &ge; min)
     * @return a space-separated string of sentences
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    String getSentences(int min, int max);

    /**
     * Generates a single paragraph consisting of multiple sentences.
     *
     * @return a paragraph
     */
    String getParagraph();

    /**
     * Generates between {@code min} and {@code max} paragraphs, separated by double newlines.
     *
     * @param min minimum number of paragraphs (must be &ge; 0)
     * @param max maximum number of paragraphs (must be &ge; min)
     * @return paragraphs separated by double newlines
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    String getParagraphs(int min, int max);

    /**
     * Generates a title consisting of between {@code min} and {@code max} words.
     *
     * @param min minimum number of title words (must be &ge; 0)
     * @param max maximum number of title words (must be &ge; min)
     * @return title string
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    String getTitle(int min, int max);

    // =========================================================================
    // 2. Bangladeshi Name Generation
    // =========================================================================

    /**
     * Generates a full Bangladeshi name (first name and last name, either male or female).
     *
     * @return a full Bangladeshi name
     */
    String getName();

    /**
     * Generates a random Bangladeshi first name (either male or female).
     *
     * @return a first name
     */
    String getFirstName();

    /**
     * Generates a random common Bangladeshi family surname / last name.
     *
     * @return a last name
     */
    String getLastName();

    /**
     * Generates a full male Bangladeshi name (first name and last name).
     *
     * @return a male full name
     */
    String getMaleName();

    /**
     * Generates a full female Bangladeshi name (first name and last name).
     *
     * @return a female full name
     */
    String getFemaleName();

    // =========================================================================
    // 3. Bangladesh Mobile and Phone Generation
    // =========================================================================

    /**
     * Generates an 11-digit Bangladeshi mobile number in standard local format (e.g. {@code 01712345678}).
     * Uses one of the valid operator prefixes (013, 014, 015, 016, 017, 018, 019).
     *
     * @return 11-digit mobile number string
     */
    String getMobileNumber();

    /**
     * Alias for {@link #getMobileNumber()}.
     *
     * @return 11-digit mobile number string
     */
    String getPhone();

    /**
     * Generates an international formatted Bangladeshi mobile number (e.g. {@code +8801712345678}).
     * Format: country code {@code +880} followed by 10 digits starting with {@code 1}. Total 14 characters.
     *
     * @return international formatted phone number
     */
    String getPhoneWithCountryCode();

    /**
     * Generates an 11-digit Bangladeshi mobile number using the specified 3-digit operator prefix.
     *
     * @param operatorPrefix 3-digit prefix such as "017", "018", "019", "013", "014", "015", "016"
     * @return 11-digit mobile number starting with the specified prefix
     * @throws IllegalArgumentException if the prefix is null or not a recognized operator prefix
     */
    String getMobileNumber(String operatorPrefix);

    // =========================================================================
    // 4. Bangladesh Postal-Code Generation
    // =========================================================================

    /**
     * Generates a valid 4-digit postal code randomly selected from verified Bangladesh Post Office data.
     *
     * @return a 4-digit postal code string
     */
    String getZipCode();

    /**
     * Alias for {@link #getZipCode()}.
     *
     * @return a 4-digit postal code string
     */
    String getPostalCode();

    /**
     * Generates a valid 4-digit postal code for the specified Bangladesh district.
     *
     * @param district the name of the district in English or Bangla (e.g., "Dhaka", "ঢাকা")
     * @return a 4-digit postal code associated with the specified district
     * @throws IllegalArgumentException if the district is null, blank, or unrecognized
     */
    String getZipCode(String district);

    // =========================================================================
    // 5. Bangladesh Location Generation
    // =========================================================================

    /**
     * Generates a random prominent city, thana, or locality name in Bangladesh.
     *
     * @return a city or locality name
     */
    String getCity();

    /**
     * Generates a random administrative district name among all 64 districts in Bangladesh.
     *
     * @return a district name (e.g., "Dhaka", "Bogura", "Khulna" or in Bangla mode "ঢাকা")
     */
    String getDistrict();

    /**
     * Generates a random administrative division name among all 8 divisions in Bangladesh.
     *
     * @return a division name
     */
    String getDivision();

    /**
     * Returns the country name ("Bangladesh" or "বাংলাদেশ" in Bangla mode).
     *
     * @return country name
     */
    String getCountry();

    /**
     * Generates a random district belonging to the specified division.
     *
     * @param division the name of the administrative division in English or Bangla
     * @return a district in the specified division
     * @throws IllegalArgumentException if the division is unrecognized
     */
    String getDistrict(String division);

    /**
     * Returns an unmodifiable list of all districts belonging to the specified division.
     *
     * @param division the division name in English or Bangla (e.g., "Dhaka", "সিলেট")
     * @return list of district names
     * @throws IllegalArgumentException if the division is unrecognized
     */
    List<String> getDistrictsByDivision(String division);

    /**
     * Generates a random prominent city or locality belonging to the specified district.
     *
     * @param district the district name in English or Bangla
     * @return a city or locality in that district
     * @throws IllegalArgumentException if the district is unrecognized
     */
    String getCity(String district);

    /**
     * Returns an unmodifiable list of prominent cities or localities belonging to the specified district.
     *
     * @param district the district name in English or Bangla
     * @return list of city names
     * @throws IllegalArgumentException if the district is unrecognized
     */
    List<String> getCitiesByDistrict(String district);

    // =========================================================================
    // 6. Bangladesh Citizen Identification & Document Generation
    // =========================================================================

    /**
     * Generates a standard 17-digit Bangladesh National ID (NID) number
     * (standardized field name: {@code nationalIdNumber}).
     *
     * @return 17-digit National ID number string
     */
    String getNationalIdNumber();

    /**
     * Generates a Bangladesh National ID number with the specified digit length (10, 13, or 17 digits).
     *
     * @param length digit length (10, 13, or 17)
     * @return National ID number string of the specified length
     * @throws IllegalArgumentException if length is not 10, 13, or 17
     */
    String getNationalIdNumber(int length);

    /**
     * Alias for {@link #getNationalIdNumber()} using the legacy field name {@code nationalVoterNo}.
     *
     * @return 17-digit National ID number string
     */
    String getNationalVoterNo();

    /**
     * Alias for {@link #getNationalIdNumber(int)} using the legacy field name {@code nationalVoterNo}.
     *
     * @param length digit length (10, 13, or 17)
     * @return National ID number string
     */
    String getNationalVoterNo(int length);

    /**
     * Generates a standard 17-digit Bangladesh Birth Registration Number (BRN / Jonmo Nibondhon No)
     * (standardized field name: {@code birthRegistrationNumber}).
     *
     * @return 17-digit birth registration number string
     */
    String getBirthRegistrationNumber();

    /**
     * Alias for {@link #getBirthRegistrationNumber()} using the legacy field name {@code JonmnibondonNo}.
     *
     * @return 17-digit birth registration number string
     */
    String getJonmnibondonNo();

    /**
     * Generates a 10-digit Bangladesh Smart NID Card Number
     * (standardized field name: {@code smartCardNumber}).
     *
     * @return 10-digit Smart NID card number string
     */
    String getSmartCardNumber();

    /**
     * Alias for {@link #getSmartCardNumber()} using the legacy field name {@code smartCardNo}.
     *
     * @return 10-digit Smart NID card number string
     */
    String getSmartCardNo();

    /**
     * Generates a 9-character Bangladesh Passport Number (Machine Readable Passport or e-Passport)
     * (standardized field name: {@code passportNumber}).
     *
     * @return 9-character passport number string
     */
    String getPassportNumber();

    /**
     * Generates a 9-character Bangladesh Passport Number with the specified series character.
     *
     * @param series series letter (e.g. 'A', 'B', 'E', 'P', 'D')
     * @return 9-character passport number string
     * @throws IllegalArgumentException if series is not an alphabetic letter
     */
    String getPassportNumber(char series);

    /**
     * Generates a 9-character Bangladesh Passport Number with the specified series prefix.
     *
     * @param series single-character series string (e.g. "A", "B", "E")
     * @return 9-character passport number string
     * @throws IllegalArgumentException if series is null, blank, or not a single alphabetic letter
     */
    String getPassportNumber(String series);

    /**
     * Alias for {@link #getPassportNumber()} using the legacy field name {@code passordNo}.
     *
     * @return 9-character passport number string
     */
    String getPassordNo();

    /**
     * Generates a standard BRTA Driving Licence Number
     * (standardized field name: {@code drivingLicenseNumber}).
     *
     * @return 9-character BRTA driving licence number string (2-letter circle code + 7 digits)
     */
    String getDrivingLicenseNumber();

    /**
     * Generates a standard BRTA Driving Licence Number for the specified 2-letter circle code.
     *
     * @param circleCode 2-letter BRTA circle code (e.g. "DK", "CT", "SY")
     * @return 9-character BRTA driving licence number string
     * @throws IllegalArgumentException if circleCode is null or not a 2-letter alphabetic string
     */
    String getDrivingLicenseNumber(String circleCode);

    /**
     * Alias for {@link #getDrivingLicenseNumber()} using the legacy field name {@code driving lincenceId}.
     *
     * @return 9-character BRTA driving licence number string
     */
    String getDrivingLincenceId();

    /**
     * Alias for {@link #getDrivingLicenseNumber()}.
     *
     * @return 9-character BRTA driving licence number string
     */
    String getDrivingLicenseId();

    /**
     * Generates a standard 12-digit Bangladesh Electronic Taxpayer Identification Number (e-TIN)
     * conforming to the National Board of Revenue (NBR) format ({@code ^[1-9][0-9]{11}$}).
     *
     * @return 12-digit e-TIN string
     */
    String getTinNumber();

    /**
     * Alias for {@link #getTinNumber()}.
     *
     * @return 12-digit e-TIN string
     */
    String getETinNumber();

    /**
     * Generates a standard Bangladesh Business Identification Number (BIN / e-BIN)
     * issued for businesses by the National Board of Revenue (NBR) in {@code XXXXXXXXX-XXXX} format
     * (14 characters total, matching {@code ^[1-9][0-9]{8}-[0-9]{4}$}).
     *
     * @return formatted Business Identification Number string (e.g., {@code 754455142-7678})
     */
    String getBinNumber();

    /**
     * Descriptive alias for {@link #getBinNumber()} (Business Identification Number).
     *
     * @return formatted Business Identification Number string ({@code XXXXXXXXX-XXXX})
     */
    String getBusinessIdentificationNumber();

    /**
     * Alias for {@link #getBinNumber()}.
     *
     * @return formatted e-BIN string ({@code XXXXXXXXX-XXXX})
     */
    String getEBinNumber();

    /**
     * Generates a complete {@link CitizenIdentification} record with all standardized
     * identification and document numbers.
     *
     * @return citizen identification record
     */
    CitizenIdentification getCitizenIdentification();

    /**
     * Convenient alias for {@link #getCitizenIdentification()}.
     *
     * @return citizen identification record
     */
    CitizenIdentification getIdentification();

    // =========================================================================
    // 7. Direct Bangla (বাংলা) Generation Methods
    // =========================================================================

    /**
     * Generates a single random Bangla word in Bengali Unicode script.
     *
     * @return a Bangla word
     */
    String getBanglaWord();

    /**
     * Generates between {@code min} and {@code max} Bangla words separated by a single space.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return space-separated Bangla words
     */
    String getBanglaWords(int min, int max);

    /**
     * Generates a single Bangla sentence ending with Bengali punctuation ({@code ।} or {@code ?}).
     *
     * @return a Bangla sentence
     */
    String getBanglaSentence();

    /**
     * Generates between {@code min} and {@code max} Bangla sentences separated by a single space.
     *
     * @param min minimum number of sentences (must be &ge; 0)
     * @param max maximum number of sentences (must be &ge; min)
     * @return space-separated Bangla sentences
     */
    String getBanglaSentences(int min, int max);

    /**
     * Generates a single paragraph consisting of 3 to 6 Bangla sentences.
     *
     * @return a Bangla paragraph
     */
    String getBanglaParagraph();

    /**
     * Generates between {@code min} and {@code max} Bangla paragraphs separated by double newlines.
     *
     * @param min minimum number of paragraphs (must be &ge; 0)
     * @param max maximum number of paragraphs (must be &ge; min)
     * @return Bangla paragraphs separated by {@code \n\n}
     */
    String getBanglaParagraphs(int min, int max);

    /**
     * Generates a Bangla title consisting of between {@code min} and {@code max} words.
     *
     * @param min minimum number of words (must be &ge; 0)
     * @param max maximum number of words (must be &ge; min)
     * @return Bangla title string
     */
    String getBanglaTitle(int min, int max);

    /**
     * Generates a full Bangladeshi name in Bengali script (either male or female).
     *
     * @return a Bangla full name
     */
    String getBanglaName();

    /**
     * Generates a random Bangladeshi first name in Bengali script (either male or female).
     *
     * @return a Bangla first name
     */
    String getBanglaFirstName();

    /**
     * Generates a random Bangladeshi family surname / last name in Bengali script.
     *
     * @return a Bangla last name
     */
    String getBanglaLastName();

    /**
     * Generates a full male Bangladeshi name in Bengali script.
     *
     * @return a Bangla male full name
     */
    String getBanglaMaleName();

    /**
     * Generates a full female Bangladeshi name in Bengali script.
     *
     * @return a Bangla female full name
     */
    String getBanglaFemaleName();

    /**
     * Generates an 11-digit Bangladeshi mobile number in Bengali Unicode digits (e.g. {@code ০১৭১২৩৪৫৬৭৮}).
     *
     * @return 11-digit Bangla mobile number string
     */
    String getBanglaMobileNumber();

    /**
     * Alias for {@link #getBanglaMobileNumber()}.
     *
     * @return 11-digit Bangla mobile number string
     */
    String getBanglaPhone();

    /**
     * Generates an international Bangladeshi mobile number in Bengali Unicode digits (e.g. {@code +৮৮০১৭১২৩৪৫৬৭৮}).
     *
     * @return international phone number with Bangla digits
     */
    String getBanglaPhoneWithCountryCode();

    /**
     * Generates an 11-digit Bangladeshi mobile number in Bengali Unicode digits for the given operator prefix.
     *
     * @param operatorPrefix 3-digit prefix in ASCII (e.g. {@code "017"}) or Bangla (e.g. {@code "০১৭"})
     * @return 11-digit Bangla mobile number string
     */
    String getBanglaMobileNumber(String operatorPrefix);

    /**
     * Generates a verified 4-digit postal code in Bengali Unicode digits (e.g. {@code ১২০৫}).
     *
     * @return 4-digit Bangla postal code string
     */
    String getBanglaZipCode();

    /**
     * Alias for {@link #getBanglaZipCode()}.
     *
     * @return 4-digit Bangla postal code string
     */
    String getBanglaPostalCode();

    /**
     * Generates a verified 4-digit postal code in Bengali Unicode digits for the specified district.
     *
     * @param district district name in English or Bangla
     * @return 4-digit Bangla postal code string
     */
    String getBanglaZipCode(String district);

    /**
     * Generates a random prominent city or locality name in Bangladesh in Bengali script.
     *
     * @return a Bangla city or locality name
     */
    String getBanglaCity();

    /**
     * Generates a random administrative district name in Bengali script among all 64 districts.
     *
     * @return a Bangla district name
     */
    String getBanglaDistrict();

    /**
     * Generates a random administrative division name in Bengali script among all 8 divisions.
     *
     * @return a Bangla division name
     */
    String getBanglaDivision();

    /**
     * Returns the country name in Bengali script: {@code "বাংলাদেশ"}.
     *
     * @return "বাংলাদেশ"
     */
    String getBanglaCountry();

    /**
     * Generates a random Bangla district name belonging to the specified division.
     *
     * @param division division name in English or Bangla
     * @return a Bangla district name
     */
    String getBanglaDistrict(String division);

    /**
     * Returns an unmodifiable list of Bangla district names belonging to the specified division.
     *
     * @param division division name in English or Bangla
     * @return list of Bangla district names
     */
    List<String> getBanglaDistrictsByDivision(String division);

    /**
     * Generates a random Bangla city or locality belonging to the specified district.
     *
     * @param district district name in English or Bangla
     * @return a Bangla city or locality name
     */
    String getBanglaCity(String district);

    /**
     * Returns an unmodifiable list of Bangla cities or localities belonging to the specified district.
     *
     * @param district district name in English or Bangla
     * @return list of Bangla city names
     */
    List<String> getBanglaCitiesByDistrict(String district);

    /**
     * Generates a standard 17-digit Bangladesh National ID (NID) number in Bengali Unicode digits.
     *
     * @return 17-digit Bangla NID string
     */
    String getBanglaNationalIdNumber();

    /**
     * Generates a Bangladesh National ID number in Bengali Unicode digits with length 10, 13, or 17.
     *
     * @param length digit length (10, 13, or 17)
     * @return Bangla NID string
     */
    String getBanglaNationalIdNumber(int length);

    /**
     * Generates a standard 17-digit Bangladesh Birth Registration Number in Bengali Unicode digits.
     *
     * @return 17-digit Bangla BRN string
     */
    String getBanglaBirthRegistrationNumber();

    /**
     * Generates a standard 10-digit Smart NID Card Number in Bengali Unicode digits.
     *
     * @return 10-digit Bangla Smart NID string
     */
    String getBanglaSmartCardNumber();

    // =========================================================================
    // 8. Extended Form Input Fields (Banglish/English & Direct Bangla)
    // =========================================================================

    String getStreetAddress();
    String getStreetAddress(String district);
    String getFullAddress();
    String getFullAddress(String district);
    String getBanglaStreetAddress();
    String getBanglaStreetAddress(String district);
    String getBanglaFullAddress();
    String getBanglaFullAddress(String district);

    String getEmail();
    String getUsername();
    String getFatherName();
    String getMotherName();
    String getGender();
    String getBloodGroup();
    String getDateOfBirth();
    String getMaritalStatus();
    String getReligion();
    String getNationality();
    String getOccupation();
    String getEducationLevel();
    String getCompanyName();

    String getBanglaFatherName();
    String getBanglaMotherName();
    String getBanglaGender();
    String getBanglaBloodGroup();
    String getBanglaDateOfBirth();
    String getBanglaMaritalStatus();
    String getBanglaReligion();
    String getBanglaNationality();
    String getBanglaOccupation();
    String getBanglaEducationLevel();
    String getBanglaCompanyName();

    String getBanglaTinNumber();
    String getBankName();
    String getBanglaBankName();
    String getBankAccountNumber();
    String getBanglaBankAccountNumber();
    String getMfsProvider();
    String getBanglaMfsProvider();
    String getTakaAmount();
    String getTakaAmount(int min, int max);
    String getBanglaTakaAmount();
    String getBanglaTakaAmount(int min, int max);
    String getVehicleNumber();
    String getBanglaVehicleNumber();

    /**
     * Generates a complete, internally consistent {@link UserProfile} in the active language mode.
     *
     * @return synthetic user profile record
     */
    UserProfile getUserProfile();

    /**
     * Generates a complete, internally consistent {@link UserProfile} in Romanized Banglish / English.
     *
     * @return synthetic Banglish/English user profile record
     */
    UserProfile getBanglishUserProfile();

    /**
     * Generates a complete, internally consistent {@link UserProfile} in Bengali Unicode script (বাংলা).
     *
     * @return synthetic Bangla user profile record
     */
    UserProfile getBanglaUserProfile();
}
