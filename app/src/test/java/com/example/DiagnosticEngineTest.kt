package com.example

import com.example.data.knowledge.DecisionTreeCatalog
import com.example.data.knowledge.DiagnosticCausesCatalog
import com.example.data.knowledge.ObdCatalog
import com.example.data.knowledge.VehicleCatalog
import com.example.domain.engine.DiagnosticEngine
import com.example.domain.model.SafetyUrgency
import com.example.domain.model.SymptomCategory
import com.example.domain.model.WizardStepRecord
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DiagnosticEngineTest {

    @Test
    fun `decision tree references valid questions and causes`() {
        SymptomCategory.entries.forEach { category ->
            val first = DecisionTreeCatalog.getFirstQuestion(category)
            assertEquals(category, first.category)
        }

        DecisionTreeCatalog.allQuestions().forEach { question ->
            assertTrue("Question ${question.id} must have options", question.options.isNotEmpty())
            question.options.forEach { option ->
                assertTrue("Option ${option.id} must weight at least one cause", option.causeWeights.isNotEmpty())
                option.causeWeights.keys.forEach { causeId ->
                    assertNotNull("Unknown causeId: $causeId", DiagnosticCausesCatalog.findById(causeId))
                }
                option.nextQuestionId?.let { nextId ->
                    assertNotNull("Unknown nextQuestionId: $nextId", DecisionTreeCatalog.getQuestionById(nextId))
                }
            }
        }
    }

    @Test
    fun `all related obd codes exist in catalog`() {
        val knownCodes = ObdCatalog.codes.map { it.code }.toSet()
        DiagnosticCausesCatalog.causes.forEach { cause ->
            cause.relatedObdCodes.forEach { code ->
                assertTrue("Missing OBD code $code referenced in ${cause.id}", code in knownCodes)
            }
        }
    }

    @Test
    fun `evaluate peugeot xu7 overheating with milky cap flags critical head gasket`() {
        val xu7 = VehicleCatalog.findById("peugeot_xu7")
        val q1 = DecisionTreeCatalog.getFirstQuestion(SymptomCategory.THERMAL_SMOKE)
        val opt1 = q1.options.first { it.id == "thm_overheat" }
        val q2 = DecisionTreeCatalog.getQuestionById(opt1.nextQuestionId!!)!!
        val opt2 = q2.options.first { it.id == "thm_heat_gasket" }

        val summary = DiagnosticEngine.evaluate(
            vehicle = xu7,
            category = SymptomCategory.THERMAL_SMOKE,
            steps = listOf(
                WizardStepRecord(q1, opt1),
                WizardStepRecord(q2, opt2)
            )
        )

        assertEquals(SafetyUrgency.CRITICAL, summary.topUrgency)
        assertEquals("head_gasket_failure", summary.diagnoses.first().cause.id)
        assertTrue(summary.diagnoses.first().confidencePercent >= 70)
    }

    @Test
    fun `search normalizes persian variants and obd codes`() {
        val obdResult = DiagnosticEngine.search("p0300")
        assertTrue(obdResult.obdCodes.any { it.code == "P0300" })

        val arabicVariantResult = DiagnosticEngine.search("كوئل")
        assertTrue(arabicVariantResult.causes.isNotEmpty())
    }

    @Test
    fun `jalali date conversion and vehicle specs catalog are valid`() {
        // 2026-03-21 is 1405-01-01 (Nowruz 1405)
        val nowruz = com.example.domain.util.JalaliDate.gregorianToJalali(2026, 3, 21)
        assertEquals(1405, nowruz.year)
        assertEquals(1, nowruz.month)
        assertEquals(1, nowruz.day)
        assertEquals("فروردین", nowruz.monthNameFa)

        assertTrue(com.example.data.knowledge.VehicleSpecsCatalog.specs.size >= 8)
        com.example.data.knowledge.VehicleSpecsCatalog.specs.forEach { spec ->
            assertTrue(spec.engineOilSpecFa.isNotBlank())
            assertTrue(spec.tireSpecAndPressureFa.isNotBlank())
        }
    }
}
