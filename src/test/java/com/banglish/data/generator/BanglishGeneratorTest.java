package com.banglish.data.generator;

import com.banglish.data.generator.model.Language;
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

        assertNotNull(banglish.getCitizenIdentification());
        assertNotNull(banglish.getIdentification());
        assertEquals(banglish.getCitizenIdentification().getNationalIdNumber().length(), 17);
    }

    @Test(description = "Direct Bangla mode via BanglishGenerator, BanglaGenerator, and bangla() view")
    public void testDirectBanglaModeAndFacade() {
        Banglish banglish = BanglishGenerator.getInstance();
        assertEquals(banglish.getLanguage(), Language.BANGLISH);

        Banglish banglaSingleton = BanglishGenerator.getBanglaInstance();
        assertSame(banglaSingleton, BanglishGenerator.getInstance(Language.BANGLA));
        assertEquals(banglaSingleton.getLanguage(), Language.BANGLA);

        Banglish banglaFromView = banglish.bangla();
        assertEquals(banglaFromView.getLanguage(), Language.BANGLA);
        assertSame(banglaFromView.withLanguage(Language.BANGLA), banglaFromView);
        assertEquals(banglaFromView.withLanguage(Language.BANGLISH).getLanguage(), Language.BANGLISH);

        Banglish banglaGen = BanglaGenerator.getInstance();
        assertEquals(banglaGen.getLanguage(), Language.BANGLA);
        assertEquals(banglaGen.getCountry(), "বাংলাদেশ");
        assertTrue(containsBengali(banglaGen.getWord()));
        assertTrue(containsBengali(banglaGen.getWords(3, 5)));
        assertTrue(containsBengali(banglaGen.getSentence()));
        assertTrue(containsBengali(banglaGen.getSentences(2, 3)));
        assertTrue(containsBengali(banglaGen.getParagraph()));
        assertTrue(containsBengali(banglaGen.getParagraphs(1, 2)));
        assertTrue(containsBengali(banglaGen.getTitle(2, 4)));
        assertTrue(containsBengali(banglaGen.getName()));
        assertTrue(containsBengali(banglaGen.getFirstName()));
        assertTrue(containsBengali(banglaGen.getLastName()));
        assertTrue(containsBengali(banglaGen.getMaleName()));
        assertTrue(containsBengali(banglaGen.getFemaleName()));
        assertTrue(containsBengali(banglaGen.getCity()));
        assertTrue(containsBengali(banglaGen.getDistrict()));
        assertTrue(containsBengali(banglaGen.getDivision()));
        assertTrue(containsBengali(banglaGen.getDistrict("ঢাকা")));
        assertFalse(banglaGen.getDistrictsByDivision("ঢাকা").isEmpty());
        assertTrue(containsBengali(banglaGen.getCity("ঢাকা")));
        assertFalse(banglaGen.getCitiesByDistrict("ঢাকা").isEmpty());

        // Direct getBangla* methods callable from default Banglish instance
        assertTrue(containsBengali(banglish.getBanglaWord()));
        assertTrue(containsBengali(banglish.getBanglaWords(3, 5)));
        assertTrue(containsBengali(banglish.getBanglaSentence()));
        assertTrue(containsBengali(banglish.getBanglaSentences(2, 3)));
        assertTrue(containsBengali(banglish.getBanglaParagraph()));
        assertTrue(containsBengali(banglish.getBanglaParagraphs(1, 2)));
        assertTrue(containsBengali(banglish.getBanglaTitle(2, 4)));
        assertTrue(containsBengali(banglish.getBanglaName()));
        assertTrue(containsBengali(banglish.getBanglaFirstName()));
        assertTrue(containsBengali(banglish.getBanglaLastName()));
        assertTrue(containsBengali(banglish.getBanglaMaleName()));
        assertTrue(containsBengali(banglish.getBanglaFemaleName()));
        assertEquals(banglish.getBanglaCountry(), "বাংলাদেশ");
        assertTrue(containsBengali(banglish.getBanglaCity()));
        assertTrue(containsBengali(banglish.getBanglaDistrict()));
        assertTrue(containsBengali(banglish.getBanglaDivision()));
        assertTrue(containsBengali(banglish.getBanglaDistrict("Sylhet")));
        assertFalse(banglish.getBanglaDistrictsByDivision("Sylhet").isEmpty());
        assertTrue(containsBengali(banglish.getBanglaCity("Dhaka")));
        assertFalse(banglish.getBanglaCitiesByDistrict("Dhaka").isEmpty());
        assertTrue(banglish.getBanglaMobileNumber().matches("^০১[৩-৯][০-৯]{8}$"));
        assertTrue(banglish.getBanglaPhone().matches("^০১[৩-৯][০-৯]{8}$"));
        assertTrue(banglish.getBanglaPhoneWithCountryCode().matches("^\\+৮৮০১[৩-৯][০-৯]{8}$"));
        assertTrue(banglish.getBanglaMobileNumber("017").startsWith("০১৭"));
        assertTrue(banglish.getBanglaZipCode().matches("^[০-৯]{4}$"));
        assertTrue(banglish.getBanglaPostalCode().matches("^[০-৯]{4}$"));
        assertTrue(banglish.getBanglaZipCode("ঢাকা").matches("^[০-৯]{4}$"));
        assertTrue(banglish.getBanglaNationalIdNumber().matches("^[০-৯]{17}$"));
        assertTrue(banglish.getBanglaNationalIdNumber(10).matches("^[১-৯][০-৯]{9}$"));
        assertTrue(banglish.getBanglaBirthRegistrationNumber().matches("^[০-৯]{17}$"));
        assertTrue(banglish.getBanglaSmartCardNumber().matches("^[১-৯][০-৯]{9}$"));
    }

    @Test(description = "Deterministic seeding works identically in Bangla mode")
    public void testBanglaDeterministicSeeding() {
        long seed = 987654321L;
        Banglish b1 = BanglishGenerator.getBanglaInstance(seed);
        Banglish b2 = BanglaGenerator.getInstance(seed);

        assertEquals(b1.getWord(), b2.getWord());
        assertEquals(b1.getSentence(), b2.getSentence());
        assertEquals(b1.getName(), b2.getName());
        assertEquals(b1.getCity(), b2.getCity());
        assertEquals(b1.getDistrict(), b2.getDistrict());
        assertEquals(b1.getDivision(), b2.getDivision());
        assertEquals(b1.getBanglaMobileNumber(), b2.getBanglaMobileNumber());
        assertEquals(b1.getBanglaZipCode(), b2.getBanglaZipCode());
        assertEquals(b1.getBanglaNationalIdNumber(), b2.getBanglaNationalIdNumber());
    }

    private boolean containsBengali(String text) {
        return text != null && text.codePoints().anyMatch(cp -> cp >= 0x0980 && cp <= 0x09FF);
    }
}
