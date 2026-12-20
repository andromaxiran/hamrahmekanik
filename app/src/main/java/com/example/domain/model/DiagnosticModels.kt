package com.example.domain.model

enum class ThemeMode {
    SYSTEM,
    LIGHT,
    DARK
}

enum class SafetyUrgency(
    val labelFa: String,
    val adviceFa: String
) {
    SAFE(
        labelFa = "وضعیت کم‌خطر (قابل رانندگی با احتیاط)",
        adviceFa = "می‌توانید با احتیاط تا مقصد یا تعمیرگاه برانید، اما پیگیری آن را به تعویق نیندازید."
    ),
    CAUTION(
        labelFa = "نیاز به بررسی سریع در تعمیرگاه",
        adviceFa = "از فشار آوردن به خودرو و سرعت بالا خودداری کنید و در اولین فرصت بررسی نمایید."
    ),
    CRITICAL(
        labelFa = "هشدار توقف فوری! خطر آسیب جدی یا ایمنی",
        adviceFa = "بلافاصله در محل امن توقف کنید و خودرو را خاموش نمایید. ادامه حرکت ممکن است باعث خرابی سنگین یا حادثه شود."
    )
}

enum class VehiclePlatform(val labelFa: String) {
    GENERAL("عمومی / سایر خودروها"),
    PEUGEOT_TU5("پژو ۲۰۶ تیپ ۵ / ۲۰۷ / رانا / پارس TU5"),
    PEUGEOT_XU7("پژو ۴۰۵ / پارس / سمند XU7"),
    PRIDE_M13("پراید (انژکتور / یورو ۴)"),
    TIBA_M15("تیبا / ساینا / کوئیک (موتور M15)"),
    EF7_SAMAND_DENA("سمند EF7 / سورن / دنا / دنا پلاس"),
    L90_K4M("تندر ۹۰ / ال۹۰ / ساندرو (K4M)")
}

data class VehicleProfile(
    val id: String,
    val nameFa: String,
    val subtitleFa: String,
    val platform: VehiclePlatform,
    val commonQuirksFa: String
)

enum class SymptomCategory(
    val id: String,
    val titleFa: String,
    val subtitleFa: String
) {
    STARTING(
        id = "starting",
        titleFa = "استارت و روشن نشدن",
        subtitleFa = "تک‌استارت، استارت نخوردن یا خاموشی ناگهانی"
    ),
    SOUNDS(
        id = "sounds",
        titleFa = "صداهای غیرعادی",
        subtitleFa = "تق‌تق، سوت تسمه، زوزه، صدای چرخ و موتور"
    ),
    VIBRATION(
        id = "vibration",
        titleFa = "لرزش و افت شتاب",
        subtitleFa = "لرزش درجا، ریپ زدن، کپ کردن و ضعف کشش"
    ),
    THERMAL_SMOKE(
        id = "thermal_smoke",
        titleFa = "آمپر آب، دود و بو",
        subtitleFa = "داغ کردن موتور، دود اگزوز، بوی بنزین یا سوختگی"
    ),
    BRAKE_SUSPENSION(
        id = "brake_suspension",
        titleFa = "ترمز، فرمان و جلوبندی",
        subtitleFa = "کشیدن فرمان، ضعف ترمز، سفت شدن یا کوبش"
    ),
    ELECTRICAL_LIGHTS(
        id = "electrical_lights",
        titleFa = "برق و چراغ‌های هشدار",
        subtitleFa = "چراغ چک، باتری، روغن، ABS و افت ولتاژ"
    )
}

data class ObdCodeInfo(
    val code: String,
    val titleFa: String,
    val descriptionFa: String,
    val severity: SafetyUrgency,
    val commonCausesFa: List<String>,
    val affectedVehiclesFa: String
)

data class DiagnosisCause(
    val id: String,
    val category: SymptomCategory,
    val titleFa: String,
    val summaryFa: String,
    val urgency: SafetyUrgency,
    val diyChecksFa: List<String>,
    val mechanicActionFa: String,
    val relatedObdCodes: List<String> = emptyList(),
    val platformBoosts: Map<VehiclePlatform, Int> = emptyMap(),
    val keywords: List<String> = emptyList()
)

data class QuestionOption(
    val id: String,
    val labelFa: String,
    val causeWeights: Map<String, Int>,
    val nextQuestionId: String? = null
)

data class DiagnosticQuestion(
    val id: String,
    val category: SymptomCategory,
    val promptFa: String,
    val helperHintFa: String? = null,
    val options: List<QuestionOption>
)

data class WizardStepRecord(
    val question: DiagnosticQuestion,
    val selectedOption: QuestionOption? = null
)

data class ScoredDiagnosis(
    val cause: DiagnosisCause,
    val confidencePercent: Int,
    val matchedReasonsFa: List<String>
)

data class DiagnosticResultSummary(
    val vehicle: VehicleProfile,
    val category: SymptomCategory,
    val topUrgency: SafetyUrgency,
    val diagnoses: List<ScoredDiagnosis>,
    val answeredStepsSummary: String
)
