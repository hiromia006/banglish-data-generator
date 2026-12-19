package com.banglish.data.generator.model;

import java.util.List;
import java.util.Objects;

/**
 * Represents an administrative district in Bangladesh along with its division,
 * postal codes, and prominent cities or localities.
 */
public class District {

    private final String name;
    private final String banglaName;
    private final Division division;
    private final List<String> postalCodes;
    private final List<String> cities;
    private final List<String> banglaCities;

    /**
     * Constructs a District record with English metadata.
     *
     * @param name        the district name (e.g., "Dhaka")
     * @param division    the parent administrative division
     * @param postalCodes list of verified postal codes in this district
     * @param cities      list of notable cities or localities in this district
     */
    public District(String name, Division division, List<String> postalCodes, List<String> cities) {
        this(name, name, division, postalCodes, cities, cities);
    }

    /**
     * Constructs a District record with both English and Bengali Unicode metadata.
     *
     * @param name         the district name in English (e.g., "Dhaka")
     * @param banglaName   the district name in Bangla script (e.g., "ঢাকা")
     * @param division     the parent administrative division
     * @param postalCodes  list of verified postal codes in this district
     * @param cities       list of notable cities or localities in English
     * @param banglaCities list of notable cities or localities in Bangla script
     */
    public District(String name,
                    String banglaName,
                    Division division,
                    List<String> postalCodes,
                    List<String> cities,
                    List<String> banglaCities) {
        this.name = Objects.requireNonNull(name, "District name must not be null");
        this.banglaName = Objects.requireNonNull(banglaName, "Bangla district name must not be null");
        this.division = Objects.requireNonNull(division, "Division must not be null");
        this.postalCodes = List.copyOf(Objects.requireNonNull(postalCodes, "Postal codes must not be null"));
        this.cities = List.copyOf(Objects.requireNonNull(cities, "Cities must not be null"));
        this.banglaCities = List.copyOf(Objects.requireNonNull(banglaCities, "Bangla cities must not be null"));
    }

    public String getName() {
        return name;
    }

    public String getBanglaName() {
        return banglaName;
    }

    public Division getDivision() {
        return division;
    }

    public List<String> getPostalCodes() {
        return postalCodes;
    }

    public List<String> getCities() {
        return cities;
    }

    public List<String> getBanglaCities() {
        return banglaCities;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof District other)) return false;
        return name.equalsIgnoreCase(other.name) && division == other.division;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), division);
    }

    @Override
    public String toString() {
        return "District{" +
                "name='" + name + '\'' +
                ", division=" + division.getDisplayName() +
                ", citiesCount=" + cities.size() +
                '}';
    }
}
