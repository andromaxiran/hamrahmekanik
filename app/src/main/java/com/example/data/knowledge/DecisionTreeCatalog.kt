package com.example.data.knowledge

import com.example.domain.model.DiagnosticQuestion
import com.example.domain.model.QuestionOption
import com.example.domain.model.SymptomCategory

object DecisionTreeCatalog {

    private val questions: Map<String, DiagnosticQuestion> = listOf(
        // ==================== 1. STARTING ====================
        DiagnosticQuestion(
            id = "start_q1",
            category = SymptomCategory.STARTING,
            promptFa = "وقتی سوئیچ را می‌چرخانید، استارت خودرو چه واکنشی نشان می‌دهد؟",
            helperHintFa = "به صدای موتور و نور چراغ‌های پشت آمپر توجه کنید.",
            options = listOf(
                QuestionOption(
                    id = "s_q1_no_crank",
                    labelFa = "اصلاً استارت نمی‌خورد یا فقط صدای «تیک / تق‌تق» می‌دهد",
                    causeWeights = mapOf("weak_battery_terminals" to 40, "starter_motor_solenoid" to 40),
                    nextQuestionId = "start_q2_nocrank"
                ),
                QuestionOption(
                    id = "s_q1_crank_no_start",
                    labelFa = "استارت پرقدرت می‌چرخد ولی موتور روشن نمی‌شود",
                    causeWeights = mapOf("fuel_pump_or_relay" to 35, "crankshaft_sensor" to 30, "immobilizer_key_fault" to 25),
                    nextQuestionId = "start_q2_crank"
                ),
                QuestionOption(
                    id = "s_q1_hard_start",
                    labelFa = "بد روشن می‌شود (تک‌استارت نمی‌خورد یا با گاز دادن روشن می‌ماند)",
                    causeWeights = mapOf("cold_start_temp_sensor" to 45, "fuel_delivery_filter_clog" to 25),
                    nextQuestionId = "start_q2_hard"
                )
            )
        ),
        DiagnosticQuestion(
            id = "start_q2_nocrank",
            category = SymptomCategory.STARTING,
            promptFa = "وضعیت چراغ‌های پشت آمپر و چراغ سقف هنگام استارت زدن چگونه است؟",
            options = listOf(
                QuestionOption(
                    id = "s_q2_dim",
                    labelFa = "چراغ‌ها کم‌نور می‌شوند یا کاملاً قطع می‌شوند",
                    causeWeights = mapOf("weak_battery_terminals" to 55, "starter_motor_solenoid" to 10),
                    nextQuestionId = "start_q3_battery"
                ),
                QuestionOption(
                    id = "s_q2_bright",
                    labelFa = "نور پشت آمپر قوی است اما فقط یک صدای «تیک» از موتور می‌آید",
                    causeWeights = mapOf("starter_motor_solenoid" to 60, "weak_battery_terminals" to 15),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "start_q3_battery",
            category = SymptomCategory.STARTING,
            promptFa = "آیا خودرو شب گذشته چراغ روشن مانده یا بیش از چند روز خاموش بوده است؟",
            options = listOf(
                QuestionOption(
                    id = "s_q3_yes",
                    labelFa = "بله، یا باتری خودرو بیشتر از ۲ سال عمر دارد",
                    causeWeights = mapOf("weak_battery_terminals" to 35),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "s_q3_no",
                    labelFa = "خیر، ناگهانی اتفاق افتاده یا روی قطب باتری سولفاته است",
                    causeWeights = mapOf("weak_battery_terminals" to 25, "alternator_charging_fault" to 25, "starter_motor_solenoid" to 15),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "start_q2_crank",
            category = SymptomCategory.STARTING,
            promptFa = "این مشکل بیشتر در چه حالتی رخ می‌دهد؟",
            options = listOf(
                QuestionOption(
                    id = "s_q2_hot",
                    labelFa = "وقتی موتور گرم است خاموش می‌کنم و دیگر روشن نمی‌شود",
                    causeWeights = mapOf("crankshaft_sensor" to 55, "fuel_pump_or_relay" to 20),
                    nextQuestionId = "start_q3_fuel_spark"
                ),
                QuestionOption(
                    id = "s_q2_anytime",
                    labelFa = "هم در موتور سرد و هم گرم (یا بعد از دست‌انداز شدید)",
                    causeWeights = mapOf("fuel_pump_or_relay" to 45, "immobilizer_key_fault" to 20),
                    nextQuestionId = "start_q3_fuel_spark"
                ),
                QuestionOption(
                    id = "s_q2_immo",
                    labelFa = "چراغ کلید/ایموبیلایزر پشت آمپر سریع چشمک می‌زند",
                    causeWeights = mapOf("immobilizer_key_fault" to 70),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "start_q3_fuel_spark",
            category = SymptomCategory.STARTING,
            promptFa = "وقتی سوئیچ را باز می‌کنید (پله قبل از استارت)، صدای ویز کوتاه پمپ بنزین از عقب می‌آید؟",
            options = listOf(
                QuestionOption(
                    id = "s_q3_no_pump",
                    labelFa = "خیر، هیچ صدایی از زیر صندلی عقب شنیده نمی‌شود",
                    causeWeights = mapOf("fuel_pump_or_relay" to 55),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "s_q3_yes_pump",
                    labelFa = "بله صدا می‌آید، اما موتور روشن نمی‌شود (عقربه دور موتور تکان نمی‌خورد)",
                    causeWeights = mapOf("crankshaft_sensor" to 50, "spark_plug_coil_misfire" to 20),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "start_q2_hard",
            category = SymptomCategory.STARTING,
            promptFa = "بد روشن شدن بیشتر در چه زمانی اتفاق می‌افتد؟",
            options = listOf(
                QuestionOption(
                    id = "s_q2_morning",
                    labelFa = "فقط صبح‌ها و در استارت سرد اول روز",
                    causeWeights = mapOf("cold_start_temp_sensor" to 50, "weak_battery_terminals" to 15),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "s_q2_always_long",
                    labelFa = "تقریباً همیشه نیاز به استارت طولانی یا فشار گاز دارد",
                    causeWeights = mapOf("fuel_delivery_filter_clog" to 40, "throttle_iac_dirty" to 35, "cold_start_temp_sensor" to 20),
                    nextQuestionId = null
                )
            )
        ),

        // ==================== 2. SOUNDS ====================
        DiagnosticQuestion(
            id = "sound_q1",
            category = SymptomCategory.SOUNDS,
            promptFa = "صدای غیرعادی بیشتر شبیه به کدام مورد است و از کجا می‌آید؟",
            helperHintFa = "پنجره را پایین بیاورید یا با دقت گوش دهید صدا از موتور است یا چرخ‌ها.",
            options = listOf(
                QuestionOption(
                    id = "snd_squeal",
                    labelFa = "صدای سوت تیز یا جیرجیر از داخل کاپوت",
                    causeWeights = mapOf("belt_squeal_tensioner" to 55, "timing_belt_roller_noise" to 20),
                    nextQuestionId = "sound_q2_hood"
                ),
                QuestionOption(
                    id = "snd_knock_engine",
                    labelFa = "صدای تیک‌تیک، تق‌تق یا خرخر از داخل موتور",
                    causeWeights = mapOf("engine_tappet_knock" to 45, "timing_belt_roller_noise" to 40),
                    nextQuestionId = "sound_q2_hood"
                ),
                QuestionOption(
                    id = "snd_wheels",
                    labelFa = "صدای تق‌تق، کوبش یا زوزه از زیر چرخ‌ها و جلوبندی",
                    causeWeights = mapOf("cv_joint_click" to 35, "suspension_knock_bushing" to 35, "wheel_bearing_hum" to 35),
                    nextQuestionId = "sound_q2_wheels"
                ),
                QuestionOption(
                    id = "snd_brake",
                    labelFa = "صدای سوت فلزی یا ساییدگی شدید هنگام ترمز گرفتن",
                    causeWeights = mapOf("brake_pad_squeak" to 70),
                    nextQuestionId = "sound_q3_brake"
                )
            )
        ),
        DiagnosticQuestion(
            id = "sound_q2_hood",
            category = SymptomCategory.SOUNDS,
            promptFa = "این صدا در چه شرایطی شدیدتر می‌شود؟",
            options = listOf(
                QuestionOption(
                    id = "snd_hood_ac",
                    labelFa = "در استارت سرد، چرخاندن فرمان یا روشن کردن کولر (به صورت جیرجیر)",
                    causeWeights = mapOf("belt_squeal_tensioner" to 55),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "snd_hood_timing",
                    labelFa = "صدای خرخر یا ساییدگی مداوم از سمت قاب تسمه تایم با بالا رفتن دور موتور",
                    causeWeights = mapOf("timing_belt_roller_noise" to 65),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "snd_hood_uphill",
                    labelFa = "صدای تیک‌تیک ریز یا تق‌تق فلزی در سربالایی و زیر فشار گاز",
                    causeWeights = mapOf("engine_tappet_knock" to 60),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "sound_q2_wheels",
            category = SymptomCategory.SOUNDS,
            promptFa = "صدای زیر خودرو دقیقاً چه زمانی شنیده می‌شود؟",
            options = listOf(
                QuestionOption(
                    id = "snd_turn",
                    labelFa = "فقط هنگام دور زدن کامل فرمان و حرکت (تق‌تق ریتم‌دار)",
                    causeWeights = mapOf("cv_joint_click" to 75),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "snd_bump",
                    labelFa = "هنگام عبور از دست‌انداز، چاله و سرعت‌گیر (کوبش یا تق‌تق)",
                    causeWeights = mapOf("suspension_knock_bushing" to 75),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "snd_speed",
                    labelFa = "با بالا رفتن سرعت (مثل زوزه هواپیما) و با خلاص کردن هم قطع نمی‌شود",
                    causeWeights = mapOf("wheel_bearing_hum" to 75),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "sound_q3_brake",
            category = SymptomCategory.SOUNDS,
            promptFa = "آیا هنگام ترمزگیری، صدای خشن ساییده شدن آهن یا لرزش پدال هم احساس می‌کنید؟",
            options = listOf(
                QuestionOption(
                    id = "snd_brk_metal",
                    labelFa = "بله، صدای ساییدگی فلزی خشن می‌دهد",
                    causeWeights = mapOf("brake_pad_squeak" to 40, "warped_brake_rotor" to 25),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "snd_brk_squeak",
                    labelFa = "خیر، فقط صدای سوت ملایم دارد",
                    causeWeights = mapOf("brake_pad_squeak" to 30),
                    nextQuestionId = null
                )
            )
        ),

        // ==================== 3. VIBRATION & POWER LOSS ====================
        DiagnosticQuestion(
            id = "vib_q1",
            category = SymptomCategory.VIBRATION,
            promptFa = "لرزش یا افت شتاب خودرو بیشتر در چه حالتی احساس می‌شود؟",
            options = listOf(
                QuestionOption(
                    id = "vib_idle",
                    labelFa = "در حالت ایستاده و درجا (پشت چراغ قرمز)",
                    causeWeights = mapOf("spark_plug_coil_misfire" to 35, "engine_mounts_worn" to 35, "throttle_iac_dirty" to 30),
                    nextQuestionId = "vib_q2_idle"
                ),
                QuestionOption(
                    id = "vib_accel",
                    labelFa = "هنگام گاز دادن، شتاب‌گیری یا سربالایی (ریپ زدن یا کپ کردن)",
                    causeWeights = mapOf("spark_plug_coil_misfire" to 40, "fuel_delivery_filter_clog" to 35, "throttle_iac_dirty" to 25, "clutch_slipping" to 20),
                    nextQuestionId = "vib_q2_accel"
                ),
                QuestionOption(
                    id = "vib_highway",
                    labelFa = "در سرعت بالا (معمولاً بالای ۸۰ کیلومتر در ساعت)",
                    causeWeights = mapOf("inner_cv_or_wheel_balance" to 60, "warped_brake_rotor" to 20),
                    nextQuestionId = "vib_q2_speed"
                )
            )
        ),
        DiagnosticQuestion(
            id = "vib_q2_idle",
            category = SymptomCategory.VIBRATION,
            promptFa = "عقربه دور موتور و رفتار خودرو در حالت درجا چگونه است؟",
            options = listOf(
                QuestionOption(
                    id = "vib_idle_rpm_jump",
                    labelFa = "دور موتور بالا و پایین می‌رود و گاهی خودرو خاموش می‌شود",
                    causeWeights = mapOf("throttle_iac_dirty" to 60, "spark_plug_coil_misfire" to 15),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "vib_idle_steady_shake",
                    labelFa = "دور موتور ثابت است ولی لرزش شدیدی به فرمان و داشبورد منتقل می‌شود",
                    causeWeights = mapOf("engine_mounts_worn" to 65),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "vib_idle_misfire",
                    labelFa = "موتور نامنظم و سه-سیلندر کار می‌کند و اگزوز پت‌پت دارد",
                    causeWeights = mapOf("spark_plug_coil_misfire" to 65),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "vib_q2_accel",
            category = SymptomCategory.VIBRATION,
            promptFa = "هنگام فشار دادن پدال گاز دقیقاً چه اتفاقی می‌افتد؟",
            options = listOf(
                QuestionOption(
                    id = "vib_acc_rpm_up",
                    labelFa = "دور موتور خیلی سریع بالا می‌رود ولی خودرو شتاب نمی‌گیرد (گاز هرز)",
                    causeWeights = mapOf("clutch_slipping" to 75),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "vib_acc_jerk",
                    labelFa = "خودرو تکان می‌خورد، ریپ می‌زند یا چراغ چک چشمک می‌زند",
                    causeWeights = mapOf("spark_plug_coil_misfire" to 55, "fuel_delivery_filter_clog" to 25),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "vib_acc_lag",
                    labelFa = "در لحظه اول گاز دادن مکث (کپ) دارد یا در سربالایی نفس می‌برد",
                    causeWeights = mapOf("fuel_delivery_filter_clog" to 50, "throttle_iac_dirty" to 40),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "vib_q2_speed",
            category = SymptomCategory.VIBRATION,
            promptFa = "اگر در همان سرعت پا را از روی گاز بردارید (یا دنده را خلاص کنید)، لرزش تغییر می‌کند؟",
            options = listOf(
                QuestionOption(
                    id = "vib_spd_gas_only",
                    labelFa = "بله! فقط موقع گاز دادن می‌لرزد و با رها کردن گاز قطع می‌شود",
                    causeWeights = mapOf("inner_cv_or_wheel_balance" to 55),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "vib_spd_always",
                    labelFa = "خیر، چه با گاز و چه در حالت خلاص در آن سرعت می‌لرزد",
                    causeWeights = mapOf("inner_cv_or_wheel_balance" to 45, "wheel_bearing_hum" to 20),
                    nextQuestionId = null
                )
            )
        ),

        // ==================== 4. THERMAL, SMOKE & SMELLS ====================
        DiagnosticQuestion(
            id = "thm_q1",
            category = SymptomCategory.THERMAL_SMOKE,
            promptFa = "مشکل اصلی مربوط به دما، دود اگزوز یا بوی غیرعادی است؟",
            options = listOf(
                QuestionOption(
                    id = "thm_overheat",
                    labelFa = "بالا رفتن آمپر آب، جوش آوردن یا بخار از زیر کاپوت",
                    causeWeights = mapOf("thermostat_or_fan_fault" to 45, "coolant_leak_hose" to 40, "head_gasket_failure" to 30),
                    nextQuestionId = "thm_q2_heat"
                ),
                QuestionOption(
                    id = "thm_smoke",
                    labelFa = "خروج دود غیرعادی رنگی از اگزوز",
                    causeWeights = mapOf("head_gasket_failure" to 35, "blue_smoke_oil_burn" to 35, "black_smoke_rich_fuel" to 35),
                    nextQuestionId = "thm_q2_smoke"
                ),
                QuestionOption(
                    id = "thm_smell",
                    labelFa = "استشمام بوی شدید بنزین خام یا بوی سوختگی",
                    causeWeights = mapOf("fuel_or_burning_smell" to 65, "clutch_slipping" to 20, "black_smoke_rich_fuel" to 20),
                    nextQuestionId = "thm_q2_smell"
                )
            )
        ),
        DiagnosticQuestion(
            id = "thm_q2_heat",
            category = SymptomCategory.THERMAL_SMOKE,
            promptFa = "کدام یک از نشانه‌های زیر را مشاهده می‌کنید؟",
            options = listOf(
                QuestionOption(
                    id = "thm_heat_fan",
                    labelFa = "آمپر در ترافیک بالا می‌رود یا صدای فن رادیاتور شنیده نمی‌شود",
                    causeWeights = mapOf("thermostat_or_fan_fault" to 55),
                    nextQuestionId = "thm_q3_gasket_check"
                ),
                QuestionOption(
                    id = "thm_heat_leak",
                    labelFa = "سطح آب قمقمه کم شده یا زیر خودرو رطوبت ضدیخ هست",
                    causeWeights = mapOf("coolant_leak_hose" to 55, "head_gasket_failure" to 20),
                    nextQuestionId = "thm_q3_gasket_check"
                ),
                QuestionOption(
                    id = "thm_heat_gasket",
                    labelFa = "کف شیری‌رنگ در درب روغن، قل‌قل در قمقمه یا سفت شدن شلنگ رادیاتور",
                    causeWeights = mapOf("head_gasket_failure" to 70),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "thm_q3_gasket_check",
            category = SymptomCategory.THERMAL_SMOKE,
            promptFa = "آیا خودرو صبح‌ها با سه‌کار کردن روشن می‌شود یا دود سفید غلیظ و مداوم دارد؟",
            options = listOf(
                QuestionOption(
                    id = "thm_gsk_yes",
                    labelFa = "بله، دود سفید غلیظ دارد یا آب رادیاتور سریع کم می‌شود بدون نشتی بیرونی",
                    causeWeights = mapOf("head_gasket_failure" to 50),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "thm_gsk_no",
                    labelFa = "خیر، دود اگزوز عادی است",
                    causeWeights = mapOf("thermostat_or_fan_fault" to 20, "coolant_leak_hose" to 20),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "thm_q2_smoke",
            category = SymptomCategory.THERMAL_SMOKE,
            promptFa = "رنگ دود خروجی از اگزوز (پس از گرم شدن موتور) چیست؟",
            options = listOf(
                QuestionOption(
                    id = "thm_smk_white",
                    labelFa = "سفید غلیظ و بخارمانند (حتی در هوای گرم)",
                    causeWeights = mapOf("head_gasket_failure" to 70),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "thm_smk_blue",
                    labelFa = "آبی یا خاکستری با بوی روغن سوخته",
                    causeWeights = mapOf("blue_smoke_oil_burn" to 75),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "thm_smk_black",
                    labelFa = "سیاه و دوده‌دار با بوی بنزین خام",
                    causeWeights = mapOf("black_smoke_rich_fuel" to 75),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "thm_q2_smell",
            category = SymptomCategory.THERMAL_SMOKE,
            promptFa = "بویی که استشمام می‌کنید بیشتر شبیه به چیست؟",
            options = listOf(
                QuestionOption(
                    id = "thm_sml_fuel",
                    labelFa = "بوی شدید بنزین خام داخل اتاق یا اطراف کاپوت",
                    causeWeights = mapOf("fuel_or_burning_smell" to 55, "black_smoke_rich_fuel" to 25),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "thm_sml_clutch",
                    labelFa = "بوی تند سوختگی شبیه صفحه کلاچ یا لنت بعد از سربالایی و ترافیک",
                    causeWeights = mapOf("clutch_slipping" to 45, "brake_pad_squeak" to 25, "fuel_or_burning_smell" to 20),
                    nextQuestionId = null
                )
            )
        ),

        // ==================== 5. BRAKES, STEERING & SUSPENSION ====================
        DiagnosticQuestion(
            id = "brk_q1",
            category = SymptomCategory.BRAKE_SUSPENSION,
            promptFa = "ایراد اصلی در بخش ترمز، فرمان یا تعلیق خودرو چیست؟",
            options = listOf(
                QuestionOption(
                    id = "brk_pedal",
                    labelFa = "پدال ترمز زیادی پایین می‌رود، اسفنجی است یا بسیار سفت شده",
                    causeWeights = mapOf("brake_fluid_air_master" to 70),
                    nextQuestionId = "brk_q2_pedal"
                ),
                QuestionOption(
                    id = "brk_vibrate",
                    labelFa = "لرزش فرمان یا پدال دقیقاً در زمان ترمز گرفتن",
                    causeWeights = mapOf("warped_brake_rotor" to 70),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "brk_pull",
                    labelFa = "فرمان به یک سمت می‌کشد یا خیلی سفت شده است",
                    causeWeights = mapOf("steering_alignment_tire" to 45, "power_steering_pump_leak" to 45),
                    nextQuestionId = "brk_q2_steering"
                ),
                QuestionOption(
                    id = "brk_knock",
                    labelFa = "کوبش و لقی جلو خودرو در دست‌اندازها",
                    causeWeights = mapOf("suspension_knock_bushing" to 70),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "brk_q2_pedal",
            category = SymptomCategory.BRAKE_SUSPENSION,
            promptFa = "پدال ترمز هنگام فشردن چه حسی دارد؟",
            options = listOf(
                QuestionOption(
                    id = "brk_spongy",
                    labelFa = "نرم و اسفنجی است و تا کف اتاق پایین می‌رود",
                    causeWeights = mapOf("brake_fluid_air_master" to 40),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "brk_rock_hard",
                    labelFa = "بسیار سفت و چوبی شده و ترمز نمی‌گیرد (بوستر عمل نمی‌کند)",
                    causeWeights = mapOf("brake_fluid_air_master" to 40),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "brk_q2_steering",
            category = SymptomCategory.BRAKE_SUSPENSION,
            promptFa = "مشکل فرمان به کدام شکل است؟",
            options = listOf(
                QuestionOption(
                    id = "brk_st_pull",
                    labelFa = "در مسیر صاف فرمان را رها می‌کنم خودرو به چپ یا راست می‌کشد",
                    causeWeights = mapOf("steering_alignment_tire" to 60),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "brk_st_heavy",
                    labelFa = "فرمان سنگین شده یا در چرخاندن کامل صدای زوزه هیدرولیک می‌دهد",
                    causeWeights = mapOf("power_steering_pump_leak" to 65),
                    nextQuestionId = null
                )
            )
        ),

        // ==================== 6. ELECTRICAL & WARNING LIGHTS ====================
        DiagnosticQuestion(
            id = "elc_q1",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            promptFa = "کدام چراغ هشدار پشت آمپر روشن شده یا چه مشکل برقی وجود دارد؟",
            options = listOf(
                QuestionOption(
                    id = "elc_battery",
                    labelFa = "چراغ قرمز باتری روشن مانده یا نور چراغ‌ها و شیشه‌بالابر ضعیف شده",
                    causeWeights = mapOf("alternator_charging_fault" to 65, "weak_battery_terminals" to 20),
                    nextQuestionId = "elc_q2_bat"
                ),
                QuestionOption(
                    id = "elc_oil",
                    labelFa = "چراغ قرمز قوری روغن روشن شده یا چشمک می‌زند",
                    causeWeights = mapOf("oil_pressure_warning" to 80),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "elc_check",
                    labelFa = "چراغ زرد/نارنجی چک موتور (Check Engine) روشن یا چشمک‌زن است",
                    causeWeights = mapOf("check_engine_sensor_fault" to 55, "spark_plug_coil_misfire" to 25),
                    nextQuestionId = "elc_q2_check"
                ),
                QuestionOption(
                    id = "elc_abs",
                    labelFa = "چراغ زرد ABS روشن مانده است",
                    causeWeights = mapOf("abs_wheel_sensor_fault" to 75),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "elc_q2_bat",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            promptFa = "آیا هم‌زمان فرمان هم سفت شده یا آمپر آب در حال بالا رفتن است؟",
            options = listOf(
                QuestionOption(
                    id = "elc_bat_belt",
                    labelFa = "بله! فرمان هم سفت شده یا آمپر آب بالا می‌رود",
                    causeWeights = mapOf("alternator_charging_fault" to 45, "belt_squeal_tensioner" to 25),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "elc_bat_only",
                    labelFa = "خیر، فقط چراغ باتری روشن است و خودرو نرمال حرکت می‌کند",
                    causeWeights = mapOf("alternator_charging_fault" to 40),
                    nextQuestionId = null
                )
            )
        ),
        DiagnosticQuestion(
            id = "elc_q2_check",
            category = SymptomCategory.ELECTRICAL_LIGHTS,
            promptFa = "وضعیت چراغ چک و کارکرد موتور در حال حاضر چگونه است؟",
            options = listOf(
                QuestionOption(
                    id = "elc_chk_blink",
                    labelFa = "چراغ چک چشمک می‌زند و موتور می‌لرزد یا ریپ می‌زند",
                    causeWeights = mapOf("spark_plug_coil_misfire" to 65, "check_engine_sensor_fault" to 20),
                    nextQuestionId = null
                ),
                QuestionOption(
                    id = "elc_chk_solid",
                    labelFa = "چراغ چک ثابت است و موتور تقریباً عادی کار می‌کند",
                    causeWeights = mapOf("check_engine_sensor_fault" to 55, "throttle_iac_dirty" to 15),
                    nextQuestionId = null
                )
            )
        )
    ).associateBy { it.id }

    fun getFirstQuestion(category: SymptomCategory): DiagnosticQuestion {
        val rootId = when (category) {
            SymptomCategory.STARTING -> "start_q1"
            SymptomCategory.SOUNDS -> "sound_q1"
            SymptomCategory.VIBRATION -> "vib_q1"
            SymptomCategory.THERMAL_SMOKE -> "thm_q1"
            SymptomCategory.BRAKE_SUSPENSION -> "brk_q1"
            SymptomCategory.ELECTRICAL_LIGHTS -> "elc_q1"
        }
        return questions.getValue(rootId)
    }

    fun getQuestionById(id: String): DiagnosticQuestion? = questions[id]

    fun allQuestions(): Collection<DiagnosticQuestion> = questions.values
}
