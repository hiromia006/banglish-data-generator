package com.banglish.data.generator;

import com.banglish.data.generator.data.BanglaNumerals;
import com.banglish.data.generator.data.LocationData;
import com.banglish.data.generator.model.CitizenIdentification;
import com.banglish.data.generator.model.District;
import com.banglish.data.generator.model.Language;
import com.banglish.data.generator.model.UserProfile;

import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Main facade implementation of the {@link Banglish} generator.
 * <p>
 * Provides convenient singleton access, seed-based deterministic generation,
 * language mode switching ({@link Language#BANGLISH} and {@link Language#BANGLA}),
 * and thread-safe operations.
 *
 * <pre>{@code
 * // Banglish (default)
 * Banglish banglish = BanglishGenerator.getInstance();
 * String sentence = banglish.getSentence();
 * String name = banglish.getName();
 *
 * // Direct Bangla (বাংলা)
 * Banglish bangla = BanglishGenerator.getBanglaInstance();
 * String banglaSentence = bangla.getSentence();
 * String banglaName = bangla.getName();
 *
 * // Or call direct Bangla methods from any instance
 * String directBangla = banglish.getBanglaSentence();
 * }</pre>
 */
public class BanglishGenerator implements Banglish {

    private static final Banglish DEFAULT_INSTANCE = new BanglishGenerator(Language.BANGLISH);
    private static final Banglish BANGLA_INSTANCE = new BanglishGenerator(Language.BANGLA);

    private final Language language;
    private final Random random;
    private final TextGenerator textGenerator;
    private final NameGenerator nameGenerator;
    private final PhoneGenerator phoneGenerator;
    private final PostalCodeGenerator postalCodeGenerator;
    private final LocationGenerator locationGenerator;
    private final IdentificationGenerator identificationGenerator;
    private final ProfileGenerator profileGenerator;
    private final FinanceGenerator financeGenerator;

    /**
     * Returns the shared, thread-safe default instance of {@link Banglish} (in {@link Language#BANGLISH} mode).
     *
     * @return the default Banglish instance
     */
    public static Banglish getInstance() {
        return DEFAULT_INSTANCE;
    }

    /**
     * Creates a new deterministic {@link Banglish} instance seeded with the given value
     * (in {@link Language#BANGLISH} mode).
     *
     * @param seed initial seed for reproducibility
     * @return a new deterministic Banglish instance
     */
    public static Banglish getInstance(long seed) {
        return new BanglishGenerator(seed);
    }

    /**
     * Returns the shared, thread-safe singleton instance for the specified {@link Language} mode.
     *
     * @param language target language mode ({@link Language#BANGLISH} or {@link Language#BANGLA})
     * @return shared generator instance for that language
     */
    public static Banglish getInstance(Language language) {
        Objects.requireNonNull(language, "Language must not be null");
        return language == Language.BANGLA ? BANGLA_INSTANCE : DEFAULT_INSTANCE;
    }

    /**
     * Creates a new deterministic {@link Banglish} instance for the specified {@link Language} mode and seed.
     *
     * @param language target language mode
     * @param seed     initial seed for reproducibility
     * @return a new deterministic generator instance
     */
    public static Banglish getInstance(Language language, long seed) {
        return new BanglishGenerator(language, seed);
    }

    /**
     * Creates a new deterministic {@link Banglish} instance configured for Banglish/English
     * ({@link Language#BANGLISH}) with the specified seed.
     *
     * @param seed initial seed for reproducibility
     * @return a new deterministic Banglish-mode instance
     */
    public static Banglish getBanglishInstance(long seed) {
        return new BanglishGenerator(Language.BANGLISH, seed);
    }

    /**
     * Returns the shared, thread-safe instance configured for Romanized Banglish / English ({@link Language#BANGLISH}).
     *
     * @return the default Banglish-mode instance
     */
    public static Banglish getBanglishInstance() {
        return DEFAULT_INSTANCE;
    }

    /**
     * Returns the shared, thread-safe instance configured for direct Bengali Unicode script ({@link Language#BANGLA}).
     *
     * @return the default Bangla-mode instance
     */
    public static Banglish getBanglaInstance() {
        return BANGLA_INSTANCE;
    }

    /**
     * Creates a new deterministic {@link Banglish} instance configured for direct Bengali Unicode script
     * ({@link Language#BANGLA}) with the specified seed.
     *
     * @param seed initial seed for reproducibility
     * @return a new deterministic Bangla-mode instance
     */
    public static Banglish getBanglaInstance(long seed) {
        return new BanglishGenerator(Language.BANGLA, seed);
    }

    /**
     * Constructs a new BanglishGenerator using a default {@link Random} in {@link Language#BANGLISH} mode.
     */
    public BanglishGenerator() {
        this(Language.BANGLISH, new Random());
    }

    /**
     * Constructs a new BanglishGenerator seeded with the specified value in {@link Language#BANGLISH} mode.
     *
     * @param seed random seed
     */
    public BanglishGenerator(long seed) {
        this(Language.BANGLISH, new Random(seed));
    }

    /**
     * Constructs a new BanglishGenerator using the provided {@link Random} instance in {@link Language#BANGLISH} mode.
     *
     * @param random random source
     */
    public BanglishGenerator(Random random) {
        this(Language.BANGLISH, random);
    }

    /**
     * Constructs a new BanglishGenerator for the specified {@link Language} mode.
     *
     * @param language output language mode
     */
    public BanglishGenerator(Language language) {
        this(language, new Random());
    }

    /**
     * Constructs a new BanglishGenerator for the specified {@link Language} mode and random seed.
     *
     * @param language output language mode
     * @param seed     random seed
     */
    public BanglishGenerator(Language language, long seed) {
        this(language, new Random(seed));
    }

    /**
     * Constructs a new BanglishGenerator for the specified {@link Language} mode and {@link Random} instance.
     *
     * @param language output language mode
     * @param random   random source
     */
    public BanglishGenerator(Language language, Random random) {
        this.language = Objects.requireNonNull(language, "Language must not be null");
        this.random = Objects.requireNonNull(random, "Random instance must not be null");
        this.textGenerator = new TextGenerator(random);
        this.nameGenerator = new NameGenerator(random);
        this.phoneGenerator = new PhoneGenerator(random);
        this.postalCodeGenerator = new PostalCodeGenerator(random);
        this.locationGenerator = new LocationGenerator(random);
        this.identificationGenerator = new IdentificationGenerator(random);
        this.profileGenerator = new ProfileGenerator(random);
        this.financeGenerator = new FinanceGenerator(random);
    }

    // =========================================================================
    // Language Mode
    // =========================================================================

    @Override
    public Language getLanguage() {
        return language;
    }

    @Override
    public Banglish banglish() {
        return withLanguage(Language.BANGLISH);
    }

    @Override
    public Banglish bangla() {
        return withLanguage(Language.BANGLA);
    }

    @Override
    public Banglish withLanguage(Language targetLanguage) {
        Objects.requireNonNull(targetLanguage, "Language must not be null");
        if (this.language == targetLanguage) {
            return this;
        }
        return new BanglishGenerator(targetLanguage, this.random);
    }

    private boolean isBanglaMode() {
        return language == Language.BANGLA;
    }

    // =========================================================================
    // Text Generation
    // =========================================================================

    @Override
    public String getWord() {
        return isBanglaMode() ? textGenerator.getBanglaWord() : textGenerator.getWord();
    }

    @Override
    public String getWords(int min, int max) {
        return isBanglaMode() ? textGenerator.getBanglaWords(min, max) : textGenerator.getWords(min, max);
    }

    @Override
    public String getSentence() {
        return isBanglaMode() ? textGenerator.getBanglaSentence() : textGenerator.getSentence();
    }

    @Override
    public String getSentences(int min, int max) {
        return isBanglaMode() ? textGenerator.getBanglaSentences(min, max) : textGenerator.getSentences(min, max);
    }

    @Override
    public String getParagraph() {
        return isBanglaMode() ? textGenerator.getBanglaParagraph() : textGenerator.getParagraph();
    }

    @Override
    public String getParagraphs(int min, int max) {
        return isBanglaMode() ? textGenerator.getBanglaParagraphs(min, max) : textGenerator.getParagraphs(min, max);
    }

    @Override
    public String getTitle(int min, int max) {
        return isBanglaMode() ? textGenerator.getBanglaTitle(min, max) : textGenerator.getTitle(min, max);
    }

    // =========================================================================
    // Name Generation
    // =========================================================================

    @Override
    public String getName() {
        return isBanglaMode() ? nameGenerator.getBanglaName() : nameGenerator.getName();
    }

    @Override
    public String getFirstName() {
        return isBanglaMode() ? nameGenerator.getBanglaFirstName() : nameGenerator.getFirstName();
    }

    @Override
    public String getLastName() {
        return isBanglaMode() ? nameGenerator.getBanglaLastName() : nameGenerator.getLastName();
    }

    @Override
    public String getMaleName() {
        return isBanglaMode() ? nameGenerator.getBanglaMaleName() : nameGenerator.getMaleName();
    }

    @Override
    public String getFemaleName() {
        return isBanglaMode() ? nameGenerator.getBanglaFemaleName() : nameGenerator.getFemaleName();
    }

    // =========================================================================
    // Mobile / Phone Generation
    // =========================================================================

    @Override
    public String getMobileNumber() {
        return phoneGenerator.getMobileNumber();
    }

    @Override
    public String getPhone() {
        return phoneGenerator.getPhone();
    }

    @Override
    public String getPhoneWithCountryCode() {
        return phoneGenerator.getPhoneWithCountryCode();
    }

    @Override
    public String getMobileNumber(String operatorPrefix) {
        return phoneGenerator.getMobileNumber(operatorPrefix);
    }

    // =========================================================================
    // Postal Code Generation
    // =========================================================================

    @Override
    public String getZipCode() {
        return postalCodeGenerator.getZipCode();
    }

    @Override
    public String getPostalCode() {
        return postalCodeGenerator.getPostalCode();
    }

    @Override
    public String getZipCode(String district) {
        return postalCodeGenerator.getZipCode(district);
    }

    // =========================================================================
    // Location Generation
    // =========================================================================

    @Override
    public String getCity() {
        return isBanglaMode() ? locationGenerator.getBanglaCity() : locationGenerator.getCity();
    }

    @Override
    public String getDistrict() {
        return isBanglaMode() ? locationGenerator.getBanglaDistrict() : locationGenerator.getDistrict();
    }

    @Override
    public String getDivision() {
        return isBanglaMode() ? locationGenerator.getBanglaDivision() : locationGenerator.getDivision();
    }

    @Override
    public String getCountry() {
        return isBanglaMode() ? locationGenerator.getBanglaCountry() : locationGenerator.getCountry();
    }

    @Override
    public String getDistrict(String division) {
        return isBanglaMode() ? locationGenerator.getBanglaDistrict(division) : locationGenerator.getDistrict(division);
    }

    @Override
    public List<String> getDistrictsByDivision(String division) {
        return isBanglaMode()
                ? locationGenerator.getBanglaDistrictsByDivision(division)
                : locationGenerator.getDistrictsByDivision(division);
    }

    @Override
    public String getCity(String district) {
        return isBanglaMode() ? locationGenerator.getBanglaCity(district) : locationGenerator.getCity(district);
    }

    @Override
    public List<String> getCitiesByDistrict(String district) {
        return isBanglaMode()
                ? locationGenerator.getBanglaCitiesByDistrict(district)
                : locationGenerator.getCitiesByDistrict(district);
    }

    // =========================================================================
    // Citizen Identification & Document Generation
    // =========================================================================

    @Override
    public String getNationalIdNumber() {
        return identificationGenerator.getNationalIdNumber();
    }

    @Override
    public String getNationalIdNumber(int length) {
        return identificationGenerator.getNationalIdNumber(length);
    }

    @Override
    public String getNationalVoterNo() {
        return identificationGenerator.getNationalVoterNo();
    }

    @Override
    public String getNationalVoterNo(int length) {
        return identificationGenerator.getNationalVoterNo(length);
    }

    @Override
    public String getBirthRegistrationNumber() {
        return identificationGenerator.getBirthRegistrationNumber();
    }

    @Override
    public String getJonmnibondonNo() {
        return identificationGenerator.getJonmnibondonNo();
    }

    @Override
    public String getSmartCardNumber() {
        return identificationGenerator.getSmartCardNumber();
    }

    @Override
    public String getSmartCardNo() {
        return identificationGenerator.getSmartCardNo();
    }

    @Override
    public String getPassportNumber() {
        return identificationGenerator.getPassportNumber();
    }

    @Override
    public String getPassportNumber(char series) {
        return identificationGenerator.getPassportNumber(series);
    }

    @Override
    public String getPassportNumber(String series) {
        return identificationGenerator.getPassportNumber(series);
    }

    @Override
    public String getPassordNo() {
        return identificationGenerator.getPassordNo();
    }

    @Override
    public String getDrivingLicenseNumber() {
        return identificationGenerator.getDrivingLicenseNumber();
    }

    @Override
    public String getDrivingLicenseNumber(String circleCode) {
        return identificationGenerator.getDrivingLicenseNumber(circleCode);
    }

    @Override
    public String getDrivingLincenceId() {
        return identificationGenerator.getDrivingLincenceId();
    }

    @Override
    public String getDrivingLicenseId() {
        return identificationGenerator.getDrivingLicenseId();
    }

    @Override
    public String getTinNumber() {
        return identificationGenerator.getTinNumber();
    }

    @Override
    public String getETinNumber() {
        return identificationGenerator.getETinNumber();
    }

    @Override
    public String getBinNumber() {
        return identificationGenerator.getBinNumber();
    }

    @Override
    public String getBusinessIdentificationNumber() {
        return identificationGenerator.getBusinessIdentificationNumber();
    }

    @Override
    public String getEBinNumber() {
        return identificationGenerator.getEBinNumber();
    }

    @Override
    public CitizenIdentification getCitizenIdentification() {
        return identificationGenerator.getCitizenIdentification();
    }

    @Override
    public CitizenIdentification getIdentification() {
        return identificationGenerator.getCitizenIdentification();
    }

    // =========================================================================
    // Direct Bangla (বাংলা) Generation Methods
    // =========================================================================

    @Override
    public String getBanglaWord() {
        return textGenerator.getBanglaWord();
    }

    @Override
    public String getBanglaWords(int min, int max) {
        return textGenerator.getBanglaWords(min, max);
    }

    @Override
    public String getBanglaSentence() {
        return textGenerator.getBanglaSentence();
    }

    @Override
    public String getBanglaSentences(int min, int max) {
        return textGenerator.getBanglaSentences(min, max);
    }

    @Override
    public String getBanglaParagraph() {
        return textGenerator.getBanglaParagraph();
    }

    @Override
    public String getBanglaParagraphs(int min, int max) {
        return textGenerator.getBanglaParagraphs(min, max);
    }

    @Override
    public String getBanglaTitle(int min, int max) {
        return textGenerator.getBanglaTitle(min, max);
    }

    @Override
    public String getBanglaName() {
        return nameGenerator.getBanglaName();
    }

    @Override
    public String getBanglaFirstName() {
        return nameGenerator.getBanglaFirstName();
    }

    @Override
    public String getBanglaLastName() {
        return nameGenerator.getBanglaLastName();
    }

    @Override
    public String getBanglaMaleName() {
        return nameGenerator.getBanglaMaleName();
    }

    @Override
    public String getBanglaFemaleName() {
        return nameGenerator.getBanglaFemaleName();
    }

    @Override
    public String getBanglaMobileNumber() {
        return phoneGenerator.getBanglaMobileNumber();
    }

    @Override
    public String getBanglaPhone() {
        return phoneGenerator.getBanglaPhone();
    }

    @Override
    public String getBanglaPhoneWithCountryCode() {
        return phoneGenerator.getBanglaPhoneWithCountryCode();
    }

    @Override
    public String getBanglaMobileNumber(String operatorPrefix) {
        return phoneGenerator.getBanglaMobileNumber(operatorPrefix);
    }

    @Override
    public String getBanglaZipCode() {
        return postalCodeGenerator.getBanglaZipCode();
    }

    @Override
    public String getBanglaPostalCode() {
        return postalCodeGenerator.getBanglaPostalCode();
    }

    @Override
    public String getBanglaZipCode(String district) {
        return postalCodeGenerator.getBanglaZipCode(district);
    }

    @Override
    public String getBanglaCity() {
        return locationGenerator.getBanglaCity();
    }

    @Override
    public String getBanglaDistrict() {
        return locationGenerator.getBanglaDistrict();
    }

    @Override
    public String getBanglaDivision() {
        return locationGenerator.getBanglaDivision();
    }

    @Override
    public String getBanglaCountry() {
        return locationGenerator.getBanglaCountry();
    }

    @Override
    public String getBanglaDistrict(String division) {
        return locationGenerator.getBanglaDistrict(division);
    }

    @Override
    public List<String> getBanglaDistrictsByDivision(String division) {
        return locationGenerator.getBanglaDistrictsByDivision(division);
    }

    @Override
    public String getBanglaCity(String district) {
        return locationGenerator.getBanglaCity(district);
    }

    @Override
    public List<String> getBanglaCitiesByDistrict(String district) {
        return locationGenerator.getBanglaCitiesByDistrict(district);
    }

    @Override
    public String getBanglaNationalIdNumber() {
        return identificationGenerator.getBanglaNationalIdNumber();
    }

    @Override
    public String getBanglaNationalIdNumber(int length) {
        return identificationGenerator.getBanglaNationalIdNumber(length);
    }

    @Override
    public String getBanglaBirthRegistrationNumber() {
        return identificationGenerator.getBanglaBirthRegistrationNumber();
    }

    @Override
    public String getBanglaSmartCardNumber() {
        return identificationGenerator.getBanglaSmartCardNumber();
    }

    // =========================================================================
    // Extended Form Input Fields (Banglish/English & Direct Bangla)
    // =========================================================================

    @Override
    public String getStreetAddress() {
        return isBanglaMode() ? locationGenerator.getBanglaStreetAddress() : locationGenerator.getStreetAddress();
    }

    @Override
    public String getStreetAddress(String district) {
        return isBanglaMode() ? locationGenerator.getBanglaStreetAddress(district) : locationGenerator.getStreetAddress(district);
    }

    @Override
    public String getFullAddress() {
        return isBanglaMode() ? locationGenerator.getBanglaFullAddress() : locationGenerator.getFullAddress();
    }

    @Override
    public String getFullAddress(String district) {
        return isBanglaMode() ? locationGenerator.getBanglaFullAddress(district) : locationGenerator.getFullAddress(district);
    }

    @Override
    public String getBanglaStreetAddress() {
        return locationGenerator.getBanglaStreetAddress();
    }

    @Override
    public String getBanglaStreetAddress(String district) {
        return locationGenerator.getBanglaStreetAddress(district);
    }

    @Override
    public String getBanglaFullAddress() {
        return locationGenerator.getBanglaFullAddress();
    }

    @Override
    public String getBanglaFullAddress(String district) {
        return locationGenerator.getBanglaFullAddress(district);
    }

    @Override
    public String getEmail() {
        return profileGenerator.getEmail();
    }

    @Override
    public String getUsername() {
        return profileGenerator.getUsername();
    }

    @Override
    public String getFatherName() {
        return isBanglaMode() ? profileGenerator.getBanglaFatherName() : profileGenerator.getFatherName();
    }

    @Override
    public String getMotherName() {
        return isBanglaMode() ? profileGenerator.getBanglaMotherName() : profileGenerator.getMotherName();
    }

    @Override
    public String getGender() {
        return isBanglaMode() ? profileGenerator.getBanglaGender() : profileGenerator.getGender();
    }

    @Override
    public String getBloodGroup() {
        return isBanglaMode() ? profileGenerator.getBanglaBloodGroup() : profileGenerator.getBloodGroup();
    }

    @Override
    public String getDateOfBirth() {
        return isBanglaMode() ? profileGenerator.getBanglaDateOfBirth() : profileGenerator.getDateOfBirth();
    }

    @Override
    public String getMaritalStatus() {
        return isBanglaMode() ? profileGenerator.getBanglaMaritalStatus() : profileGenerator.getMaritalStatus();
    }

    @Override
    public String getReligion() {
        return isBanglaMode() ? profileGenerator.getBanglaReligion() : profileGenerator.getReligion();
    }

    @Override
    public String getNationality() {
        return isBanglaMode() ? profileGenerator.getBanglaNationality() : profileGenerator.getNationality();
    }

    @Override
    public String getOccupation() {
        return isBanglaMode() ? profileGenerator.getBanglaOccupation() : profileGenerator.getOccupation();
    }

    @Override
    public String getEducationLevel() {
        return isBanglaMode() ? profileGenerator.getBanglaEducationLevel() : profileGenerator.getEducationLevel();
    }

    @Override
    public String getCompanyName() {
        return isBanglaMode() ? profileGenerator.getBanglaCompanyName() : profileGenerator.getCompanyName();
    }

    @Override
    public String getBanglaFatherName() {
        return profileGenerator.getBanglaFatherName();
    }

    @Override
    public String getBanglaMotherName() {
        return profileGenerator.getBanglaMotherName();
    }

    @Override
    public String getBanglaGender() {
        return profileGenerator.getBanglaGender();
    }

    @Override
    public String getBanglaBloodGroup() {
        return profileGenerator.getBanglaBloodGroup();
    }

    @Override
    public String getBanglaDateOfBirth() {
        return profileGenerator.getBanglaDateOfBirth();
    }

    @Override
    public String getBanglaMaritalStatus() {
        return profileGenerator.getBanglaMaritalStatus();
    }

    @Override
    public String getBanglaReligion() {
        return profileGenerator.getBanglaReligion();
    }

    @Override
    public String getBanglaNationality() {
        return profileGenerator.getBanglaNationality();
    }

    @Override
    public String getBanglaOccupation() {
        return profileGenerator.getBanglaOccupation();
    }

    @Override
    public String getBanglaEducationLevel() {
        return profileGenerator.getBanglaEducationLevel();
    }

    @Override
    public String getBanglaCompanyName() {
        return profileGenerator.getBanglaCompanyName();
    }

    @Override
    public String getBanglaTinNumber() {
        return identificationGenerator.getBanglaTinNumber();
    }

    @Override
    public String getBankName() {
        return isBanglaMode() ? financeGenerator.getBanglaBankName() : financeGenerator.getBankName();
    }

    @Override
    public String getBanglaBankName() {
        return financeGenerator.getBanglaBankName();
    }

    @Override
    public String getBankAccountNumber() {
        return financeGenerator.getBankAccountNumber();
    }

    @Override
    public String getBanglaBankAccountNumber() {
        return financeGenerator.getBanglaBankAccountNumber();
    }

    @Override
    public String getMfsProvider() {
        return isBanglaMode() ? financeGenerator.getBanglaMfsProvider() : financeGenerator.getMfsProvider();
    }

    @Override
    public String getBanglaMfsProvider() {
        return financeGenerator.getBanglaMfsProvider();
    }

    @Override
    public String getTakaAmount() {
        return isBanglaMode() ? financeGenerator.getBanglaTakaAmount() : financeGenerator.getTakaAmount();
    }

    @Override
    public String getTakaAmount(int min, int max) {
        return isBanglaMode() ? financeGenerator.getBanglaTakaAmount(min, max) : financeGenerator.getTakaAmount(min, max);
    }

    @Override
    public String getBanglaTakaAmount() {
        return financeGenerator.getBanglaTakaAmount();
    }

    @Override
    public String getBanglaTakaAmount(int min, int max) {
        return financeGenerator.getBanglaTakaAmount(min, max);
    }

    @Override
    public String getVehicleNumber() {
        return isBanglaMode() ? financeGenerator.getBanglaVehicleNumber() : financeGenerator.getVehicleNumber();
    }

    @Override
    public String getBanglaVehicleNumber() {
        return financeGenerator.getBanglaVehicleNumber();
    }

    @Override
    public UserProfile getUserProfile() {
        return buildUserProfile(isBanglaMode());
    }

    @Override
    public UserProfile getBanglishUserProfile() {
        return buildUserProfile(false);
    }

    @Override
    public UserProfile getBanglaUserProfile() {
        return buildUserProfile(true);
    }

    private UserProfile buildUserProfile(boolean bangla) {
        List<District> districts = LocationData.getAllDistricts();
        District dist;
        synchronized (random) {
            dist = districts.get(random.nextInt(districts.size()));
        }
        String districtName = bangla ? dist.getBanglaName() : dist.getName();
        String divisionName = bangla ? dist.getDivision().getBanglaName() : dist.getDivision().getDisplayName();
        String city = bangla ? locationGenerator.getBanglaCity(dist.getName()) : locationGenerator.getCity(dist.getName());
        String zip = postalCodeGenerator.getZipCode(dist.getName());
        String postalCode = bangla ? BanglaNumerals.toBanglaDigits(zip) : zip;
        String country = bangla ? LocationData.COUNTRY_BANGLA : LocationData.COUNTRY;
        String street = bangla ? locationGenerator.getBanglaStreetAddress(dist.getName()) : locationGenerator.getStreetAddress(dist.getName());
        String fullAddress = street + ", " + districtName + "-" + postalCode + ", " + country;

        return new UserProfile(
                bangla ? nameGenerator.getBanglaName() : nameGenerator.getName(),
                bangla ? profileGenerator.getBanglaFatherName() : profileGenerator.getFatherName(),
                bangla ? profileGenerator.getBanglaMotherName() : profileGenerator.getMotherName(),
                bangla ? profileGenerator.getBanglaGender() : profileGenerator.getGender(),
                bangla ? profileGenerator.getBanglaDateOfBirth() : profileGenerator.getDateOfBirth(),
                bangla ? profileGenerator.getBanglaBloodGroup() : profileGenerator.getBloodGroup(),
                bangla ? profileGenerator.getBanglaMaritalStatus() : profileGenerator.getMaritalStatus(),
                bangla ? profileGenerator.getBanglaReligion() : profileGenerator.getReligion(),
                bangla ? profileGenerator.getBanglaNationality() : profileGenerator.getNationality(),
                bangla ? profileGenerator.getBanglaOccupation() : profileGenerator.getOccupation(),
                bangla ? profileGenerator.getBanglaEducationLevel() : profileGenerator.getEducationLevel(),
                bangla ? profileGenerator.getBanglaCompanyName() : profileGenerator.getCompanyName(),
                profileGenerator.getEmail(),
                profileGenerator.getUsername(),
                bangla ? phoneGenerator.getBanglaMobileNumber() : phoneGenerator.getMobileNumber(),
                street,
                city,
                districtName,
                divisionName,
                postalCode,
                country,
                fullAddress,
                bangla ? identificationGenerator.getBanglaNationalIdNumber() : identificationGenerator.getNationalIdNumber(),
                bangla ? identificationGenerator.getBanglaTinNumber() : identificationGenerator.getTinNumber()
        );
    }
}
