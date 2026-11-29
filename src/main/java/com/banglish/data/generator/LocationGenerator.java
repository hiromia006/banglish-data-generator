package com.banglish.data.generator;

import com.banglish.data.generator.data.LocationData;
import com.banglish.data.generator.model.District;
import com.banglish.data.generator.model.Division;

import java.util.List;
import java.util.Objects;
import java.util.Random;

/**
 * Generator for Bangladesh administrative divisions, districts, and prominent cities
 * in both English and Bengali Unicode script (বাংলা).
 * <p>
 * Accurate to the 8 administrative divisions and 64 districts of Bangladesh.
 * Sourced from LGED and Bangladesh administrative survey data (verified 2026).
 */
public class LocationGenerator {

    private final Random random;

    /**
     * Constructs a LocationGenerator with a specific random number generator.
     *
     * @param random random source
     */
    public LocationGenerator(Random random) {
        this.random = Objects.requireNonNull(random, "Random generator must not be null");
    }

    // =========================================================================
    // English Locations
    // =========================================================================

    /**
     * Generates a random prominent city or locality name in Bangladesh.
     *
     * @return a city or locality name
     */
    public String getCity() {
        return pickRandom(LocationData.getAllCities());
    }

    /**
     * Generates a random administrative district name among all 64 districts in Bangladesh.
     *
     * @return a district name
     */
    public String getDistrict() {
        return pickRandom(LocationData.getAllDistricts()).getName();
    }

    /**
     * Generates a random administrative division name among all 8 divisions in Bangladesh.
     *
     * @return a division name
     */
    public String getDivision() {
        Division[] divisions = Division.values();
        int index;
        synchronized (random) {
            index = random.nextInt(divisions.length);
        }
        return divisions[index].getDisplayName();
    }

    /**
     * Returns the country name: "Bangladesh".
     *
     * @return "Bangladesh"
     */
    public String getCountry() {
        return LocationData.COUNTRY;
    }

    /**
     * Generates a random district belonging to the specified division.
     *
     * @param division the division name in English or Bangla (e.g. "Dhaka", "ঢাকা")
     * @return a district name in the division
     * @throws IllegalArgumentException if the division is unrecognized
     */
    public String getDistrict(String division) {
        return pickRandom(getDistrictsByDivision(division));
    }

    /**
     * Returns an unmodifiable list of all districts belonging to the specified division.
     *
     * @param division the division name in English or Bangla (e.g. "Dhaka", "Sylhet", "সিলেট")
     * @return list of district names
     * @throws IllegalArgumentException if the division is unrecognized
     */
    public List<String> getDistrictsByDivision(String division) {
        Division div = Division.fromString(division);
        return LocationData.getDistrictsByDivision(div).stream().map(District::getName).toList();
    }

    /**
     * Generates a random prominent city or locality in the specified district.
     *
     * @param district the district name in English or Bangla
     * @return a city or locality name
     * @throws IllegalArgumentException if the district is unrecognized
     */
    public String getCity(String district) {
        return pickRandom(getCitiesByDistrict(district));
    }

    /**
     * Returns an unmodifiable list of prominent cities or localities in the specified district.
     *
     * @param district the district name in English or Bangla
     * @return list of city names
     * @throws IllegalArgumentException if the district is unrecognized
     */
    public List<String> getCitiesByDistrict(String district) {
        return requireDistrict(district).getCities();
    }

    // =========================================================================
    // Direct Bangla (বাংলা) Locations
    // =========================================================================

    /**
     * Generates a random prominent city or locality name in Bangladesh in Bengali script.
     *
     * @return a city or locality name in Bangla
     */
    public String getBanglaCity() {
        return pickRandom(LocationData.getAllBanglaCities());
    }

    /**
     * Generates a random administrative district name in Bengali script among all 64 districts.
     *
     * @return a district name in Bangla
     */
    public String getBanglaDistrict() {
        return pickRandom(LocationData.getAllDistricts()).getBanglaName();
    }

    /**
     * Generates a random administrative division name in Bengali script among all 8 divisions.
     *
     * @return a division name in Bangla
     */
    public String getBanglaDivision() {
        Division[] divisions = Division.values();
        int index;
        synchronized (random) {
            index = random.nextInt(divisions.length);
        }
        return divisions[index].getBanglaName();
    }

    /**
     * Returns the country name in Bengali script: {@code "বাংলাদেশ"}.
     *
     * @return "বাংলাদেশ"
     */
    public String getBanglaCountry() {
        return LocationData.COUNTRY_BANGLA;
    }

    /**
     * Generates a random Bangla district name belonging to the specified division.
     *
     * @param division the division name in English or Bangla (e.g. "Dhaka", "ঢাকা")
     * @return a district name in Bangla
     * @throws IllegalArgumentException if the division is unrecognized
     */
    public String getBanglaDistrict(String division) {
        return pickRandom(getBanglaDistrictsByDivision(division));
    }

    /**
     * Returns an unmodifiable list of all district names in Bengali script belonging to the division.
     *
     * @param division the division name in English or Bangla (e.g. "Dhaka", "সিলেট")
     * @return list of district names in Bangla
     * @throws IllegalArgumentException if the division is unrecognized
     */
    public List<String> getBanglaDistrictsByDivision(String division) {
        Division div = Division.fromString(division);
        return LocationData.getDistrictsByDivision(div).stream().map(District::getBanglaName).toList();
    }

    /**
     * Generates a random prominent city or locality in Bengali script in the specified district.
     *
     * @param district the district name in English or Bangla
     * @return a city or locality name in Bangla
     * @throws IllegalArgumentException if the district is unrecognized
     */
    public String getBanglaCity(String district) {
        return pickRandom(getBanglaCitiesByDistrict(district));
    }

    /**
     * Returns an unmodifiable list of prominent cities or localities in Bengali script in the specified district.
     *
     * @param district the district name in English or Bangla
     * @return list of city names in Bangla
     * @throws IllegalArgumentException if the district is unrecognized
     */
    public List<String> getBanglaCitiesByDistrict(String district) {
        return requireDistrict(district).getBanglaCities();
    }

    // =========================================================================
    // Shared Helpers
    // =========================================================================

    private District requireDistrict(String district) {
        District found = LocationData.findDistrict(district);
        if (found == null) {
            throw new IllegalArgumentException("Unknown or unsupported Bangladesh district: '" + district + "'");
        }
        return found;
    }

    private <T> T pickRandom(List<T> items) {
        int index;
        synchronized (random) {
            index = random.nextInt(items.size());
        }
        return items.get(index);
    }
}
