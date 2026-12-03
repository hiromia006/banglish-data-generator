package com.banglish.data.generator;

import com.banglish.data.generator.data.BanglaNumerals;
import com.banglish.data.generator.data.FinanceData;

import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Random;

/**
 * Generator for Bangladesh banking, mobile financial services (MFS), currency amounts,
 * and BRTA vehicle registration input fields in both English/Banglish and Bengali script.
 */
public class FinanceGenerator {

    private final Random random;

    /**
     * Constructs a FinanceGenerator with a specific random number generator.
     *
     * @param random random source
     */
    public FinanceGenerator(Random random) {
        this.random = Objects.requireNonNull(random, "Random generator must not be null");
    }

    public String getBankName() {
        return pickRandom(FinanceData.BANKS);
    }

    public String getBanglaBankName() {
        return pickRandom(FinanceData.BANGLA_BANKS);
    }

    /**
     * Generates a synthetic 13-digit Bangladesh bank account number.
     *
     * @return 13-digit bank account number
     */
    public String getBankAccountNumber() {
        return generateNonZeroPrefixedDigits(13);
    }

    /**
     * Generates a synthetic 13-digit Bangladesh bank account number in Bengali Unicode digits.
     *
     * @return 13-digit Bangla bank account number
     */
    public String getBanglaBankAccountNumber() {
        return BanglaNumerals.toBanglaDigits(getBankAccountNumber());
    }

    public String getMfsProvider() {
        return pickRandom(FinanceData.MFS_PROVIDERS);
    }

    public String getBanglaMfsProvider() {
        return pickRandom(FinanceData.BANGLA_MFS_PROVIDERS);
    }

    /**
     * Generates a formatted BDT currency amount between 100 and 50,000 Taka (e.g. {@code "৳ 2,450"}).
     *
     * @return formatted Taka amount string
     */
    public String getTakaAmount() {
        return getTakaAmount(100, 50_000);
    }

    /**
     * Generates a formatted BDT currency amount between {@code min} and {@code max} Taka.
     *
     * @param min minimum amount (must be &ge; 0)
     * @param max maximum amount (must be &ge; min)
     * @return formatted Taka amount string
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getTakaAmount(int min, int max) {
        return String.format(Locale.US, "৳ %,d", nextIntInRange(min, max));
    }

    /**
     * Generates a formatted BDT currency amount in Bengali Unicode digits (e.g. {@code "৳ ২,৪৫০"}).
     *
     * @return formatted Bangla Taka amount string
     */
    public String getBanglaTakaAmount() {
        return getBanglaTakaAmount(100, 50_000);
    }

    /**
     * Generates a formatted BDT currency amount in Bengali Unicode digits between {@code min} and {@code max}.
     *
     * @param min minimum amount (must be &ge; 0)
     * @param max maximum amount (must be &ge; min)
     * @return formatted Bangla Taka amount string
     * @throws IllegalArgumentException if min &lt; 0 or max &lt; min
     */
    public String getBanglaTakaAmount(int min, int max) {
        return BanglaNumerals.toBanglaDigits(getTakaAmount(min, max));
    }

    /**
     * Generates a synthetic BRTA vehicle registration number in English
     * (e.g. {@code "Dhaka Metro-Ga-14-3582"}).
     *
     * @return BRTA vehicle registration number
     */
    public String getVehicleNumber() {
        String metro = pickRandom(FinanceData.VEHICLE_METRO_AREAS);
        String vehicleClass = pickRandom(FinanceData.VEHICLE_CLASSES);
        int series = nextIntInRange(11, 99);
        int number = nextIntInRange(1000, 9999);
        return metro + "-" + vehicleClass + "-" + series + "-" + number;
    }

    /**
     * Generates a synthetic BRTA vehicle registration number in Bengali Unicode script
     * (e.g. {@code "ঢাকা মেট্রো-গ-১৪-৩৫৮২"}).
     *
     * @return Bangla BRTA vehicle registration number
     */
    public String getBanglaVehicleNumber() {
        String metro = pickRandom(FinanceData.BANGLA_VEHICLE_METRO_AREAS);
        String vehicleClass = pickRandom(FinanceData.BANGLA_VEHICLE_CLASSES);
        int series = nextIntInRange(11, 99);
        int number = nextIntInRange(1000, 9999);
        return BanglaNumerals.toBanglaDigits(metro + "-" + vehicleClass + "-" + series + "-" + number);
    }

    private int nextIntInRange(int min, int max) {
        if (min < 0) {
            throw new IllegalArgumentException("Minimum amount must be non-negative: " + min);
        }
        if (max < min) {
            throw new IllegalArgumentException("Maximum amount (" + max + ") cannot be less than minimum (" + min + ")");
        }
        synchronized (random) {
            return min == max ? min : min + random.nextInt(max - min + 1);
        }
    }

    private String generateNonZeroPrefixedDigits(int length) {
        StringBuilder sb = new StringBuilder(length);
        synchronized (random) {
            sb.append(1 + random.nextInt(9));
            for (int i = 1; i < length; i++) {
                sb.append(random.nextInt(10));
            }
        }
        return sb.toString();
    }

    private String pickRandom(List<String> items) {
        int index;
        synchronized (random) {
            index = random.nextInt(items.size());
        }
        return items.get(index);
    }
}
