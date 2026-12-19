package com.banglish.data.generator;

import com.banglish.data.generator.model.Language;
import com.banglish.data.generator.model.UserProfile;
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

    @Test(description = "Extended form input fields and UserProfile work in both Banglish and Bangla modes")
    public void testExtendedInputFieldsAndUserProfile() {
        Banglish banglish = BanglishGenerator.getInstance();
        Banglish bangla = BanglaGenerator.getInstance();

        // Banglish / English mode
        assertTrue(banglish.getEmail().contains("@"));
        assertTrue(banglish.getUsername().contains("_"));
        assertFalse(containsBengali(banglish.getFatherName()));
        assertFalse(containsBengali(banglish.getMotherName()));
        assertFalse(containsBengali(banglish.getGender()));
        assertFalse(containsBengali(banglish.getBloodGroup()));
        assertTrue(banglish.getDateOfBirth().matches("^\\d{4}-\\d{2}-\\d{2}$"));
        assertFalse(containsBengali(banglish.getMaritalStatus()));
        assertFalse(containsBengali(banglish.getReligion()));
        assertEquals(banglish.getNationality(), "Bangladeshi");
        assertFalse(containsBengali(banglish.getOccupation()));
        assertFalse(containsBengali(banglish.getEducationLevel()));
        assertFalse(containsBengali(banglish.getCompanyName()));
        assertTrue(banglish.getStreetAddress().startsWith("House "));
        assertTrue(banglish.getFullAddress().endsWith(", Bangladesh"));
        assertTrue(banglish.getTinNumber().matches("^[1-9][0-9]{11}$"));
        assertFalse(containsBengali(banglish.getBankName()));
        assertTrue(banglish.getBankAccountNumber().matches("^[1-9][0-9]{12}$"));
        assertFalse(containsBengali(banglish.getMfsProvider()));
        assertTrue(banglish.getTakaAmount(100, 500).startsWith("৳ "));
        assertFalse(containsBengali(banglish.getVehicleNumber()));

        UserProfile enProfile = banglish.getUserProfile();
        assertNotNull(enProfile);
        assertEquals(enProfile.getCountry(), "Bangladesh");
        assertTrue(enProfile.getFullAddress().contains(enProfile.getDistrict()));
        assertTrue(enProfile.getFullAddress().contains(enProfile.getPostalCode()));

        // Direct Bangla mode & explicit getBangla* methods
        assertTrue(containsBengali(bangla.getFatherName()));
        assertTrue(containsBengali(bangla.getMotherName()));
        assertTrue(containsBengali(bangla.getGender()));
        assertTrue(containsBengali(bangla.getBloodGroup()));
        assertTrue(bangla.getDateOfBirth().matches("^[০-৯]{2}-[০-৯]{2}-[০-৯]{4}$"));
        assertTrue(containsBengali(bangla.getMaritalStatus()));
        assertTrue(containsBengali(bangla.getReligion()));
        assertEquals(bangla.getNationality(), "বাংলাদেশি");
        assertTrue(containsBengali(bangla.getOccupation()));
        assertTrue(containsBengali(bangla.getEducationLevel()));
        assertTrue(containsBengali(bangla.getCompanyName()));
        assertTrue(bangla.getStreetAddress().startsWith("বাড়ি "));
        assertTrue(bangla.getFullAddress().endsWith(", বাংলাদেশ"));
        assertTrue(banglish.getBanglaTinNumber().matches("^[১-৯][০-৯]{11}$"));
        assertTrue(containsBengali(bangla.getBankName()));
        assertTrue(banglish.getBanglaBankAccountNumber().matches("^[১-৯][০-৯]{12}$"));
        assertTrue(containsBengali(bangla.getMfsProvider()));
        assertTrue(bangla.getTakaAmount(100, 500).matches("^৳ [০-৯,]+$"));
        assertTrue(containsBengali(bangla.getVehicleNumber()));

        UserProfile bnProfile = bangla.getUserProfile();
        assertEquals(bnProfile.getCountry(), "বাংলাদেশ");
        assertTrue(containsBengali(bnProfile.getFullName()));
        assertTrue(containsBengali(bnProfile.getFullAddress()));
        assertTrue(bnProfile.getFullAddress().contains(bnProfile.getDistrict()));
        assertTrue(bnProfile.getFullAddress().contains(bnProfile.getPostalCode()));
        assertNotNull(banglish.getBanglaUserProfile());

        // Symmetric Banglish view & factory parity from Bangla mode
        assertSame(BanglishGenerator.getBanglishInstance(), banglish);
        assertEquals(BanglishGenerator.getBanglishInstance(42L).getSentence(),
                BanglishGenerator.getInstance(42L).getSentence());
        Banglish switchedBack = bangla.banglish();
        assertEquals(switchedBack.getLanguage(), Language.BANGLISH);
        assertEquals(switchedBack.getCountry(), "Bangladesh");
        assertFalse(containsBengali(switchedBack.getSentence()));
        UserProfile enFromBangla = bangla.getBanglishUserProfile();
        assertEquals(enFromBangla.getCountry(), "Bangladesh");
        assertFalse(containsBengali(enFromBangla.getFullName()));
    }

    private boolean containsBengali(String text) {
        return text != null && text.codePoints().anyMatch(cp -> cp >= 0x0980 && cp <= 0x09FF);
    }
}
