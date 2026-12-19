package com.banglish.data.generator.data;

import java.util.List;

/**
 * Curated datasets for Bangladeshi personal, demographic, educational, and professional
 * form input fields in both English/Banglish and Bengali Unicode script (বাংলা).
 */
public final class ProfileData {

    private ProfileData() {
        // static constants only
    }

    public static final List<String> EMAIL_DOMAINS = List.of(
            "gmail.com", "yahoo.com", "outlook.com", "hotmail.com", "live.com", "ymail.com"
    );

    public static final List<String> GENDERS = List.of("Male", "Female", "Other");
    public static final List<String> BANGLA_GENDERS = List.of("পুরুষ", "নারী", "অন্যান্য");

    public static final List<String> BLOOD_GROUPS = List.of(
            "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"
    );
    public static final List<String> BANGLA_BLOOD_GROUPS = List.of(
            "এ+", "এ-", "বি+", "বি-", "এবি+", "এবি-", "ও+", "ও-"
    );

    public static final List<String> MARITAL_STATUSES = List.of(
            "Single", "Married", "Divorced", "Widowed"
    );
    public static final List<String> BANGLA_MARITAL_STATUSES = List.of(
            "অবিবাহিত", "বিবাহিত", "তালাকপ্রাপ্ত", "বিধবা/বিপত্নীক"
    );

    public static final List<String> RELIGIONS = List.of(
            "Islam", "Hinduism", "Buddhism", "Christianity", "Other"
    );
    public static final List<String> BANGLA_RELIGIONS = List.of(
            "ইসলাম", "হিন্দু", "বৌদ্ধ", "খ্রিস্টান", "অন্যান্য"
    );

    public static final String NATIONALITY = "Bangladeshi";
    public static final String BANGLA_NATIONALITY = "বাংলাদেশি";

    public static final List<String> OCCUPATIONS = List.of(
            "Software Engineer", "Teacher", "Doctor", "Business Owner", "Banker",
            "Government Service", "Student", "Freelancer", "Accountant", "Lawyer",
            "Pharmacist", "Journalist", "Civil Engineer", "Architect", "Data Analyst",
            "QA Engineer", "Graphic Designer", "Digital Marketer", "HR Executive", "Entrepreneur"
    );
    public static final List<String> BANGLA_OCCUPATIONS = List.of(
            "সফটওয়্যার ইঞ্জিনিয়ার", "শিক্ষক", "চিকিৎসক", "ব্যবসায়ী", "ব্যাংকার",
            "সরকারি চাকরিজীবী", "শিক্ষার্থী", "ফ্রিল্যান্সার", "হিসাবরক্ষক", "আইনজীবী",
            "ফার্মাসিস্ট", "সাংবাদিক", "সিভিল ইঞ্জিনিয়ার", "স্থপতি", "ডেটা অ্যানালিস্ট",
            "কিউএ ইঞ্জিনিয়ার", "গ্রাফিক ডিজাইনার", "ডিজিটাল মার্কেটার", "এইচআর এক্সিকিউটিভ", "উদ্যোক্তা"
    );

    public static final List<String> EDUCATION_LEVELS = List.of(
            "SSC", "HSC", "Diploma", "Bachelor's (Honours)", "Master's", "PhD"
    );
    public static final List<String> BANGLA_EDUCATION_LEVELS = List.of(
            "এসএসসি", "এইচএসসি", "ডিপ্লোমা", "স্নাতক (সম্মান)", "স্নাতকোত্তর", "পিএইচডি"
    );

    public static final List<String> COMPANY_NAMES = List.of(
            "Padma Tech Ltd.", "Meghna Digital Solutions", "Jamuna Agro Industries",
            "Bengal Commerce Group", "Dhaka Software Systems", "Surma Logistics Ltd.",
            "Karnaphuli Textiles", "Sundarbans Eco Ventures", "Rupali IT Services",
            "Sonar Bangla Traders", "Teesta Energy Corp", "Shitalakshya Garments"
    );
    public static final List<String> BANGLA_COMPANY_NAMES = List.of(
            "পদ্মা টেক লিমিটেড", "মেঘনা ডিজিটাল সলিউশনস", "যমুনা এগ্রো ইন্ডাস্ট্রিজ",
            "বেঙ্গল কমার্স গ্রুপ", "ঢাকা সফটওয়্যার সিস্টেমস", "সুরমা লজিস্টিকস লিমিটেড",
            "কর্ণফুলী টেক্সটাইলস", "সুন্দরবন ইকো ভেঞ্চার্স", "রূপালী আইটি সার্ভিসেস",
            "সোনার বাংলা ট্রেডার্স", "তিস্তা এনার্জি কর্পোরেশন", "শীতলক্ষ্যা গার্মেন্টস"
    );

    public static final List<String> ADDRESS_BLOCKS = List.of(
            "A", "B", "C", "D", "E", "F", "G", "H"
    );
    public static final List<String> BANGLA_ADDRESS_BLOCKS = List.of(
            "ক", "খ", "গ", "ঘ", "ঙ", "চ", "ছ", "জ"
    );
}
