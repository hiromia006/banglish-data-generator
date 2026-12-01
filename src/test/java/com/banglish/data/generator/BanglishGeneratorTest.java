package com.banglish.data.generator;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class BanglishGeneratorTest {

    @Test(description = "getInstance returns non-null default singleton")
    public void testGetInstance() {
        Banglish banglish1 = BanglishGenerator.getInstance();
        Banglish banglish2 = BanglishGenerator.getInstance();
        assertNotNull(banglish1);
        assertSame(banglish1, banglish2, "getInstance() should return the singleton instance");
    }

    @Test(description = "getInstance(seed) provides deterministic output")
    public void testDeterministicSeededInstance() {
        long seed = 123456789L;
        Banglish gen1 = BanglishGenerator.getInstance(seed);
        Banglish gen2 = BanglishGenerator.getInstance(seed);

        assertEquals(gen1.getWord(), gen2.getWord());
        assertEquals(gen1.getWords(5, 5), gen2.getWords(5, 5));
        assertEquals(gen1.getSentence(), gen2.getSentence());
        assertEquals(gen1.getName(), gen2.getName());
        assertEquals(gen1.getMobileNumber(), gen2.getMobileNumber());
        assertEquals(gen1.getZipCode(), gen2.getZipCode());
        assertEquals(gen1.getCity(), gen2.getCity());
        assertEquals(gen1.getDistrict(), gen2.getDistrict());
        assertEquals(gen1.getDivision(), gen2.getDivision());
        assertEquals(gen1.getNationalIdNumber(), gen2.getNationalIdNumber());
        assertEquals(gen1.getBirthRegistrationNumber(), gen2.getBirthRegistrationNumber());
        assertEquals(gen1.getSmartCardNumber(), gen2.getSmartCardNumber());
        assertEquals(gen1.getPassportNumber(), gen2.getPassportNumber());
        assertEquals(gen1.getDrivingLicenseNumber(), gen2.getDrivingLicenseNumber());
        assertEquals(gen1.getTinNumber(), gen2.getTinNumber());
        assertEquals(gen1.getETinNumber(), gen2.getETinNumber());
        assertEquals(gen1.getBinNumber(), gen2.getBinNumber());
        assertEquals(gen1.getBusinessIdentificationNumber(), gen2.getBusinessIdentificationNumber());
        assertEquals(gen1.getEBinNumber(), gen2.getEBinNumber());
    }

    @Test(description = "Facade methods produce expected non-null and formatted data")
    public void testFacadeMethods() {
        Banglish banglish = BanglishGenerator.getInstance();

        assertNotNull(banglish.getWord());
        assertNotNull(banglish.getWords(3, 6));
        assertNotNull(banglish.getSentence());
        assertNotNull(banglish.getSentences(2, 4));
        assertNotNull(banglish.getParagraph());
        assertNotNull(banglish.getParagraphs(1, 2));
        assertNotNull(banglish.getTitle(2, 5));

        assertNotNull(banglish.getName());
        assertNotNull(banglish.getFirstName());
        assertNotNull(banglish.getLastName());
        assertNotNull(banglish.getMaleName());
        assertNotNull(banglish.getFemaleName());

        assertNotNull(banglish.getMobileNumber());
        assertEquals(banglish.getMobileNumber().length(), 11);
        assertNotNull(banglish.getPhone());
        assertNotNull(banglish.getPhoneWithCountryCode());
        assertEquals(banglish.getPhoneWithCountryCode().length(), 14);
        assertEquals(banglish.getMobileNumber("017").length(), 11);

        assertNotNull(banglish.getZipCode());
        assertEquals(banglish.getZipCode().length(), 4);
        assertNotNull(banglish.getPostalCode());
        assertEquals(banglish.getZipCode("Dhaka").length(), 4);

        assertNotNull(banglish.getCity());
        assertNotNull(banglish.getDistrict());
        assertNotNull(banglish.getDivision());
        assertEquals(banglish.getCountry(), "Bangladesh");
        assertNotNull(banglish.getDistrict("Dhaka"));
        assertFalse(banglish.getDistrictsByDivision("Dhaka").isEmpty());
        assertNotNull(banglish.getCity("Dhaka"));
        assertFalse(banglish.getCitiesByDistrict("Dhaka").isEmpty());

        // Identification & Document Numbers
        assertNotNull(banglish.getNationalIdNumber());
        assertEquals(banglish.getNationalIdNumber().length(), 17);
        assertEquals(banglish.getNationalIdNumber(10).length(), 10);
        assertEquals(banglish.getNationalIdNumber(13).length(), 13);
        assertEquals(banglish.getNationalVoterNo().length(), 17);

        assertNotNull(banglish.getBirthRegistrationNumber());
        assertEquals(banglish.getBirthRegistrationNumber().length(), 17);
        assertEquals(banglish.getJonmnibondonNo().length(), 17);

        assertNotNull(banglish.getSmartCardNumber());
        assertEquals(banglish.getSmartCardNumber().length(), 10);
        assertEquals(banglish.getSmartCardNo().length(), 10);

        assertNotNull(banglish.getPassportNumber());
        assertEquals(banglish.getPassportNumber().length(), 9);
        assertEquals(banglish.getPassportNumber('A').length(), 9);
        assertEquals(banglish.getPassordNo().length(), 9);

        assertNotNull(banglish.getDrivingLicenseNumber());
        assertEquals(banglish.getDrivingLicenseNumber().length(), 9);
        assertEquals(banglish.getDrivingLicenseNumber("DK").length(), 9);
        assertEquals(banglish.getDrivingLincenceId().length(), 9);
        assertEquals(banglish.getDrivingLicenseId().length(), 9);

        assertNotNull(banglish.getTinNumber());
        assertEquals(banglish.getTinNumber().length(), 12);
        assertTrue(banglish.getTinNumber().matches("^[1-9][0-9]{11}$"));
        assertEquals(banglish.getETinNumber().length(), 12);

        assertNotNull(banglish.getBinNumber());
        assertEquals(banglish.getBinNumber().length(), 14);
        assertTrue(banglish.getBinNumber().matches("^[1-9][0-9]{8}-[0-9]{4}$"));
        assertEquals(banglish.getBusinessIdentificationNumber().length(), 14);
        assertEquals(banglish.getEBinNumber().length(), 14);

        assertNotNull(banglish.getCitizenIdentification());
        assertNotNull(banglish.getIdentification());
        assertEquals(banglish.getCitizenIdentification().getNationalIdNumber().length(), 17);
        assertEquals(banglish.getCitizenIdentification().getTinNumber().length(), 12);
    }
}
