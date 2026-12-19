package com.banglish.data.generator;

import com.banglish.data.generator.data.FinanceData;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Random;

import static org.testng.Assert.*;

public class FinanceGeneratorTest {

    private FinanceGenerator generator;

    @BeforeMethod
    public void setUp() {
        generator = new FinanceGenerator(new Random(888L));
    }

    @Test(description = "Bank names, account numbers, and MFS providers work in English and Bangla")
    public void testBankAndMfs() {
        for (int i = 0; i < 25; i++) {
            assertTrue(FinanceData.BANKS.contains(generator.getBankName()));
            assertTrue(FinanceData.BANGLA_BANKS.contains(generator.getBanglaBankName()));

            String acct = generator.getBankAccountNumber();
            assertTrue(acct.matches("^[1-9][0-9]{12}$"), "Invalid account: " + acct);

            String bnAcct = generator.getBanglaBankAccountNumber();
            assertTrue(bnAcct.matches("^[১-৯][০-৯]{12}$"), "Invalid Bangla account: " + bnAcct);

            assertTrue(FinanceData.MFS_PROVIDERS.contains(generator.getMfsProvider()));
            assertTrue(FinanceData.BANGLA_MFS_PROVIDERS.contains(generator.getBanglaMfsProvider()));
        }
    }

    @Test(description = "Taka amount formatting and range validation work in English and Bangla")
    public void testTakaAmount() {
        String amount = generator.getTakaAmount();
        assertTrue(amount.startsWith("৳ "), "Must start with Taka symbol: " + amount);

        String bounded = generator.getTakaAmount(500, 500);
        assertEquals(bounded, "৳ 500");

        String bnAmount = generator.getBanglaTakaAmount();
        assertTrue(bnAmount.matches("^৳ [০-৯,]+$"), "Invalid Bangla amount: " + bnAmount);

        String bnBounded = generator.getBanglaTakaAmount(1500, 1500);
        assertEquals(bnBounded, "৳ ১,৫০০");

        assertThrows(IllegalArgumentException.class, () -> generator.getTakaAmount(-1, 100));
        assertThrows(IllegalArgumentException.class, () -> generator.getTakaAmount(500, 100));
    }

    @Test(description = "Vehicle registration numbers follow BRTA Metro format in English and Bangla")
    public void testVehicleNumber() {
        for (int i = 0; i < 20; i++) {
            String vehicle = generator.getVehicleNumber();
            assertTrue(vehicle.matches("^[A-Za-z ]+-[A-Za-z]+-\\d{2}-\\d{4}$"),
                    "Invalid vehicle format: " + vehicle);

            String bnVehicle = generator.getBanglaVehicleNumber();
            assertTrue(bnVehicle.matches("^.+-.+-[০-৯]{2}-[০-৯]{4}$"),
                    "Invalid Bangla vehicle format: " + bnVehicle);
        }
    }
}
