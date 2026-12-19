package com.banglish.data.generator.data;

import java.util.List;

/**
 * Curated datasets for Bangladesh banking, mobile financial services (MFS),
 * currency, and BRTA vehicle registration input fields in English and Bangla.
 */
public final class FinanceData {

    private FinanceData() {
        // static constants only
    }

    public static final List<String> BANKS = List.of(
            "Sonali Bank", "Janata Bank", "Agrani Bank", "Rupali Bank",
            "Dutch-Bangla Bank", "BRAC Bank", "Islami Bank Bangladesh", "City Bank",
            "Eastern Bank", "Prime Bank", "Pubali Bank", "Mutual Trust Bank",
            "Bank Asia", "United Commercial Bank", "Southeast Bank", "Trust Bank"
    );

    public static final List<String> BANGLA_BANKS = List.of(
            "সোনালী ব্যাংক", "জনতা ব্যাংক", "অগ্রণী ব্যাংক", "রূপালী ব্যাংক",
            "ডাচ-বাংলা ব্যাংক", "ব্র্যাক ব্যাংক", "ইসলামী ব্যাংক বাংলাদেশ", "সিটি ব্যাংক",
            "ইস্টার্ন ব্যাংক", "প্রাইম ব্যাংক", "পূবালী ব্যাংক", "মিউচুয়াল ট্রাস্ট ব্যাংক",
            "ব্যাংক এশিয়া", "ইউনাইটেড কমার্শিয়াল ব্যাংক", "সাউথইস্ট ব্যাংক", "ট্রাস্ট ব্যাংক"
    );

    public static final List<String> MFS_PROVIDERS = List.of(
            "bKash", "Nagad", "Rocket", "Upay", "SureCash"
    );

    public static final List<String> BANGLA_MFS_PROVIDERS = List.of(
            "বিকাশ", "নগদ", "রকেট", "উপায়", "শিওরক্যাশ"
    );

    public static final List<String> VEHICLE_METRO_AREAS = List.of(
            "Dhaka Metro", "Chattogram Metro", "Sylhet Metro", "Rajshahi Metro", "Khulna Metro"
    );

    public static final List<String> BANGLA_VEHICLE_METRO_AREAS = List.of(
            "ঢাকা মেট্রো", "চট্টগ্রাম মেট্রো", "সিলেট মেট্রো", "রাজশাহী মেট্রো", "খুলনা মেট্রো"
    );

    public static final List<String> VEHICLE_CLASSES = List.of(
            "Ka", "Kha", "Ga", "Gha", "Cha", "La"
    );

    public static final List<String> BANGLA_VEHICLE_CLASSES = List.of(
            "ক", "খ", "গ", "ঘ", "চ", "ল"
    );
}
