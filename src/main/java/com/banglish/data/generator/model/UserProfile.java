package com.banglish.data.generator.model;

import java.util.Objects;

/**
 * Immutable composite profile record representing a complete synthetic Bangladeshi user
 * form submission in either Banglish/English or Bengali Unicode script (বাংলা).
 */
public class UserProfile {

    private final String fullName;
    private final String fatherName;
    private final String motherName;
    private final String gender;
    private final String dateOfBirth;
    private final String bloodGroup;
    private final String maritalStatus;
    private final String religion;
    private final String nationality;
    private final String occupation;
    private final String educationLevel;
    private final String companyName;
    private final String email;
    private final String username;
    private final String mobileNumber;
    private final String streetAddress;
    private final String city;
    private final String district;
    private final String division;
    private final String postalCode;
    private final String country;
    private final String fullAddress;
    private final String nationalIdNumber;
    private final String tinNumber;

    public UserProfile(String fullName,
                       String fatherName,
                       String motherName,
                       String gender,
                       String dateOfBirth,
                       String bloodGroup,
                       String maritalStatus,
                       String religion,
                       String nationality,
                       String occupation,
                       String educationLevel,
                       String companyName,
                       String email,
                       String username,
                       String mobileNumber,
                       String streetAddress,
                       String city,
                       String district,
                       String division,
                       String postalCode,
                       String country,
                       String fullAddress,
                       String nationalIdNumber,
                       String tinNumber) {
        this.fullName = Objects.requireNonNull(fullName, "fullName must not be null");
        this.fatherName = Objects.requireNonNull(fatherName, "fatherName must not be null");
        this.motherName = Objects.requireNonNull(motherName, "motherName must not be null");
        this.gender = Objects.requireNonNull(gender, "gender must not be null");
        this.dateOfBirth = Objects.requireNonNull(dateOfBirth, "dateOfBirth must not be null");
        this.bloodGroup = Objects.requireNonNull(bloodGroup, "bloodGroup must not be null");
        this.maritalStatus = Objects.requireNonNull(maritalStatus, "maritalStatus must not be null");
        this.religion = Objects.requireNonNull(religion, "religion must not be null");
        this.nationality = Objects.requireNonNull(nationality, "nationality must not be null");
        this.occupation = Objects.requireNonNull(occupation, "occupation must not be null");
        this.educationLevel = Objects.requireNonNull(educationLevel, "educationLevel must not be null");
        this.companyName = Objects.requireNonNull(companyName, "companyName must not be null");
        this.email = Objects.requireNonNull(email, "email must not be null");
        this.username = Objects.requireNonNull(username, "username must not be null");
        this.mobileNumber = Objects.requireNonNull(mobileNumber, "mobileNumber must not be null");
        this.streetAddress = Objects.requireNonNull(streetAddress, "streetAddress must not be null");
        this.city = Objects.requireNonNull(city, "city must not be null");
        this.district = Objects.requireNonNull(district, "district must not be null");
        this.division = Objects.requireNonNull(division, "division must not be null");
        this.postalCode = Objects.requireNonNull(postalCode, "postalCode must not be null");
        this.country = Objects.requireNonNull(country, "country must not be null");
        this.fullAddress = Objects.requireNonNull(fullAddress, "fullAddress must not be null");
        this.nationalIdNumber = Objects.requireNonNull(nationalIdNumber, "nationalIdNumber must not be null");
        this.tinNumber = Objects.requireNonNull(tinNumber, "tinNumber must not be null");
    }

    public String getFullName() { return fullName; }
    public String getFatherName() { return fatherName; }
    public String getMotherName() { return motherName; }
    public String getGender() { return gender; }
    public String getDateOfBirth() { return dateOfBirth; }
    public String getBloodGroup() { return bloodGroup; }
    public String getMaritalStatus() { return maritalStatus; }
    public String getReligion() { return religion; }
    public String getNationality() { return nationality; }
    public String getOccupation() { return occupation; }
    public String getEducationLevel() { return educationLevel; }
    public String getCompanyName() { return companyName; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getMobileNumber() { return mobileNumber; }
    public String getStreetAddress() { return streetAddress; }
    public String getCity() { return city; }
    public String getDistrict() { return district; }
    public String getDivision() { return division; }
    public String getPostalCode() { return postalCode; }
    public String getCountry() { return country; }
    public String getFullAddress() { return fullAddress; }
    public String getNationalIdNumber() { return nationalIdNumber; }
    public String getTinNumber() { return tinNumber; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserProfile that)) return false;
        return Objects.equals(fullName, that.fullName)
                && Objects.equals(fatherName, that.fatherName)
                && Objects.equals(motherName, that.motherName)
                && Objects.equals(gender, that.gender)
                && Objects.equals(dateOfBirth, that.dateOfBirth)
                && Objects.equals(bloodGroup, that.bloodGroup)
                && Objects.equals(maritalStatus, that.maritalStatus)
                && Objects.equals(religion, that.religion)
                && Objects.equals(nationality, that.nationality)
                && Objects.equals(occupation, that.occupation)
                && Objects.equals(educationLevel, that.educationLevel)
                && Objects.equals(companyName, that.companyName)
                && Objects.equals(email, that.email)
                && Objects.equals(username, that.username)
                && Objects.equals(mobileNumber, that.mobileNumber)
                && Objects.equals(streetAddress, that.streetAddress)
                && Objects.equals(city, that.city)
                && Objects.equals(district, that.district)
                && Objects.equals(division, that.division)
                && Objects.equals(postalCode, that.postalCode)
                && Objects.equals(country, that.country)
                && Objects.equals(fullAddress, that.fullAddress)
                && Objects.equals(nationalIdNumber, that.nationalIdNumber)
                && Objects.equals(tinNumber, that.tinNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, email, username, mobileNumber, nationalIdNumber, tinNumber);
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "fullName='" + fullName + '\'' +
                ", email='" + email + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", fullAddress='" + fullAddress + '\'' +
                ", nationalIdNumber='" + nationalIdNumber + '\'' +
                ", tinNumber='" + tinNumber + '\'' +
                '}';
    }
}
