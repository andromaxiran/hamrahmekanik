package com.example.data.knowledge

data class EmergencyServiceNumber(
    val id: String,
    val titleFa: String,
    val subtitleFa: String,
    val phoneNumber: String
)

enum class RepairSpecialty(val id: String, val titleFa: String, val handlesFa: String, val tipFa: String) {
    MECHANIC(
        id = "MECHANIC",
        titleFa = "مکانیک موتور و گیربکس",
        handlesFa = "تسمه تایم، واشر سرسیلندر، صفحه کلاچ، نشتی آب و روغن، تنظیم موتور",
        tipFa = "پیش از تعمیر اساسی، حتماً هزینه اجرت و قطعات را شفاف استعلام بگیرید و قطعات تعویضی را تحویل بگیرید."
    ),
    ELECTRICAL(
        id = "ELECTRICAL",
        titleFa = "باطری‌سازی، برق و دیاگ انژکتور",
        handlesFa = "دینام، استارت، باتری، سنسورها، شمع و کوئل، شستشوی انژکتور و رله‌ها",
        tipFa = "در خطاهای چراغ چک، علاوه بر پاک کردن خطا، رفع علت ریشه‌ای کد خطا را درخواست کنید."
    ),
    SUSPENSION(
        id = "SUSPENSION",
        titleFa = "جلوبندی‌سازی و میزان فرمان",
        handlesFa = "پلوس، سیبک، موج‌گیر، کمک‌فنر، بلبرینگ چرخ، جعبه فرمان و بالانس",
        tipFa = "پس از هر تعمیر جلوبندی یا تعویض لاستیک، تنظیم میزان فرمان لیزری برای جلوگیری از لاستیک‌سایی ضروری است."
    ),
    OIL_TIRE(
        id = "OIL_TIRE",
        titleFa = "تعویض روغنی، فیلتر و آپاراتی",
        handlesFa = "تعویض روغن موتور و گیربکس، فیلتر هوا/روغن/بنزین/کابین، پنچرگیری و تنظیم باد",
        tipFa = "گرانروی و استاندارد API روغن را دقیقاً مطابق جدول مشخصات فنی خودرو انتخاب کنید."
    ),
    BODY_PAINT(
        id = "BODY_PAINT",
        titleFa = "صافکاری، قفل و شیشه",
        handlesFa = "تعمیر بدنه، قفل درب، بالابر شیشه و رگلاژ درب‌ها",
        tipFa = "برای خرابی رگولاتور شیشه یا قفل مرکزی، ابتدا فیوزهای مربوطه را بررسی نمایید."
    );

    companion object {
        fun fromId(id: String): RepairSpecialty =
            entries.firstOrNull { it.id == id } ?: MECHANIC
    }
}

object ServiceDirectoryCatalog {
    val emergencyNumbers: List<EmergencyServiceNumber> = listOf(
        EmergencyServiceNumber(
            id = "em_141",
            titleFa = "مرکز مدیریت راه‌های کشور",
            subtitleFa = "وضعیت جاده‌ها، ترافیک و امداد بین‌شهری",
            phoneNumber = "141"
        ),
        EmergencyServiceNumber(
            id = "em_110",
            titleFa = "پلیس راهور و فوریت‌ها",
            subtitleFa = "گزارش تصادف و حوادث جاده‌ای",
            phoneNumber = "110"
        ),
        EmergencyServiceNumber(
            id = "em_115",
            titleFa = "اورژانس پیش‌بیمارستانی",
            subtitleFa = "فوریت‌های پزشکی در تصادفات",
            phoneNumber = "115"
        ),
        EmergencyServiceNumber(
            id = "em_125",
            titleFa = "آتش‌نشانی و امداد و نجات",
            subtitleFa = "آتش‌سوزی خودرو یا نشت شدید سوخت",
            phoneNumber = "125"
        )
    )
}
