package com.example.data.knowledge

import com.example.domain.model.VehiclePlatform
import com.example.domain.model.VehicleProfile

object VehicleCatalog {
    val profiles: List<VehicleProfile> = listOf(
        VehicleProfile(
            id = "general",
            nameFa = "عمومی / سایر خودروها",
            subtitleFa = "استاندارد OBD-II و سیستم‌های مشترک",
            platform = VehiclePlatform.GENERAL,
            commonQuirksFa = "عیب‌یابی استاندارد برای تمامی خودروهای سواری انژکتوری"
        ),
        VehicleProfile(
            id = "peugeot_tu5",
            nameFa = "پژو ۲۰۶ تیپ ۵ / ۲۰۷ / رانا",
            subtitleFa = "موتور TU5 شانزده سوپاپ",
            platform = VehiclePlatform.PEUGEOT_TU5,
            commonQuirksFa = "حساسیت کوئل دوبل، دریچه گاز برقی، سنسور اکسیژن و هوزینگ ترموستات"
        ),
        VehicleProfile(
            id = "peugeot_xu7",
            nameFa = "پژو ۴۰۵ / پارس / سمند XU7",
            subtitleFa = "موتور ۱۸۰۰ هشت سوپاپ",
            platform = VehiclePlatform.PEUGEOT_XU7,
            commonQuirksFa = "حساسیت واشر سرسیلندر، هواگیری مدار آب، استپرموتور و وایر شمع"
        ),
        VehicleProfile(
            id = "pride_m13",
            nameFa = "پراید (۱۳۱ / ۱۱۱ / ۱۳۲)",
            subtitleFa = "موتور M13 انژکتور / یورو ۴",
            platform = VehiclePlatform.PRIDE_M13,
            commonQuirksFa = "رله دوبل و پمپ بنزین، استپرموتور، پلوس و بلبرینگ چرخ"
        ),
        VehicleProfile(
            id = "tiba_m15",
            nameFa = "تیبا / ساینا / کوئیک",
            subtitleFa = "موتور M15",
            platform = VehiclePlatform.TIBA_M15,
            commonQuirksFa = "دسته موتور پایین، کوئل و وایر، سنسور دور موتور و تسمه دینام"
        ),
        VehicleProfile(
            id = "ef7_dena",
            nameFa = "سمند EF7 / سورن / دنا",
            subtitleFa = "موتور ملی EF7 (تنفس طبیعی و توربو)",
            platform = VehiclePlatform.EF7_SAMAND_DENA,
            commonQuirksFa = "خنک‌کن روغن، کوئل‌های تکی، شیر برقی CVVT و مدار خنک‌کاری"
        ),
        VehicleProfile(
            id = "l90_k4m",
            nameFa = "ال۹۰ / تندر ۹۰ / ساندرو",
            subtitleFa = "موتور K4M رنو",
            platform = VehiclePlatform.L90_K4M,
            commonQuirksFa = "کوئل‌های مدادی، سنسور دور موتور (فلایویل) و نشتی گردگیر پلوس"
        )
    )

    fun findById(id: String?): VehicleProfile =
        profiles.firstOrNull { it.id == id } ?: profiles.first()
}
