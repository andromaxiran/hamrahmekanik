package com.example.data.knowledge

import com.example.domain.model.ObdCodeInfo
import com.example.domain.model.SafetyUrgency

object ObdCatalog {
    val codes: List<ObdCodeInfo> = listOf(
        ObdCodeInfo(
            code = "P0300",
            titleFa = "خطای احتراق ناقص تصادفی در سیلندرها (میس‌فایر)",
            descriptionFa = "احتراق در یک یا چند سیلندر به‌درستی انجام نمی‌شود که باعث لرزش موتور، ریپ زدن و افت شتاب می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی شمع یا وایر", "ضعیف شدن کوئل دوبل یا مدادی", "کثیفی سوزن انژکتور", "کم شدن فشار پمپ بنزین"),
            affectedVehiclesFa = "رایج در پژو ۲۰۶/۲۰۷، پراید، تیبا و ال۹۰"
        ),
        ObdCodeInfo(
            code = "P0301",
            titleFa = "احتراق ناقص در سیلندر ۱",
            descriptionFa = "سیلندر شماره ۱ جرقه‌زنی یا سوخت‌رسانی کامل ندارد و موتور در دور آرام می‌لرزد.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("شمع سیلندر ۱ سوخته یا خیس", "وایر یا کوئل سیلندر ۱", "انژکتور مسدودشده سیلندر ۱"),
            affectedVehiclesFa = "تمامی خودروهای انژکتوری (به ویژه EF7 و K4M با کوئل تکی)"
        ),
        ObdCodeInfo(
            code = "P0115",
            titleFa = "خطای مدار سنسور دمای آب موتور (فشنگی آب)",
            descriptionFa = "ایسیو دمای واقعی آب را دریافت نمی‌کند؛ ممکن است فن دیر یا زود روشن شود و خودرو بد استارت بخورد.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی سنسور دمای آب (فشنگی سبز/آبی)", "قطعی یا سولفاته شدن سوکت سنسور", "اتصالی در سیم‌کشی موتور"),
            affectedVehiclesFa = "بسیار رایج در پژو ۴۰۵، پارس، ۲۰۶ و سمند"
        ),
        ObdCodeInfo(
            code = "P0120",
            titleFa = "خطای سنسور موقعیت دریچه گاز (پتانسیومتر / TPS)",
            descriptionFa = "زاویه باز شدن دریچه گاز به ایسیو درست گزارش نمی‌شود و باعث کپ کردن، گاز خوردن بی‌دلیل یا روشن شدن چراغ چک می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("کثیف شدن دریچه گاز", "خرابی پتانسیومتر دریچه گاز", "شل بودن سوکت دریچه گاز برقی"),
            affectedVehiclesFa = "پژو ۲۰۶ تیپ ۵، ۲۰۷، رانا، ساینا و دنا"
        ),
        ObdCodeInfo(
            code = "P0130",
            titleFa = "خطای مدار سنسور اکسیژن اول (قبل از کاتالیزور)",
            descriptionFa = "سنسور اکسیژن قادر به تنظیم نسبت سوخت و هوا نیست و مصرف بنزین بالا می‌رود.",
            severity = SafetyUrgency.SAFE,
            commonCausesFa = listOf("خرابی یا دوده گرفتن سنسور اکسیژن", "استفاده از بنزین بی‌کیفیت", "قطعی المنت گرم‌کن سنسور"),
            affectedVehiclesFa = "تمامی خودروهای یورو ۴ و یورو ۵"
        ),
        ObdCodeInfo(
            code = "P0171",
            titleFa = "مخلوط سوخت رقیق (هوای اضافی یا کمبود سوخت)",
            descriptionFa = "نسبت هوا به بنزین بیش از حد زیاد است؛ موتور دچار افت کشش، تک‌استارت و بالا رفتن دما می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("مکش هوا از منیفولد یا شلنگ بوستر", "ضعیف شدن پمپ بنزین یا کثیفی صافی", "خرابی سنسور مپ (MAP)"),
            affectedVehiclesFa = "پراید، تیبا، سمند EF7 و پژو"
        ),
        ObdCodeInfo(
            code = "P0172",
            titleFa = "مخلوط سوخت غنی (بنزین بیش از حد)",
            descriptionFa = "پاشش سوخت بیشتر از مقدار استاندارد است؛ بوی بنزین خام، دود سیاه و افزایش مصرف سوخت مشاهده می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی رگولاتور فشار سوخت یا انژکتور چکه کن", "خطای سنسور دمای آب یا اکسیژن", "گرفتگی شدید فیلتر هوا"),
            affectedVehiclesFa = "پژو ۴۰۵/پارس XU7 و پراید"
        ),
        ObdCodeInfo(
            code = "P0335",
            titleFa = "خطای سنسور دور موتور (سنسور میل‌لنگ)",
            descriptionFa = "ایسیو سیگنال چرخش میل‌لنگ را نمی‌بیند؛ خودرو استارت می‌خورد ولی روشن نمی‌شود یا در حرکت خاموش می‌شود.",
            severity = SafetyUrgency.CRITICAL,
            commonCausesFa = listOf("خرابی سنسور دور موتور", "کثیفی براده روی نوک سنسور", "قطعی سیم یا شل بودن سوکت روی پوسته گیربکس"),
            affectedVehiclesFa = "بسیار شایع در ال۹۰، تیبا، ساینا و پژو ۲۰۶"
        ),
        ObdCodeInfo(
            code = "P0340",
            titleFa = "خطای سنسور موقعیت میل‌بادامک (سنسور اکسل)",
            descriptionFa = "تشخیص زمان‌بندی دقیق سوپاپ‌ها دچار اختلال شده است؛ ممکن است استارت طولانی شود و مصرف بالا برود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی سنسور میل‌بادامک", "تنظیم نبودن تایم تسمه تایم", "مشکل سوکت سنسور"),
            affectedVehiclesFa = "سمند EF7، دنا و پژو ۲۰۶ TU5"
        ),
        ObdCodeInfo(
            code = "P0420",
            titleFa = "کاهش کارایی مبدل کاتالیزور",
            descriptionFa = "کاتالیزور دیگر آلایندگی گازهای اگزوز را به‌خوبی تصفیه نمی‌کند و چراغ چک روشن می‌ماند.",
            severity = SafetyUrgency.SAFE,
            commonCausesFa = listOf("پایان عمر یا ذوب شدن شبکه کاتالیزور", "خرابی سنسور اکسیژن دوم", "رانندگی طولانی با خطای احتراق ناقص"),
            affectedVehiclesFa = "پژو ۲۰۶/۲۰۷، دنا، تیبا و پراید یورو ۴"
        ),
        ObdCodeInfo(
            code = "P0500",
            titleFa = "خطای سنسور سرعت خودرو (کیلومتر)",
            descriptionFa = "سرعت خودرو به ایسیو و صفحه آمپر نمی‌رسد؛ عقربه سرعت می‌افتد و هنگام تعویض دنده یا ترمز موتور خاموش می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی سنسور سرعت روی گیربکس", "خوردگی دنده پلاستیکی کیلومتر", "قطع شدن سیم سوکت سنسور"),
            affectedVehiclesFa = "شایع در پژو ۴۰۵، سمند، پراید و تیبا"
        ),
        ObdCodeInfo(
            code = "P0505",
            titleFa = "خطای سیستم کنترل دور آرام (استپرموتور)",
            descriptionFa = "تنظیم هوای دور آرام مختل شده و دور موتور در حالت درجا نوسان شدید دارد یا با گرفتن کولر خاموش می‌شود.",
            severity = SafetyUrgency.SAFE,
            commonCausesFa = listOf("کثیف شدن یا سوختن استپرموتور", "گرفتگی مجرای دور آرام دریچه گاز", "مکش هوای کاذب"),
            affectedVehiclesFa = "بسیار رایج در پژو XU7، پراید و تیبا"
        ),
        ObdCodeInfo(
            code = "P0562",
            titleFa = "افت ولتاژ سیستم برق خودرو",
            descriptionFa = "ولتاژ برق عبوری به ایسیو کمتر از حد مجاز است؛ چراغ باتری روشن می‌شود یا برف‌پاک‌کن و چراغ‌ها ضعیف می‌شوند.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("خرابی آفتامات یا زغال دینام", "سولفاته یا شل بودن سر باتری", "پاره یا شل شدن تسمه دینام", "باتری ضعیف"),
            affectedVehiclesFa = "تمامی خودروها"
        ),
        ObdCodeInfo(
            code = "P0230",
            titleFa = "خطای مدار اولیه رله و پمپ بنزین",
            descriptionFa = "فرمان برق به پمپ بنزین نمی‌رسد و خودرو استارت می‌خورد اما روشن نمی‌شود.",
            severity = SafetyUrgency.CRITICAL,
            commonCausesFa = listOf("خرابی رله دوبل (یا رله پمپ)", "سوختن فیوز پمپ بنزین", "عملکرد کلید قطع کن سوخت (سوییچ اینرسی)", "خرابی مغزی پمپ"),
            affectedVehiclesFa = "پراید، پژو ۴۰۵، پارس و سمند"
        ),
        ObdCodeInfo(
            code = "P0105",
            titleFa = "خطای سنسور فشار مطلق منیفولد (سنسور مپ / MAP)",
            descriptionFa = "میزان خلأ هوای ورودی اشتباه خوانده می‌شود؛ موتور بد کار می‌کند، دود سیاه می‌دهد و شتاب افت می‌کند.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("روغنی شدن یا خرابی سنسور مپ", "پارگی شلنگ رابط مپ", "قطعی سوکت"),
            affectedVehiclesFa = "پژو ۲۰۶، ۴۰۵، پراید و تیبا"
        ),
        ObdCodeInfo(
            code = "P0351",
            titleFa = "خطای مدار اولیه کوئل احتراق A",
            descriptionFa = "یک جفت از سیلندرها (معمولاً ۱ و ۴) جرقه نمی‌زنند و موتور به‌شدت می‌لرزد و قدرت ندارد.",
            severity = SafetyUrgency.CRITICAL,
            commonCausesFa = listOf("سوختن کوئل دوبل یا کوئل مدادی", "قطعی سیم فرمان کوئل از ایسیو", "اتصالی در وایر شمع"),
            affectedVehiclesFa = "پژو ۲۰۶ TU5، ال۹۰ و دنا"
        ),
        ObdCodeInfo(
            code = "C0035",
            titleFa = "خطای سنسور سرعت چرخ جلو چپ (سیستم ABS)",
            descriptionFa = "چراغ ABS روشن می‌شود و ترمز ضدقفل در چرخ آسیب‌دیده غیرفعال می‌گردد.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("کثیفی یا براده روی سنسور ABS چرخ", "قطعی سیم سنسور در چرخش فرمان", "خرابی بلبرینگ چرخ مگنت‌دار"),
            affectedVehiclesFa = "پژو ۲۰۶/۲۰۷، تیبا، ساینا، دنا و ال۹۰"
        ),
        ObdCodeInfo(
            code = "P0118",
            titleFa = "ولتاژ بالای سنسور دمای آب (قطع مدار / دمای غیرواقعی)",
            descriptionFa = "ایسیو دمای آب را بسیار سرد یا نامعتبر می‌بیند، فن دائماً روی دور تند کار می‌کند و چراغ چک روشن می‌شود.",
            severity = SafetyUrgency.CAUTION,
            commonCausesFa = listOf("قطع شدن سیم فشنگی آب", "درآمدن سوکت سنسور", "خرابی سنسور دمای آب"),
            affectedVehiclesFa = "پژو ۲۰۶، ۴۰۵، سمند و تیبا"
        )
    )
}
