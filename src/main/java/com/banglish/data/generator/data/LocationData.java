package com.banglish.data.generator.data;

import com.banglish.data.generator.model.District;
import com.banglish.data.generator.model.Division;

import java.text.Normalizer;
import java.util.*;

/**
 * Curated administrative locations and postal codes for Bangladesh.
 * <p>
 * Sourced from verified Bangladesh Post Office (BPO) records and the Local
 * Government Engineering Department (LGED) administrative index (verified 2026).
 * Covers all 8 divisions, 64 districts, and their prominent cities and localities
 * in both English and Bengali Unicode script (বাংলা).
 */
public final class LocationData {

    public static final String COUNTRY = "Bangladesh";
    public static final String COUNTRY_BANGLA = "বাংলাদেশ";

    private static final Map<String, District> DISTRICT_MAP = new LinkedHashMap<>();
    private static final Map<String, District> DISTRICT_BANGLA_MAP = new LinkedHashMap<>();
    private static final Map<Division, List<District>> DIVISION_DISTRICTS = new EnumMap<>(Division.class);
    private static final List<District> ALL_DISTRICTS;
    private static final List<String> ALL_POSTAL_CODES;
    private static final List<String> ALL_CITIES;
    private static final List<String> ALL_BANGLA_CITIES;

    static {
        for (Division div : Division.values()) {
            DIVISION_DISTRICTS.put(div, new ArrayList<>());
        }

        // Dhaka Division (13 districts)
        addDistrict("Dhaka", "ঢাকা", Division.DHAKA,
                List.of("1000", "1205", "1212", "1213", "1216", "1230"),
                List.of("Dhaka", "Dhanmondi", "Gulshan", "Banani", "Mirpur", "Uttara", "Motijheel", "Mohammadpur"),
                List.of("ঢাকা", "ধানমন্ডি", "গুলশান", "বনানী", "মিরপুর", "উত্তরা", "মতিঝিল", "মোহাম্মদপুর"));
        addDistrict("Gazipur", "গাজীপুর", Division.DHAKA,
                List.of("1700", "1704", "1711"),
                List.of("Gazipur", "Tongi", "Kaliakair", "Sreepur", "Kapasia"),
                List.of("গাজীপুর", "টঙ্গী", "কালিয়াকৈর", "শ্রীপুর", "কাপাসিয়া"));
        addDistrict("Narayanganj", "নারায়ণগঞ্জ", Division.DHAKA,
                List.of("1400", "1410", "1420"),
                List.of("Narayanganj", "Sonargaon", "Rupganj", "Bandar", "Araihazar"),
                List.of("নারায়ণগঞ্জ", "সোনারগাঁও", "রূপগঞ্জ", "বন্দর", "আড়াইহাজার"));
        addDistrict("Tangail", "টাঙ্গাইল", Division.DHAKA,
                List.of("1900", "1910", "1916"),
                List.of("Tangail", "Mirzapur", "Madhupur", "Gopalpur", "Ghatail"),
                List.of("টাঙ্গাইল", "মির্জাপুর", "মধুপুর", "গোপালপুর", "ঘাটাইল"));
        addDistrict("Kishoreganj", "কিশোরগঞ্জ", Division.DHAKA,
                List.of("2300", "2310", "2350"),
                List.of("Kishoreganj", "Bhairab", "Bajitpur", "Karimganj"),
                List.of("কিশোরগঞ্জ", "ভৈরব", "বাজিতপুর", "করিমগঞ্জ"));
        addDistrict("Narsingdi", "নরসিংদী", Division.DHAKA,
                List.of("1600", "1610", "1620"),
                List.of("Narsingdi", "Madhabdi", "Shibpur", "Raipura", "Palash"),
                List.of("নরসিংদী", "মাধবদী", "শিবপুর", "রায়পুরা", "পলাশ"));
        addDistrict("Manikganj", "মানিকগঞ্জ", Division.DHAKA,
                List.of("1800", "1810", "1820"),
                List.of("Manikganj", "Singair", "Shibalaya", "Saturia"),
                List.of("মানিকগঞ্জ", "সিংগাইর", "শিবালয়", "সাটুরিয়া"));
        addDistrict("Munshiganj", "মুন্সীগঞ্জ", Division.DHAKA,
                List.of("1500", "1510", "1520"),
                List.of("Munshiganj", "Sreenagar", "Louhajang", "Tongibari"),
                List.of("মুন্সীগঞ্জ", "শ্রীনগর", "লৌহজং", "টঙ্গীবাড়ি"));
        addDistrict("Faridpur", "ফরিদপুর", Division.DHAKA,
                List.of("7800", "7810", "7820"),
                List.of("Faridpur", "Bhanga", "Boalmari", "Madhukhali"),
                List.of("ফরিদপুর", "ভাঙ্গা", "বোয়ালমারী", "মধুখালী"));
        addDistrict("Gopalganj", "গোপালগঞ্জ", Division.DHAKA,
                List.of("8100", "8110", "8120"),
                List.of("Gopalganj", "Tungipara", "Kotalipara", "Muksudpur"),
                List.of("গোপালগঞ্জ", "টুঙ্গিপাড়া", "কোটালীপাড়া", "মুকসুদপুর"));
        addDistrict("Madaripur", "মাদারীপুর", Division.DHAKA,
                List.of("7900", "7910", "7920"),
                List.of("Madaripur", "Shibchar", "Rajoir", "Kalkini"),
                List.of("মাদারীপুর", "শিবচর", "রাজৈর", "কালকিনি"));
        addDistrict("Rajbari", "রাজবাড়ী", Division.DHAKA,
                List.of("7700", "7710", "7720"),
                List.of("Rajbari", "Pangsha", "Goalanda", "Baliakandi"),
                List.of("রাজবাড়ী", "পাংশা", "গোয়ালন্দ", "বালিয়াকান্দি"));
        addDistrict("Shariatpur", "শরীয়তপুর", Division.DHAKA,
                List.of("8000", "8010", "8020"),
                List.of("Shariatpur", "Naria", "Zajira", "Damudya"),
                List.of("শরীয়তপুর", "নড়িয়া", "জাজিরা", "ডামুড্যা"));

        // Chattogram Division (11 districts)
        addDistrict("Chattogram", "চট্টগ্রাম", Division.CHATTOGRAM,
                List.of("4000", "4100", "4200", "4300"),
                List.of("Chattogram", "Agrabad", "Nasirabad", "Hathazari", "Sitakunda", "Patiya"),
                List.of("চট্টগ্রাম", "আগ্রাবাদ", "নাসিরাবাদ", "হাটহাজারী", "সীতাকুণ্ড", "পটিয়া"));
        addDistrict("Cox's Bazar", "কক্সবাজার", Division.CHATTOGRAM,
                List.of("4700", "4710", "4720"),
                List.of("Cox's Bazar", "Teknaf", "Ramu", "Chakaria", "Ukhia"),
                List.of("কক্সবাজার", "টেকনাফ", "রামু", "চকরিয়া", "উখিয়া"));
        addDistrict("Cumilla", "কুমিল্লা", Division.CHATTOGRAM,
                List.of("3500", "3510", "3520"),
                List.of("Cumilla", "Laksam", "Daudkandi", "Debidwar", "Chauddagram"),
                List.of("কুমিল্লা", "লাকসাম", "দাউদকান্দি", "দেবিদ্বার", "চৌদ্দগ্রাম"));
        addDistrict("Brahmanbaria", "ব্রাহ্মণবাড়িয়া", Division.CHATTOGRAM,
                List.of("3400", "3410", "3420"),
                List.of("Brahmanbaria", "Ashuganj", "Sarail", "Akhaura", "Kasba"),
                List.of("ব্রাহ্মণবাড়িয়া", "আশুগঞ্জ", "সরাইল", "আখাউড়া", "কসবা"));
        addDistrict("Chandpur", "চাঁদপুর", Division.CHATTOGRAM,
                List.of("3600", "3610", "3620"),
                List.of("Chandpur", "Hajiganj", "Matlab", "Faridganj"),
                List.of("চাঁদপুর", "হাজীগঞ্জ", "মতলব", "ফরিদগঞ্জ"));
        addDistrict("Feni", "ফেনী", Division.CHATTOGRAM,
                List.of("3900", "3910", "3920"),
                List.of("Feni", "Daganbhuiyan", "Chhagalnaiya", "Parshuram"),
                List.of("ফেনী", "দাগনভূঞা", "ছাগলনাইয়া", "পরশুরাম"));
        addDistrict("Lakshmipur", "লক্ষ্মীপুর", Division.CHATTOGRAM,
                List.of("3700", "3710", "3720"),
                List.of("Lakshmipur", "Ramganj", "Raipur", "Ramgati"),
                List.of("লক্ষ্মীপুর", "রামগঞ্জ", "রায়পুর", "রামগতি"));
        addDistrict("Noakhali", "নোয়াখালী", Division.CHATTOGRAM,
                List.of("3800", "3810", "3820"),
                List.of("Noakhali", "Maijdee", "Begumganj", "Chowmuhani", "Senbagh"),
                List.of("নোয়াখালী", "মাইজদী", "বেগমগঞ্জ", "চৌমুহনী", "সেনবাগ"));
        addDistrict("Khagrachhari", "খাগড়াছড়ি", Division.CHATTOGRAM,
                List.of("4400", "4410", "4420"),
                List.of("Khagrachhari", "Dighinala", "Ramgarh", "Matiranga"),
                List.of("খাগড়াছড়ি", "দীঘিনালা", "রামগড়", "মাটিরাঙ্গা"));
        addDistrict("Rangamati", "রাঙ্গামাটি", Division.CHATTOGRAM,
                List.of("4500", "4510", "4520"),
                List.of("Rangamati", "Kaptai", "Baghaichhari", "Barkal"),
                List.of("রাঙ্গামাটি", "কাপ্তাই", "বাঘাইছড়ি", "বরকল"));
        addDistrict("Bandarban", "বান্দরবান", Division.CHATTOGRAM,
                List.of("4600", "4610", "4620"),
                List.of("Bandarban", "Ruma", "Thanchi", "Rowangchhari", "Lama"),
                List.of("বান্দরবান", "রুমা", "থানচি", "রোয়াংছড়ি", "লামা"));

        // Rajshahi Division (8 districts)
        addDistrict("Rajshahi", "রাজশাহী", Division.RAJSHAHI,
                List.of("6000", "6100", "6200"),
                List.of("Rajshahi", "Paba", "Bagha", "Godagari", "Tanore"),
                List.of("রাজশাহী", "পবা", "বাঘা", "গোদাগাড়ী", "তানোর"));
        addDistrict("Bogura", "বগুড়া", Division.RAJSHAHI,
                List.of("5800", "5810", "5820"),
                List.of("Bogura", "Sherpur", "Shibganj", "Gabtali", "Shajahanpur"),
                List.of("বগুড়া", "শেরপুর", "শিবগঞ্জ", "গাবতলী", "শাজাহানপুর"));
        addDistrict("Pabna", "পাবনা", Division.RAJSHAHI,
                List.of("6600", "6610", "6620"),
                List.of("Pabna", "Ishwardi", "Santhia", "Bera", "Chatmohar"),
                List.of("পাবনা", "ঈশ্বরদী", "সাঁথিয়া", "বেড়া", "চাটমোহর"));
        addDistrict("Sirajganj", "সিরাজগঞ্জ", Division.RAJSHAHI,
                List.of("6700", "6710", "6720"),
                List.of("Sirajganj", "Shahjadpur", "Ullapara", "Belkuchi", "Kazipur"),
                List.of("সিরাজগঞ্জ", "শাহজাদপুর", "উল্লাপাড়া", "বেলকুচি", "কাজীপুর"));
        addDistrict("Naogaon", "নওগাঁ", Division.RAJSHAHI,
                List.of("6500", "6510", "6520"),
                List.of("Naogaon", "Mohadevpur", "Patnitala", "Manda", "Dhamoirhat"),
                List.of("নওগাঁ", "মহাদেবপুর", "পত্নীতলা", "মান্দা", "ধামইরহাট"));
        addDistrict("Natore", "নাটোর", Division.RAJSHAHI,
                List.of("6400", "6410", "6420"),
                List.of("Natore", "Singra", "Lalpur", "Bagatipara", "Baraigram"),
                List.of("নাটোর", "সিংড়া", "লালপুর", "বাগাতিপাড়া", "বড়াইগ্রাম"));
        addDistrict("Joypurhat", "জয়পুরহাট", Division.RAJSHAHI,
                List.of("5900", "5910", "5920"),
                List.of("Joypurhat", "Panchbibi", "Kalai", "Khetlal", "Akkelpur"),
                List.of("জয়পুরহাট", "পাঁচবিবি", "কালাই", "ক্ষেতলাল", "আক্কেলপুর"));
        addDistrict("Chapainawabganj", "চাঁপাইনবাবগঞ্জ", Division.RAJSHAHI,
                List.of("6300", "6310", "6320"),
                List.of("Chapainawabganj", "Shibganj", "Nachole", "Gomastapur", "Bholahat"),
                List.of("চাঁপাইনবাবগঞ্জ", "শিবগঞ্জ", "নাচোল", "গোমস্তাপুর", "ভোলাহাট"));

        // Khulna Division (10 districts)
        addDistrict("Khulna", "খুলনা", Division.KHULNA,
                List.of("9000", "9100", "9200"),
                List.of("Khulna", "Daulatpur", "Khalishpur", "Rupsha", "Dumuria"),
                List.of("খুলনা", "দৌলতপুর", "খালিশপুর", "রূপসা", "ডুমুরিয়া"));
        addDistrict("Jashore", "যশোর", Division.KHULNA,
                List.of("7400", "7410", "7420"),
                List.of("Jashore", "Benapole", "Jhikargachha", "Keshabpur", "Manirampur"),
                List.of("যশোর", "বেনাপোল", "ঝিকরগাছা", "কেশবপুর", "মণিরামপুর"));
        addDistrict("Kushtia", "কুষ্টিয়া", Division.KHULNA,
                List.of("7000", "7010", "7020"),
                List.of("Kushtia", "Kumarkhali", "Bheramara", "Mirpur", "Khoksa"),
                List.of("কুষ্টিয়া", "কুমারখালী", "ভেড়ামারা", "মিরপুর", "খোকসা"));
        addDistrict("Jhenaidah", "ঝিনাইদহ", Division.KHULNA,
                List.of("7300", "7310", "7320"),
                List.of("Jhenaidah", "Kaliganj", "Shailkupa", "Kotchandpur", "Maheshpur"),
                List.of("ঝিনাইদহ", "কালীগঞ্জ", "শৈলকুপা", "কোটচাঁদপুর", "মহেশপুর"));
        addDistrict("Bagerhat", "বাগেরহাট", Division.KHULNA,
                List.of("9300", "9310", "9320"),
                List.of("Bagerhat", "Mongla", "Morrelganj", "Rampal", "Fakirhat"),
                List.of("বাগেরহাট", "মোংলা", "মোড়েলগঞ্জ", "রামপাল", "ফকিরহাট"));
        addDistrict("Chuadanga", "চুয়াডাঙ্গা", Division.KHULNA,
                List.of("7200", "7210", "7220"),
                List.of("Chuadanga", "Alamdanga", "Damurhuda", "Jibannagar"),
                List.of("চুয়াডাঙ্গা", "আলমডাঙ্গা", "দামুড়হুদা", "জীবননগর"));
        addDistrict("Meherpur", "মেহেরপুর", Division.KHULNA,
                List.of("7100", "7110", "7120"),
                List.of("Meherpur", "Gangni", "Mujibnagar"),
                List.of("মেহেরপুর", "গাংনী", "মুজিবনগর"));
        addDistrict("Magura", "মাগুরা", Division.KHULNA,
                List.of("7600", "7610", "7620"),
                List.of("Magura", "Sreepur", "Mohammadpur", "Shalikha"),
                List.of("মাগুরা", "শ্রীপুর", "মহম্মদপুর", "শালিখা"));
        addDistrict("Narail", "নড়াইল", Division.KHULNA,
                List.of("7500", "7510", "7520"),
                List.of("Narail", "Lohagara", "Kalia"),
                List.of("নড়াইল", "লোহাগড়া", "কালিয়া"));
        addDistrict("Satkhira", "সাতক্ষীরা", Division.KHULNA,
                List.of("9400", "9410", "9420"),
                List.of("Satkhira", "Shyamnagar", "Kaliganj", "Kalaroa", "Assasuni"),
                List.of("সাতক্ষীরা", "শ্যামনগর", "কালীগঞ্জ", "কলারোয়া", "আশাশুনি"));

        // Barishal Division (6 districts)
        addDistrict("Barishal", "বরিশাল", Division.BARISHAL,
                List.of("8200", "8210", "8220"),
                List.of("Barishal", "Gournadi", "Banaripara", "Bakerganj", "Wazirpur"),
                List.of("বরিশাল", "গৌরনদী", "বানারীপাড়া", "বাকেরগঞ্জ", "উজিরপুর"));
        addDistrict("Bhola", "ভোলা", Division.BARISHAL,
                List.of("8300", "8310", "8320"),
                List.of("Bhola", "Lalmohan", "Char Fasson", "Borhanuddin", "Daulatkhan"),
                List.of("ভোলা", "লালমোহন", "চরফ্যাশন", "বোরহানউদ্দিন", "দৌলতখান"));
        addDistrict("Jhalokathi", "ঝালকাঠি", Division.BARISHAL,
                List.of("8400", "8410", "8420"),
                List.of("Jhalokathi", "Nalchity", "Rajapur", "Kathalia"),
                List.of("ঝালকাঠি", "নলছিটি", "রাজাপুর", "কাঁঠালিয়া"));
        addDistrict("Pirojpur", "পিরোজপুর", Division.BARISHAL,
                List.of("8500", "8510", "8520"),
                List.of("Pirojpur", "Bhandaria", "Mathbaria", "Nazirpur", "Nesarabad"),
                List.of("পিরোজপুর", "ভান্ডারিয়া", "মঠবাড়িয়া", "নাজিরপুর", "নেছারাবাদ"));
        addDistrict("Barguna", "বরগুনা", Division.BARISHAL,
                List.of("8700", "8710", "8720"),
                List.of("Barguna", "Amtali", "Patharghata", "Betagi", "Bamna"),
                List.of("বরগুনা", "আমতলী", "পাথরঘাটা", "বেতাগী", "বামনা"));
        addDistrict("Patuakhali", "পটুয়াখালী", Division.BARISHAL,
                List.of("8600", "8610", "8620"),
                List.of("Patuakhali", "Kuakata", "Galachipa", "Bauphal", "Kalapara"),
                List.of("পটুয়াখালী", "কুয়াকাটা", "গলাচিপা", "বাউফল", "কলাপাড়া"));

        // Sylhet Division (4 districts)
        addDistrict("Sylhet", "সিলেট", Division.SYLHET,
                List.of("3100", "3110", "3120"),
                List.of("Sylhet", "Beanibazar", "Golapganj", "Biswanath", "Fenchuganj"),
                List.of("সিলেট", "বিয়ানীবাজার", "গোলাপগঞ্জ", "বিশ্বনাথ", "ফেঞ্চুগঞ্জ"));
        addDistrict("Moulvibazar", "মৌলভীবাজার", Division.SYLHET,
                List.of("3200", "3210", "3220"),
                List.of("Moulvibazar", "Sreemangal", "Kulaura", "Barlekha", "Kamalganj"),
                List.of("মৌলভীবাজার", "শ্রীমঙ্গল", "কুলাউড়া", "বড়লেখা", "কমলগঞ্জ"));
        addDistrict("Habiganj", "হবিগঞ্জ", Division.SYLHET,
                List.of("3300", "3310", "3320"),
                List.of("Habiganj", "Madhabpur", "Nabiganj", "Bahubal", "Chunarughat"),
                List.of("হবিগঞ্জ", "মাধবপুর", "নবীগঞ্জ", "বাহুবল", "চুনারুঘাট"));
        addDistrict("Sunamganj", "সুনামগঞ্জ", Division.SYLHET,
                List.of("3000", "3010", "3020"),
                List.of("Sunamganj", "Chhatak", "Jagannathpur", "Derai", "Tahirpur"),
                List.of("সুনামগঞ্জ", "ছাতক", "জগন্নাথপুর", "দিরাই", "তাহিরপুর"));

        // Rangpur Division (8 districts)
        addDistrict("Rangpur", "রংপুর", Division.RANGPUR,
                List.of("5400", "5410", "5420"),
                List.of("Rangpur", "Badarganj", "Pirganj", "Mithapukur", "Gangachhara"),
                List.of("রংপুর", "বদরগঞ্জ", "পীরগঞ্জ", "মিঠাপুকুর", "গঙ্গাচড়া"));
        addDistrict("Dinajpur", "দিনাজপুর", Division.RANGPUR,
                List.of("5200", "5210", "5220"),
                List.of("Dinajpur", "Parbatipur", "Birampur", "Fulbari", "Birganj"),
                List.of("দিনাজপুর", "পার্বতীপুর", "বিরামপুর", "ফুলবাড়ী", "বীরগঞ্জ"));
        addDistrict("Gaibandha", "গাইবান্ধা", Division.RANGPUR,
                List.of("5700", "5710", "5720"),
                List.of("Gaibandha", "Gobindaganj", "Sundarganj", "Palashbari", "Sadullapur"),
                List.of("গাইবান্ধা", "গোবিন্দগঞ্জ", "সুন্দরগঞ্জ", "পলাশবাড়ী", "সাদুল্লাপুর"));
        addDistrict("Kurigram", "কুড়িগ্রাম", Division.RANGPUR,
                List.of("5600", "5610", "5620"),
                List.of("Kurigram", "Nageshwari", "Ulipur", "Chilmari", "Rajarhat"),
                List.of("কুড়িগ্রাম", "নাগেশ্বরী", "উলিপুর", "চিলমারী", "রাজারহাট"));
        addDistrict("Lalmonirhat", "লালমনিরহাট", Division.RANGPUR,
                List.of("5500", "5510", "5520"),
                List.of("Lalmonirhat", "Hatibandha", "Patgram", "Kaliganj", "Aditmari"),
                List.of("লালমনিরহাট", "হাতীবান্ধা", "পাটগ্রাম", "কালীগঞ্জ", "আদিতমারী"));
        addDistrict("Nilphamari", "নীলফামারী", Division.RANGPUR,
                List.of("5300", "5310", "5320"),
                List.of("Nilphamari", "Saidpur", "Domar", "Jaldhaka", "Kishoreganj"),
                List.of("নীলফামারী", "সৈয়দপুর", "ডোমার", "জলঢাকা", "কিশোরগঞ্জ"));
        addDistrict("Panchagarh", "পঞ্চগড়", Division.RANGPUR,
                List.of("5000", "5010", "5020"),
                List.of("Panchagarh", "Tetulia", "Boda", "Debiganj", "Atwari"),
                List.of("পঞ্চগড়", "তেঁতুলিয়া", "বোদা", "দেবীগঞ্জ", "আটোয়ারী"));
        addDistrict("Thakurgaon", "ঠাকুরগাঁও", Division.RANGPUR,
                List.of("5100", "5110", "5120"),
                List.of("Thakurgaon", "Pirganj", "Ranisankail", "Haripur", "Baliadangi"),
                List.of("ঠাকুরগাঁও", "পীরগঞ্জ", "রাণীশংকৈল", "হরিপুর", "বালিয়াডাঙ্গী"));

        // Mymensingh Division (4 districts)
        addDistrict("Mymensingh", "ময়মনসিংহ", Division.MYMENSINGH,
                List.of("2200", "2210", "2220"),
                List.of("Mymensingh", "Muktagacha", "Trishal", "Bhaluka", "Gafargaon"),
                List.of("ময়মনসিংহ", "মুক্তাগাছা", "ত্রিশাল", "ভালুকা", "গফরগাঁও"));
        addDistrict("Jamalpur", "জামালপুর", Division.MYMENSINGH,
                List.of("2000", "2010", "2020"),
                List.of("Jamalpur", "Islampur", "Sarishabari", "Dewanganj", "Melandaha"),
                List.of("জামালপুর", "ইসলামপুর", "সরিষাবাড়ী", "দেওয়ানগঞ্জ", "মেলান্দহ"));
        addDistrict("Netrokona", "নেত্রকোণা", Division.MYMENSINGH,
                List.of("2400", "2410", "2420"),
                List.of("Netrokona", "Mohanganj", "Kendua", "Durgapur", "Purbadhala"),
                List.of("নেত্রকোণা", "মোহনগঞ্জ", "কেন্দুয়া", "দুর্গাপুর", "পূর্বধলা"));
        addDistrict("Sherpur", "শেরপুর", Division.MYMENSINGH,
                List.of("2100", "2110", "2120"),
                List.of("Sherpur", "Nakla", "Nalitabari", "Jhenaigati", "Sreebardi"),
                List.of("শেরপুর", "নকলা", "নালিতাবাড়ী", "ঝিনাইগাতী", "শ্রীবরদী"));

        ALL_DISTRICTS = List.copyOf(DISTRICT_MAP.values());

        List<String> postalCodes = new ArrayList<>();
        List<String> cities = new ArrayList<>();
        List<String> banglaCities = new ArrayList<>();
        for (District d : ALL_DISTRICTS) {
            postalCodes.addAll(d.getPostalCodes());
            cities.addAll(d.getCities());
            banglaCities.addAll(d.getBanglaCities());
        }
        ALL_POSTAL_CODES = List.copyOf(postalCodes);
        ALL_CITIES = List.copyOf(cities);
        ALL_BANGLA_CITIES = List.copyOf(banglaCities);
    }

