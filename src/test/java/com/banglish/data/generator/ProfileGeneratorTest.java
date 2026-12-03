package com.banglish.data.generator;

import com.banglish.data.generator.data.BanglaNames;
import com.banglish.data.generator.data.BangladeshiNames;
import com.banglish.data.generator.data.ProfileData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.Random;

import static org.testng.Assert.*;

public class ProfileGeneratorTest {

    private ProfileGenerator generator;

    @BeforeMethod
    public void setUp() {
        generator = new ProfileGenerator(new Random(777L));
    }

    @Test(description = "getEmail and getUsername produce valid ASCII formats")
    public void testEmailAndUsername() {
        for (int i = 0; i < 30; i++) {
            String email = generator.getEmail();
            assertTrue(email.matches("^[a-z]+\\.[a-z]+\\d{2}@[a-z]+\\.com$"),
                    "Invalid email format: " + email);

            String username = generator.getUsername();
            assertTrue(username.matches("^[a-z]+_[a-z]+\\d{2,3}$"),
                    "Invalid username format: " + username);
        }
    }

    @Test(description = "Parent names work in both English and Bangla")
    public void testParentNames() {
        String father = generator.getFatherName();
        String[] fatherParts = father.split(" ");
        assertTrue(BangladeshiNames.MALE_FIRST_NAMES.contains(fatherParts[0]));
        assertTrue(BangladeshiNames.LAST_NAMES.contains(fatherParts[1]));

        String mother = generator.getMotherName();
        String[] motherParts = mother.split(" ");
        assertTrue(BangladeshiNames.FEMALE_FIRST_NAMES.contains(motherParts[0]));
        assertTrue(BangladeshiNames.LAST_NAMES.contains(motherParts[1]));

        String bnFather = generator.getBanglaFatherName();
        String[] bnFatherParts = bnFather.split(" ");
        assertTrue(BanglaNames.MALE_FIRST_NAMES.contains(bnFatherParts[0]));
        assertTrue(BanglaNames.LAST_NAMES.contains(bnFatherParts[1]));

        String bnMother = generator.getBanglaMotherName();
        String[] bnMotherParts = bnMother.split(" ");
        assertTrue(BanglaNames.FEMALE_FIRST_NAMES.contains(bnMotherParts[0]));
        assertTrue(BanglaNames.LAST_NAMES.contains(bnMotherParts[1]));
    }

    @Test(description = "Demographic, educational, and professional fields return curated English and Bangla values")
    public void testDemographicAndProfessionalFields() {
        for (int i = 0; i < 20; i++) {
            assertTrue(ProfileData.GENDERS.contains(generator.getGender()));
            assertTrue(ProfileData.BANGLA_GENDERS.contains(generator.getBanglaGender()));

            assertTrue(ProfileData.BLOOD_GROUPS.contains(generator.getBloodGroup()));
            assertTrue(ProfileData.BANGLA_BLOOD_GROUPS.contains(generator.getBanglaBloodGroup()));

            String dob = generator.getDateOfBirth();
            LocalDate parsed = LocalDate.parse(dob);
            assertTrue(parsed.getYear() >= 1961 && parsed.getYear() <= 2007);

            String bnDob = generator.getBanglaDateOfBirth();
            assertTrue(bnDob.matches("^[০-৯]{2}-[০-৯]{2}-[০-৯]{4}$"), "Invalid Bangla DOB: " + bnDob);

            assertTrue(ProfileData.MARITAL_STATUSES.contains(generator.getMaritalStatus()));
            assertTrue(ProfileData.BANGLA_MARITAL_STATUSES.contains(generator.getBanglaMaritalStatus()));

            assertTrue(ProfileData.RELIGIONS.contains(generator.getReligion()));
            assertTrue(ProfileData.BANGLA_RELIGIONS.contains(generator.getBanglaReligion()));

            assertEquals(generator.getNationality(), "Bangladeshi");
            assertEquals(generator.getBanglaNationality(), "বাংলাদেশি");

            assertTrue(ProfileData.OCCUPATIONS.contains(generator.getOccupation()));
            assertTrue(ProfileData.BANGLA_OCCUPATIONS.contains(generator.getBanglaOccupation()));

            assertTrue(ProfileData.EDUCATION_LEVELS.contains(generator.getEducationLevel()));
            assertTrue(ProfileData.BANGLA_EDUCATION_LEVELS.contains(generator.getBanglaEducationLevel()));

            assertTrue(ProfileData.COMPANY_NAMES.contains(generator.getCompanyName()));
            assertTrue(ProfileData.BANGLA_COMPANY_NAMES.contains(generator.getBanglaCompanyName()));
        }
    }
}
