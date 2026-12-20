package com.example.data.knowledge

import com.example.domain.model.DiagnosisCause
import com.example.domain.model.SafetyUrgency
import com.example.domain.model.SymptomCategory
import com.example.domain.model.VehiclePlatform

object DiagnosticCausesCatalog {
    val causes: List<DiagnosisCause> = listOf(
        // ==================== STARTING ====================
        DiagnosisCause(
            id = "weak_battery_terminals",
            category = SymptomCategory.STARTING,
            titleFa = "ضعف باتری یا سولفاته شدن سر باتری‌ها",
            summaryFa = "ولتاژ باتری برای چرخاندن استارت کافی نیست یا اتصال قطب‌ها دچار سولفاتگی و شل‌شدگی است.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "چراغ سقف و نور بالا را هنگام استارت بررسی کنید؛ کم‌نور شدن شدید نشانه ضعف باتری است.",
                "بست‌های مثبت و منفی باتری را از نظر شل بودن یا پودر سفید سولفاته تکان دهید و تمیز کنید.",
                "در صورت دسترسی به باتری کمکی، با کابل مناسب استارت بزنید."
            ),
            mechanicActionFa = "تست سلامت باتری و دینام (بررسی ولتاژ شارژ حدود ۱۴ ولت).",
            relatedObdCodes = listOf("P0562"),
            platformBoosts = mapOf(VehiclePlatform.GENERAL to 5),
            keywords = listOf("باتری", "تق تق استارت", "روشن نمیشه", "سولفاته", "استارت ضعیف")
        ),
        DiagnosisCause(
            id = "starter_motor_solenoid",
            category = SymptomCategory.STARTING,
            titleFa = "خرابی اتوماتیک استارت یا ذغال‌های استارت",
            summaryFa = "باتری سالم است و برق پشت آمپر کامل می‌آید، اما استارت فقط یک صدای تیک می‌دهد یا نمی‌چرخد.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "اگر با تکرار سوئیچ یا تکان دادن خودرو در دنده، یک‌باره استارت خورد، ذغال استارت تمام شده است.",
                "اتصال سیم تحریک نازک روی استارت را چک کنید که در جای خود محکم باشد."
            ),
            mechanicActionFa = "سرویس استارت، تعویض ذغال یا اتوماتیک استارت توسط باطری‌ساز.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 8, VehiclePlatform.PRIDE_M13 to 8),
            keywords = listOf("تیک تیک", "استارت نمیخوره", "اتوماتیک استارت", "ذغال استارت")
        ),
        DiagnosisCause(
            id = "fuel_pump_or_relay",
            category = SymptomCategory.STARTING,
            titleFa = "خرابی پمپ بنزین، رله دوبل یا کلید قطع‌کن سوخت",
            summaryFa = "موتور استارت می‌خورد اما بنزین به ریل سوخت نمی‌رسد و خودرو روشن نمی‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "هنگام باز کردن سوئیچ (پله قبل از استارت)، گوش دهید آیا صدای ویز کوتاه پمپ از زیر صندلی عقب می‌آید یا خیر.",
                "کلید قرمز/مشکی قطع‌کن سوخت (اینرسی) داخل کاپوت را فشار دهید (به ویژه پس از افتادن در چاله).",
                "فیوز پمپ بنزین داخل جعبه فیوز را بررسی کنید."
            ),
            mechanicActionFa = "تست فشار پمپ بنزین، تعویض رله دوبل یا مغزی پمپ بنزین.",
            relatedObdCodes = listOf("P0230"),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 16, VehiclePlatform.PEUGEOT_XU7 to 14),
            keywords = listOf("پمپ بنزین", "رله دوبل", "استارت میخوره روشن نمیشه", "سوییچ اینرسی")
        ),
        DiagnosisCause(
            id = "crankshaft_sensor",
            category = SymptomCategory.STARTING,
            titleFa = "خرابی سنسور دور موتور (سنسور میل‌لنگ / TDC)",
            summaryFa = "ایسیو چرخش موتور را تشخیص نمی‌دهد؛ در نتیجه جرقه و پاشش سوخت قطع می‌شود و خودرو مخصوصاً در حالت گرم روشن نمی‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "اگر هنگام استارت زدن، عقربه دور موتور اصلاً تکان نمی‌خورد، احتمال خرابی سنسور دور موتور بالاست.",
                "در خودروهایی مثل ال۹۰ و تیبا، پس از ۱۵ دقیقه خنک شدن موتور ممکن است موقتاً روشن شود."
            ),
            mechanicActionFa = "تمیزکاری براده‌ها یا تعویض سنسور دور موتور و بررسی سوکت روی پوسته گیربکس.",
            relatedObdCodes = listOf("P0335"),
            platformBoosts = mapOf(VehiclePlatform.L90_K4M to 18, VehiclePlatform.TIBA_M15 to 14, VehiclePlatform.PEUGEOT_TU5 to 10),
            keywords = listOf("سنسور دور موتور", "میل لنگ", "داغ روشن نمیشه", "خاموشی ناگهانی")
        ),
        DiagnosisCause(
            id = "immobilizer_key_fault",
            category = SymptomCategory.STARTING,
            titleFa = "اختلال ایموبیلایزر (ضد سرقت) یا چیپ سوئیچ",
            summaryFa = "کد کلید توسط آنتن دور مغزی سوئیچ خوانده نمی‌شود و چراغ ایموبیلایزر سریع چشمک می‌زند.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "با کلید زاپاس خودرو استارت بزنید تا از سلامت چیپ کلید اصلی مطمئن شوید.",
                "سوئیچ را ببندید، ۳۰ ثانیه صبر کنید و ریموت‌های اضافی یا تگ فلزی نزدیک سوئیچ را دور کنید."
            ),
            mechanicActionFa = "تعریف مجدد کلید با دستگاه دیاگ یا بررسی آنتن ترانسپوندر دور سوئیچ.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 10, VehiclePlatform.EF7_SAMAND_DENA to 10),
            keywords = listOf("ایموبیلایزر", "ضد سرقت", "سوئیچ", "چراغ کلید")
        ),
        DiagnosisCause(
            id = "cold_start_temp_sensor",
            category = SymptomCategory.STARTING,
            titleFa = "خرابی فشنگی آب یا کثیفی استپرموتور (تک‌استارت صبحگاهی)",
            summaryFa = "در استارت سرد صبحگاهی مخلوط سوخت و هوا تنظیم نیست و خودرو با چند استارت یا گاز دادن روشن می‌شود.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "توجه کنید آیا با کمی گاز نگه داشتن خودرو روشن می‌ماند یا بلافاصله خاموش می‌شود.",
                "اگر فن رادیاتور در موتور سرد فوراً روشن شد، فشنگی آب خراب است."
            ),
            mechanicActionFa = "شستشوی دریچه گاز و استپرموتور یا تعویض سنسور دمای آب.",
            relatedObdCodes = listOf("P0115", "P0505"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 14, VehiclePlatform.PRIDE_M13 to 12),
            keywords = listOf("تک استارت", "استارت سرد", "صبح روشن نمیشه", "فشنگی آب", "استپرموتور")
        ),

        // ==================== SOUNDS ====================
        DiagnosisCause(
            id = "belt_squeal_tensioner",
            category = SymptomCategory.SOUNDS,
            titleFa = "لغزش یا فرسودگی تسمه دینام و بلبرینگ هرزگرد",
            summaryFa = "صدای جیرجیر یا سوت تیز مخصوصاً در صبح‌های سرد، هنگام چرخاندن فرمان یا روشن کردن کولر شنیده می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "با موتور خاموش، تسمه دینام را از نظر ترک‌خوردگی، ریش‌ریش شدن یا شل بودن بررسی کنید.",
                "اگر با روشن کردن چراغ‌ها یا کولر صدا شدیدتر شد، تسمه دینام در حال لغزش است."
            ),
            mechanicActionFa = "تنظیم سفتی یا تعویض تسمه دینام و بررسی بلبرینگ‌های هرزگرد و سفت‌کن.",
            relatedObdCodes = listOf("P0562"),
            platformBoosts = mapOf(VehiclePlatform.TIBA_M15 to 12, VehiclePlatform.PEUGEOT_TU5 to 10),
            keywords = listOf("سوت", "جیرجیر", "تسمه دینام", "هرزگرد", "صدای موتور")
        ),
        DiagnosisCause(
            id = "timing_belt_roller_noise",
            category = SymptomCategory.SOUNDS,
            titleFa = "خرابی بلبرینگ تایم یا واترپمپ (صدای ساییدگی از قاب تایم)",
            summaryFa = "صدای خرخر یا زوزه متغیر با دور موتور از سمت قاب تسمه تایم می‌آید و خطر پاره شدن تسمه تایم وجود دارد.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "کارکرد تسمه تایم را بررسی کنید (معمولاً هر ۵۰ تا ۶۰ هزار کیلومتر).",
                "به هیچ وجه به موتور گاز شدید ندهید و خودرو را سریع به مکانیک برسانید."
            ),
            mechanicActionFa = "بازدید فوری قاب تسمه تایم، تعویض کیت تسمه تایم، بلبرینگ‌ها و واترپمپ.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 14, VehiclePlatform.EF7_SAMAND_DENA to 12),
            keywords = listOf("تسمه تایم", "بلبرینگ تایم", "خرخر", "واترپمپ")
        ),
        DiagnosisCause(
            id = "cv_joint_click",
            category = SymptomCategory.SOUNDS,
            titleFa = "خرابی سرپلوس (صدای تق‌تق هنگام دور زدن)",
            summaryFa = "هنگام چرخاندن کامل فرمان و حرکت (به‌ویژه در دنده یک یا عقب)، صدای تق‌تق پیوسته از چرخ‌های جلو شنیده می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "فرمان را تا انتها بچرخانید و پشت لاستیک جلو را نگاه کنید؛ پاره بودن گردگیر پلوس و پاشیدن گریس نشانه قطعی است.",
                "از تیک‌اف و شتاب‌گیری با فرمان چرخیده خودداری کنید."
            ),
            mechanicActionFa = "تعویض سرپلوس سمت صدادار و تعویض گردگیر پلوس با گریس‌کاری استاندارد.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 15, VehiclePlatform.PEUGEOT_XU7 to 10, VehiclePlatform.L90_K4M to 10),
            keywords = listOf("تق تق", "پلوس", "سرپلوس", "دور زدن", "گردگیر")
        ),
        DiagnosisCause(
            id = "suspension_knock_bushing",
            category = SymptomCategory.SOUNDS,
            titleFa = "خرابی سیبک، موج‌گیر، بوش طبق یا کمک‌فنر (کوبش در دست‌انداز)",
            summaryFa = "هنگام عبور از چاله‌ها و سرعت‌گیرها صدای تق‌تق یا کوبش خشک از زیر خودرو به اتاق منتقل می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "اگر صدا با هر تکان ریز در جاده ناهموار می‌آید، معمولاً از میل موج‌گیر یا سیبک است.",
                "چک کنید روی کمک‌فنرها نشتی روغن تازه وجود نداشته باشد."
            ),
            mechanicActionFa = "آچارکشی و بازدید جلوبندی، تعویض میل موج‌گیر، بوش طبق یا توپی سرکمک.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 12, VehiclePlatform.TIBA_M15 to 12, VehiclePlatform.PRIDE_M13 to 10),
            keywords = listOf("دست انداز", "چاله", "کوبش", "جلوبندی", "موج گیر", "سیبک", "کمک فنر")
        ),
        DiagnosisCause(
            id = "wheel_bearing_hum",
            category = SymptomCategory.SOUNDS,
            titleFa = "خرابی بلبرینگ چرخ (صدای زوزه یا غرش متناسب با سرعت)",
            summaryFa = "با افزایش سرعت خودرو (معمولاً بالای ۵۰ کیلومتر)، صدای ویزویز یا غرش پیوسته شبیه هواپیما از یک چرخ می‌آید و با خلاص کردن دنده قطع نمی‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "در جاده خلوت و ایمن با فرمان چپ و راست ملایم تست کنید؛ اگر صدا در پیچ تغییر کرد، بلبرینگ چرخ درگیر است.",
                "پس از توقف با احتیاط دمای رینگ چرخ‌ها را مقایسه کنید (چرخ معیوب داغ‌تر است)."
            ),
            mechanicActionFa = "تعویض بلبرینگ چرخ معیوب با پرس استاندارد.",
            relatedObdCodes = listOf("C0035"),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 14, VehiclePlatform.PEUGEOT_TU5 to 10),
            keywords = listOf("زوزه چرخ", "بلبرینگ", "غرش", "صدای سرعت")
        ),
        DiagnosisCause(
            id = "brake_pad_squeak",
            category = SymptomCategory.SOUNDS,
            titleFa = "تمام شدن لنت ترمز یا خط افتادن دیسک چرخ",
            summaryFa = "هنگام فشردن پدال ترمز صدای سوت کشیدن فلزی یا ساییدگی آهن روی آهن به گوش می‌رسد.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "از بین پره‌های رینگ، ضخامت لنت را نگاه کنید؛ اگر کمتر از ۳ میلی‌متر است نیاز به تعویض فوری دارد.",
                "اگر صدای خشن ساییده شدن فلز می‌آید، ادامه رانندگی دیسک ترمز را خراب و ترمزگیری را خطرناک می‌کند."
            ),
            mechanicActionFa = "تعویض لنت‌های ترمز و بررسی نیاز به تراش یا تعویض دیسک.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.GENERAL to 5),
            keywords = listOf("صدای ترمز", "سوت لنت", "لنت تمام", "دیسک ترمز")
        ),
        DiagnosisCause(
            id = "engine_tappet_knock",
            category = SymptomCategory.SOUNDS,
            titleFa = "صدای تایپیت، فیلر سوپاپ یا ناک (آوانس نامناسب سوخت)",
            summaryFa = "صدای تیک‌تیک سریع از بالای سرسیلندر یا صدای تق‌تق ریز فلزی هنگام سربالایی و شتاب‌گیری شنیده می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "سطح و کیفیت روغن موتور را با گیج روغن چک کنید؛ کمبود یا کهنگی روغن باعث صدای استکانی تایپیت می‌شود.",
                "اگر صدا فقط در سربالایی و با دنده سنگین شنیده می‌شود، از بنزین باکیفیت‌تر استفاده کرده و دنده را سبک‌تر کنید."
            ),
            mechanicActionFa = "تعویض روغن و فیلتر استاندارد، تنظیم فیلر سوپاپ یا شستشوی استکانی‌های هیدرولیک.",
            relatedObdCodes = listOf("P0300"),
            platformBoosts = mapOf(VehiclePlatform.EF7_SAMAND_DENA to 12, VehiclePlatform.PEUGEOT_XU7 to 12),
            keywords = listOf("تایپیت", "فیلر", "ناک", "سربالایی", "تیک تیک موتور")
        ),

        // ==================== VIBRATION & POWER LOSS ====================
        DiagnosisCause(
            id = "spark_plug_coil_misfire",
            category = SymptomCategory.VIBRATION,
            titleFa = "خرابی شمع، وایر یا کوئل (تک‌کار کردن و ریپ زدن موتور)",
            summaryFa = "یک یا چند سیلندر احتراق کامل ندارند؛ موتور درجا می‌لرزد، هنگام شتاب‌گیری ریپ می‌زند و چراغ چک چشمک می‌زند.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "به لرزش دسته‌دنده و اتاق در حالت درجا دقت کنید و بوی بنزین خام از اگزوز را چک کنید.",
                "اگر چراغ چک چشمک می‌زند، از فشار آوردن به موتور خودداری کنید تا به کاتالیزور آسیب نرسد."
            ),
            mechanicActionFa = "خواندن خطای دیاگ (P0300-P0304)، بازدید شمع‌ها، وایرها و تست کوئل.",
            relatedObdCodes = listOf("P0300", "P0301", "P0351"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 18, VehiclePlatform.L90_K4M to 16, VehiclePlatform.EF7_SAMAND_DENA to 14),
            keywords = listOf("ریپ", "تک کار", "لرزش موتور", "کوئل", "شمع", "وایر")
        ),
        DiagnosisCause(
            id = "engine_mounts_worn",
            category = SymptomCategory.VIBRATION,
            titleFa = "پارگی یا فرسودگی دسته‌موتورها",
            summaryFa = "موتور نرم کار می‌کند اما لرزش آن مستقیماً به فرمان، داشبورد و کف اتاق منتقل می‌شود و هنگام رها کردن گاز یا تعویض دنده تقه می‌زند.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "وقتی کولر را روشن می‌کنید لرزش داخل اتاق به‌طور محسوسی بیشتر می‌شود.",
                "با باز کردن کاپوت (در حالت ترمز دستی کشیده)، تکان شدید موتور هنگام دنده دادن قابل مشاهده است."
            ),
            mechanicActionFa = "بازدید دسته‌موتور بالا، پایین (چپقی) و دسته گیربکس و تعویض نمونه فرسوده.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.TIBA_M15 to 16, VehiclePlatform.PEUGEOT_TU5 to 14, VehiclePlatform.PRIDE_M13 to 12),
            keywords = listOf("دسته موتور", "لرزش اتاق", "لرزش فرمان درجا", "تقه")
        ),
        DiagnosisCause(
            id = "throttle_iac_dirty",
            category = SymptomCategory.VIBRATION,
            titleFa = "کثیفی دریچه گاز، استپرموتور یا سنسور مپ",
            summaryFa = "دور موتور در حالت ایستاده نوسان دارد، هنگام رها کردن گاز یا گرفتن کلاچ خودرو می‌خواهد خاموش شود و در شروع حرکت کپ می‌کند.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "فیلتر هوای موتور را چک کنید که بسیار کثیف و گرفته نباشد.",
                "خرطومی هواکش تا دریچه گاز را از نظر پارگی یا ترک بررسی کنید."
            ),
            mechanicActionFa = "شستشوی تخصصی دریچه گاز، استپرموتور، سنسور مپ و ریست پارامترهای ایسیو با دیاگ.",
            relatedObdCodes = listOf("P0120", "P0505", "P0105"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 15, VehiclePlatform.PEUGEOT_XU7 to 14, VehiclePlatform.PRIDE_M13 to 12),
            keywords = listOf("نوسان دور موتور", "کپ کردن", "دریچه گاز", "استپرموتور", "خاموش شدن پشت چراغ")
        ),
        DiagnosisCause(
            id = "fuel_delivery_filter_clog",
            category = SymptomCategory.VIBRATION,
            titleFa = "افت فشار پمپ بنزین یا گرفتگی صافی بنزین و انژکتورها",
            summaryFa = "خودرو در دور آرام نسبتاً نرم است اما در شتاب‌گیری، سربالایی یا باک کم‌بنزین کم می‌آورد و خفه می‌کند.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "به یاد بیاورید آخرین بار صافی بنزین (فیلتر بنزین) چه زمانی تعویض شده است (هر ۲۰ هزار کیلومتر).",
                "با باک زیر یک‌چهارم رانندگی نکنید تا به پمپ بنزین فشار نیاید."
            ),
            mechanicActionFa = "تعویض صافی بنزین، تست فشار ریل سوخت و شستشوی سوزن‌های انژکتور.",
            relatedObdCodes = listOf("P0171"),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 14, VehiclePlatform.TIBA_M15 to 12),
            keywords = listOf("کم آوردن در سربالایی", "افت شتاب", "صافی بنزین", "انژکتور", "پمپ بنزین")
        ),
        DiagnosisCause(
            id = "inner_cv_or_wheel_balance",
            category = SymptomCategory.VIBRATION,
            titleFa = "خرابی سه‌شاخه پلوس (مشعلی) یا بالانس نبودن چرخ‌ها",
            summaryFa = "لرزش مشخصاً در سرعت‌های مشخص (مثلاً ۸۰ تا ۱۱۰ کیلومتر) یا دقیقاً هنگام گاز دادن در سرعت ظاهر می‌شود و با رها کردن گاز قطع می‌گردد.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "اگر لرزش فقط هنگام گاز دادن ایجاد می‌شود و با خلاص کردن می‌افتد، مشکل از پلوس داخلی (مشعلی/سه‌شاخه) است.",
                "اگر لرزش هم در گاز و هم در خلاص در سرعت بالا هست، باد لاستیک و بالانس چرخ‌ها را چک کنید."
            ),
            mechanicActionFa = "بالانس چرخ‌ها یا تعویض سه‌شاخه پلوس و کاسه‌نمد مشعلی.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 12, VehiclePlatform.PEUGEOT_TU5 to 12, VehiclePlatform.EF7_SAMAND_DENA to 10),
            keywords = listOf("لرزش در سرعت", "بالانس", "سه شاخه پلوس", "لرزش هنگام گاز")
        ),
        DiagnosisCause(
            id = "clutch_slipping",
            category = SymptomCategory.VIBRATION,
            titleFa = "تمام شدن صفحه کلاچ (بالا رفتن دور موتور بدون شتاب)",
            summaryFa = "با فشردن پدال گاز، عقربه دور موتور سریع بالا می‌رود اما سرعت خودرو متناسب با آن افزایش نمی‌یابد و ممکن است بوی سوختگی بیاید.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "نقطه درگیری کلاچ خیلی بالا آمده و خودرو در سربالایی جان ندارد.",
                "در خودروهای سیم‌کلاچ‌دار (پراید/۴۰۵)، رگلاژ سیم کلاچ را بررسی کنید که بیش از حد سفت نباشد."
            ),
            mechanicActionFa = "بازدید گیربکس و تعویض کیت دیسک و صفحه کلاچ و بلبرینگ کلاچ.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 12, VehiclePlatform.PEUGEOT_XU7 to 12),
            keywords = listOf("صفحه کلاچ", "گاز هرز", "دور موتور بالا میره شتاب نداره", "بوی صفحه")
        ),

        // ==================== THERMAL, SMOKE & SMELLS ====================
        DiagnosisCause(
            id = "thermostat_or_fan_fault",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "گیر کردن ترموستات، کار نکردن فن یا هوا داشتن مدار آب",
            summaryFa = "آمپر آب سریع به محدوده قرمز نزدیک می‌شود؛ ممکن است فن روشن نشود یا یکی از شلنگ‌های رادیاتور سرد مانده باشد.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "فوراً کولر را خاموش و بخاری را روی حداکثر گرما روشن کنید و خودرو را کنار بزنید.",
                "تا خنک شدن کامل موتور به هیچ وجه درِ قمقمه یا رادیاتور را باز نکنید (خطر سوختگی شدید!).",
                "وقتی موتور خنک شد سطح آب و سلامت فیوز/رله فن را بررسی کنید."
            ),
            mechanicActionFa = "بررسی رله و مقاومت فن، تعویض ترموستات، شستشوی رادیاتور و هواگیری اصولی.",
            relatedObdCodes = listOf("P0115", "P0118"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 18, VehiclePlatform.PEUGEOT_TU5 to 12),
            keywords = listOf("آمپر آب", "جوش آوردن", "فن روشن نمیشه", "ترموستات", "داغ کردن")
        ),
        DiagnosisCause(
            id = "coolant_leak_hose",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "نشتی آب از شلنگ‌ها، هوزینگ ترموستات یا رادیاتور",
            summaryFa = "سطح مایع خنک‌کننده به‌سرعت کم می‌شود، بخار سفید از زیر کاپوت بلند می‌شود یا بوی شیرین ضدیخ استشمام می‌گردد.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "زیر خودرو را از نظر چکیدن آب رنگی (سبز یا قرمز) و اطراف بست‌های شلنگ را از نظر رسوب سفید چک کنید.",
                "در صورت کم شدن شدید آب، پس از خنک شدن موتور آب را پر کرده و مستقیم به تعمیرگاه بروید."
            ),
            mechanicActionFa = "تست فشار مدار خنک‌کننده، تعویض شلنگ یا اورینگ هوزینگ ترموستات/رادیاتور.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 14, VehiclePlatform.EF7_SAMAND_DENA to 14),
            keywords = listOf("نشتی آب", "کم کردن آب", "بخار از کاپوت", "ضدیخ", "شلنگ رادیاتور")
        ),
        DiagnosisCause(
            id = "head_gasket_failure",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "نشتی یا سوختن واشر سرسیلندر",
            summaryFa = "دود سفید غلیظ و دائمی از اگزوز، قاطی شدن آب و روغن (کف شیری رنگ روی درپوش روغن)، یا سفت شدن غیرعادی شلنگ رادیاتور و قل‌قل در قمقمه.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "پشت درپوش ریختن روغن موتور را نگاه کنید؛ وجود ماده کرم‌رنگ شیری نشانه مخلوط شدن آب و روغن است.",
                "خودرو را با بکسل یا خودروبر منتقل کنید؛ روشن نگه داشتن موتور باعث تاب برداشتن سرسیلندر می‌شود."
            ),
            mechanicActionFa = "تست کمپرس سیلندر، باز کردن سرسیلندر، کف‌تراشی در صورت نیاز و تعویض واشر سرسیلندر.",
            relatedObdCodes = listOf("P0300"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 22, VehiclePlatform.EF7_SAMAND_DENA to 12),
            keywords = listOf("واشر سرسیلندر", "دود سفید", "آب و روغن قاطی", "قل قل", "شیری")
        ),
        DiagnosisCause(
            id = "blue_smoke_oil_burn",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "روغن‌سوزی (خرابی لاستیک گیت سوپاپ یا رینگ پیستون)",
            summaryFa = "دود آبی یا خاکستری مایل به آبی از اگزوز خارج می‌شود و سطح روغن موتور بین دو سرویس به‌طور محسوسی کاهش می‌یابد.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "هر ۵۰۰ کیلومتر سطح روغن را با گیج چک کنید و روغن مناسب اضافه نمایید تا موتور یاتاقان نزند.",
                "اگر دود آبی فقط در استارت صبح است، معمولاً از لاستیک ساق سوپاپ است؛ اگر در گاز دادن دائمی است، رینگ پیستون ضعیف شده."
            ),
            mechanicActionFa = "تست کمپرس موتور، تعویض لاستیک ساق سوپاپ یا بررسی رینگ و پیستون.",
            relatedObdCodes = listOf("P0420"),
            platformBoosts = mapOf(VehiclePlatform.PRIDE_M13 to 12, VehiclePlatform.PEUGEOT_XU7 to 12),
            keywords = listOf("دود آبی", "روغن سوزی", "کم کردن روغن", "گیت سوپاپ", "رینگ پیستون")
        ),
        DiagnosisCause(
            id = "black_smoke_rich_fuel",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "خام‌سوزی و دود سیاه (فیلتر هوای کثیف یا سنسور اکسیژن/مپ)",
            summaryFa = "دود سیاه از اگزوز خارج می‌شود، مصرف بنزین بالا رفته و بوی بنزین خام حس می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "فیلتر هوای موتور را باز و بررسی کنید؛ گرفتگی شدید آن اولین و ساده‌ترین علت دود سیاه است.",
                "شلنگ برگشت بنزین یا اطراف ریل سوخت را از نظر نشتی ظاهری چک کنید."
            ),
            mechanicActionFa = "دیاگ پارامترهای پاشش سوخت، تست سنسور اکسیژن، سنسور مپ و فشار رگولاتور سوخت.",
            relatedObdCodes = listOf("P0172", "P0130", "P0105"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 12, VehiclePlatform.PRIDE_M13 to 10),
            keywords = listOf("دود سیاه", "بوی بنزین", "مصرف بالا", "خام سوزی")
        ),
        DiagnosisCause(
            id = "fuel_or_burning_smell",
            category = SymptomCategory.THERMAL_SMOKE,
            titleFa = "نشتی بنزین از شلنگ/اورینگ انژکتور یا نشت روغن روی منیفولد",
            summaryFa = "بوی تند بنزین خام در اتاق یا بوی تند روغن سوخته/پلاستیک سوخته از موتور به مشام می‌رسد.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "در صورت استشمام بوی شدید بنزین، خودرو را خاموش کنید، سیگار یا شعله نزدیک نبرید و زیر ریل سوخت و صندلی عقب (پمپ) را بررسی کنید.",
                "بوی روغن سوخته معمولاً از نشتی واشر درب سوپاپ روی منیفولد اگزوز داغ یا پلاستیک چسبیده به اگزوز است."
            ),
            mechanicActionFa = "تعویض شلنگ‌های سوخت فرسوده، اورینگ انژکتورها یا واشر درب سوپاپ.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 14, VehiclePlatform.PRIDE_M13 to 10),
            keywords = listOf("بوی بنزین", "بوی سوختگی", "نشتی بنزین", "واشر درب سوپاپ", "بوی روغن")
        ),

        // ==================== BRAKES, STEERING & SUSPENSION ====================
        DiagnosisCause(
            id = "brake_fluid_air_master",
            category = SymptomCategory.BRAKE_SUSPENSION,
            titleFa = "کمبود روغن ترمز، هوا گرفتن مدار یا خرابی بوستر/پمپ ترمز",
            summaryFa = "پدال ترمز زیادی پایین می‌رود، نرم و اسفنجی شده، یا برعکس خیلی سفت شده و خودرو به‌خوبی متوقف نمی‌شود.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "مخزن روغن ترمز داخل کاپوت را نگاه کنید؛ اگر زیر خط MIN است نشانه نشتی یا تمام شدن کامل لنت‌هاست.",
                "در صورت پایین رفتن ناگهانی پدال، خودرو را با دنده سنگین و ترمز دستی کنترل و متوقف کنید."
            ),
            mechanicActionFa = "یافتن محل نشتی سیلندر چرخ یا لوله‌ها، تعویض و هواگیری کامل روغن ترمز (DOT4) یا تست بوستر.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.GENERAL to 5),
            keywords = listOf("پدال ترمز پایین میره", "ترمز ضعیف", "بوستر", "روغن ترمز", "سفت شدن پدال ترمز")
        ),
        DiagnosisCause(
            id = "warped_brake_rotor",
            category = SymptomCategory.BRAKE_SUSPENSION,
            titleFa = "تاب برداشتن دیسک ترمز جلو (لرزش فرمان هنگام ترمز)",
            summaryFa = "در رانندگی عادی فرمان صاف است، اما دقیقاً هنگام ترمز گرفتن در سرعت متوسط و بالا، فرمان و پدال می‌لرزند.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "پس از رانندگی طولانی در گردنه و ترمزهای مداوم، فوراً چرخ‌ها را با آب سرد نشویید (باعث تاب خوردن دیسک داغ می‌شود)."
            ),
            mechanicActionFa = "تست ساعت اندیکاتور دیسک‌ها، دیسک‌تراش درجا یا تعویض دیسک‌های جلو به همراه لنت نو.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 12, VehiclePlatform.EF7_SAMAND_DENA to 12),
            keywords = listOf("لرزش موقع ترمز", "تاب دیسک", "لرزش پدال ترمز")
        ),
        DiagnosisCause(
            id = "steering_alignment_tire",
            category = SymptomCategory.BRAKE_SUSPENSION,
            titleFa = "بهم خوردن تنظیم فرمان (میزان فرمان) یا کم‌باد بودن لاستیک",
            summaryFa = "هنگام رها کردن فرمان در مسیر صاف، خودرو به‌صورت پیوسته به سمت چپ یا راست منحرف می‌شود.",
            urgency = SafetyUrgency.SAFE,
            diyChecksFa = listOf(
                "باد هر چهار لاستیک را با فشارسنج تنظیم کنید؛ اختلاف باد دو چرخ جلو شایع‌ترین علت کشیدن فرمان است.",
                "آج دو لاستیک جلو را از نظر سایش یک‌طرفه یا پله کردن چک کنید."
            ),
            mechanicActionFa = "انجام میزان فرمان سه‌بعدی و بازدید سیبک فرمان و لاستیک‌ها.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.GENERAL to 5),
            keywords = listOf("کشیدن فرمان", "میزان فرمان", "انحراف خودرو", "کم باد")
        ),
        DiagnosisCause(
            id = "power_steering_pump_leak",
            category = SymptomCategory.BRAKE_SUSPENSION,
            titleFa = "کم شدن روغن هیدرولیک یا خرابی پمپ هیدرولیک فرمان",
            summaryFa = "فرمان سفت شده یا هنگام چرخاندن کامل فرمان صدای زوزه و غرغر از کاپوت شنیده می‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "سطح مخزن روغن هیدرولیک فرمان را بررسی کنید؛ اگر کف کرده یا پایین است، نشتی در شلنگ یا جعبه فرمان وجود دارد.",
                "تسمه دینام که پمپ هیدرولیک را می‌چرخاند چک کنید."
            ),
            mechanicActionFa = "رفع نشتی شلنگ یا اورینگ‌ها، هواگیری مدار هیدرولیک یا سرویس پمپ هیدرولیک.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_XU7 to 14, VehiclePlatform.TIBA_M15 to 10),
            keywords = listOf("فرمان سفت", "هیدرولیک", "زوزه فرمان", "روغن هیدرولیک")
        ),

        // ==================== ELECTRICAL & WARNING LIGHTS ====================
        DiagnosisCause(
            id = "alternator_charging_fault",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            titleFa = "خرابی دینام یا پاره شدن تسمه دینام (روشن شدن چراغ باتری)",
            summaryFa = "چراغ قرمز باتری در حال حرکت روشن مانده؛ باتری در حال خالی شدن است و ممکن است به‌زودی خودرو خاموش شود.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "اگر آمپر آب هم هم‌زمان بالا رفت و فرمان سفت شد، تسمه دینام پاره شده است — فوراً توقف کنید.",
                "مصرف‌کننده‌های برقی غیرضروری (کولر، ضبط، چراغ مه) را خاموش کنید تا سریع به باطری‌سازی برسید."
            ),
            mechanicActionFa = "بررسی ولتاژ شارژ دینام، تعویض آفتامات/دیود/ذغال دینام یا تسمه دینام.",
            relatedObdCodes = listOf("P0562"),
            platformBoosts = mapOf(VehiclePlatform.GENERAL to 5),
            keywords = listOf("چراغ باتری", "دینام شارژ نمیکنه", "افت ولتاژ")
        ),
        DiagnosisCause(
            id = "oil_pressure_warning",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            titleFa = "افت فشار روغن موتور یا خرابی فشنگی روغن (چراغ روغن)",
            summaryFa = "چراغ قرمز قوری روغن هنگام روشن بودن موتور روشن مانده یا در دور آرام چشمک می‌زند.",
            urgency = SafetyUrgency.CRITICAL,
            diyChecksFa = listOf(
                "فوراً موتور را خاموش کنید! ۵ دقیقه صبر کرده و سطح روغن را با گیج روغن چک کنید.",
                "اگر سطح روغن نرمال است ولی چراغ روشن می‌ماند، به هیچ وجه با خودرو حرکت نکنید (خطر یاتاقان زدن)."
            ),
            mechanicActionFa = "تست مکانیکی فشار روغن، تعویض فشنگی روغن، فیلتر روغن یا بررسی اویل‌پمپ.",
            relatedObdCodes = emptyList(),
            platformBoosts = mapOf(VehiclePlatform.EF7_SAMAND_DENA to 10, VehiclePlatform.PEUGEOT_XU7 to 10),
            keywords = listOf("چراغ روغن", "فشار روغن", "قوری روغن", "یاتاقان")
        ),
        DiagnosisCause(
            id = "check_engine_sensor_fault",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            titleFa = "روشن شدن چراغ چک (خطای سنسورها یا سیستم احتراق)",
            summaryFa = "ایسیو در یکی از سنسورها (اکسیژن، مپ، میل‌بادامک یا دریچه گاز) یا سیستم احتراق خطا ثبت کرده است.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "اگر چراغ چک ثابت است و موتور نرم کار می‌کند، با آرامش تا تعمیرگاه برانید.",
                "اگر چراغ چک چشمک‌زن است و موتور می‌لرزد، فوراً سرعت را کم کرده و به موتور فشار نیاورید.",
                "در خودروهای یورو ۴، شل بودن درب باک یا بنزین بی‌کیفیت هم می‌تواند چراغ چک را روشن کند."
            ),
            mechanicActionFa = "اتصال دستگاه دیاگ و خواندن کد خطای دقیق (مانند P0130، P0300، P0120).",
            relatedObdCodes = listOf("P0130", "P0300", "P0120", "P0420"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 12, VehiclePlatform.EF7_SAMAND_DENA to 10),
            keywords = listOf("چراغ چک", "چشمک زن", "سنسور اکسیژن", "دیاگ")
        ),
        DiagnosisCause(
            id = "abs_wheel_sensor_fault",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            titleFa = "خطای سیستم ترمز ضدقفل (روشن شدن چراغ ABS)",
            summaryFa = "چراغ زرد ABS روشن مانده است؛ ترمز معمولی کار می‌کند اما قابلیت ضدقفل در ترمز شدید فعال نمی‌شود.",
            urgency = SafetyUrgency.CAUTION,
            diyChecksFa = listOf(
                "چراغ ترمز دستی (قرمز) را چک کنید که پایین باشد و روغن ترمز کافی باشد.",
                "در جاده‌های خیس و لغزنده فاصله طولی بیشتری رعایت کنید چون ترمز چرخ‌ها ممکن است قفل شود."
            ),
            mechanicActionFa = "دیاگ سیستم ABS، تمیزکاری یا تعویض سنسور سرعت چرخ یا بررسی سیم‌کشی.",
            relatedObdCodes = listOf("C0035"),
            platformBoosts = mapOf(VehiclePlatform.PEUGEOT_TU5 to 12, VehiclePlatform.TIBA_M15 to 10),
            keywords = listOf("چراغ ABS", "ضد قفل", "سنسور چرخ")
        )
    )

    fun findById(id: String): DiagnosisCause? = causes.firstOrNull { it.id == id }
}