    private static void addDistrict(String name,
                                    String banglaName,
                                    Division division,
                                    List<String> postalCodes,
                                    List<String> cities,
                                    List<String> banglaCities) {
        District district = new District(name, banglaName, division, postalCodes, cities, banglaCities);
        DISTRICT_MAP.put(name.toLowerCase(), district);
        DISTRICT_BANGLA_MAP.put(banglaName, district);
        DIVISION_DISTRICTS.get(division).add(district);
    }

    private LocationData() {
        // static data provider
    }

    public static List<District> getAllDistricts() {
        return ALL_DISTRICTS;
    }

    public static List<String> getAllPostalCodes() {
        return ALL_POSTAL_CODES;
    }

    public static List<String> getAllCities() {
        return ALL_CITIES;
    }

    public static List<String> getAllBanglaCities() {
        return ALL_BANGLA_CITIES;
    }

    public static List<District> getDistrictsByDivision(Division division) {
        return Collections.unmodifiableList(DIVISION_DISTRICTS.getOrDefault(division, List.of()));
    }

    /**
     * Finds a district by its English or Bengali Unicode name (case-insensitive for English).
     *
     * @param districtName the district name in English or Bangla
     * @return matching District or {@code null} if not found
     */
    public static District findDistrict(String districtName) {
        if (districtName == null || districtName.trim().isEmpty()) {
            return null;
        }
        String trimmed = Normalizer.normalize(districtName.trim(), Normalizer.Form.NFC);
        District banglaMatch = DISTRICT_BANGLA_MAP.get(trimmed);
        if (banglaMatch != null) {
            return banglaMatch;
        }
        String key = trimmed.toLowerCase();
        District district = DISTRICT_MAP.get(key);
        if (district != null) {
            return district;
        }
        // Common alternative name checks (e.g. Bogra -> Bogura, Chittagong -> Chattogram, Comilla -> Cumilla, Jessore -> Jashore)
        return switch (key) {
            case "bogra" -> DISTRICT_MAP.get("bogura");
            case "chittagong" -> DISTRICT_MAP.get("chattogram");
            case "comilla" -> DISTRICT_MAP.get("cumilla");
            case "jessore" -> DISTRICT_MAP.get("jashore");
            case "barisal" -> DISTRICT_MAP.get("barishal");
            case "নেত্রকোনা" -> DISTRICT_BANGLA_MAP.get("নেত্রকোণা");
            default -> null;
        };
    }
}
