package com.example.domain.engine

import com.example.data.knowledge.DiagnosticCausesCatalog
import com.example.data.knowledge.ObdCatalog
import com.example.domain.model.DiagnosisCause
import com.example.domain.model.DiagnosticResultSummary
import com.example.domain.model.ObdCodeInfo
import com.example.domain.model.SafetyUrgency
import com.example.domain.model.SymptomCategory
import com.example.domain.model.VehicleProfile
import com.example.domain.model.WizardStepRecord

object DiagnosticEngine {

    fun evaluate(
        vehicle: VehicleProfile,
        category: SymptomCategory,
        steps: List<WizardStepRecord>
    ): DiagnosticResultSummary {
        val scoreMap = mutableMapOf<String, Int>()
        val reasonsMap = mutableMapOf<String, MutableList<String>>()

        steps.forEach { step ->
            val selected = step.selectedOption ?: return@forEach
            selected.causeWeights.forEach { (causeId, weight) ->
                scoreMap[causeId] = (scoreMap[causeId] ?: 0) + weight
                reasonsMap.getOrPut(causeId) { mutableListOf() }.add(selected.labelFa)
            }
        }

        val candidateCauses = DiagnosticCausesCatalog.causes
            .filter { scoreMap.containsKey(it.id) || it.category == category }
            .mapNotNull { cause ->
                val symptomScore = scoreMap[cause.id] ?: 0
                if (symptomScore <= 0) return@mapNotNull null
                val platformBoost = cause.platformBoosts[vehicle.platform] ?: 0
                val totalScore = symptomScore + platformBoost
                cause to totalScore
            }
            .sortedByDescending { it.second }
            .take(4)

        val maxScore = candidateCauses.maxOfOrNull { it.second }?.coerceAtLeast(1) ?: 1
        val scoredList = candidateCauses.mapIndexed { index, (cause, score) ->
            // Scale relative to top score while reflecting real separation
            val rawRatio = score.toFloat() / maxScore.toFloat()
            val calibratedPercent = when (index) {
                0 -> (74 + (score.coerceAtMost(120) / 8)).coerceIn(70, 94)
                else -> (rawRatio * 84f).toInt().coerceIn(24, 82)
            }
            val reasons = reasonsMap[cause.id]?.distinct().orEmpty().toMutableList()
            if ((cause.platformBoosts[vehicle.platform] ?: 0) > 0) {
                reasons.add("تطابق بالا با ساختار فنی ${vehicle.nameFa}")
            }
            com.example.domain.model.ScoredDiagnosis(
                cause = cause,
                confidencePercent = calibratedPercent,
                matchedReasonsFa = reasons
            )
        }

        val topUrgency = scoredList.firstOrNull()?.cause?.urgency
            ?: scoredList.maxByOrNull { it.cause.urgency.ordinal }?.cause?.urgency
            ?: SafetyUrgency.CAUTION

        val stepsSummary = steps.mapNotNull { it.selectedOption?.labelFa }
            .joinToString(" ← ")

        return DiagnosticResultSummary(
            vehicle = vehicle,
            category = category,
            topUrgency = topUrgency,
            diagnoses = scoredList,
            answeredStepsSummary = stepsSummary
        )
    }

    data class SearchResults(
        val causes: List<DiagnosisCause>,
        val obdCodes: List<ObdCodeInfo>
    )

    fun search(query: String, categoryFilter: SymptomCategory? = null): SearchResults {
        val normalizedQuery = normalizeText(query)

        val filteredCauses = DiagnosticCausesCatalog.causes.filter { cause ->
            val matchesCategory = categoryFilter == null || cause.category == categoryFilter
            if (!matchesCategory) return@filter false
            if (normalizedQuery.isBlank()) return@filter true

            normalizeText(cause.titleFa).contains(normalizedQuery) ||
                normalizeText(cause.summaryFa).contains(normalizedQuery) ||
                cause.keywords.any { normalizeText(it).contains(normalizedQuery) } ||
                cause.relatedObdCodes.any { normalizeText(it).contains(normalizedQuery) }
        }

        val filteredObd = if (categoryFilter != null && normalizedQuery.isBlank()) {
            emptyList()
        } else {
            ObdCatalog.codes.filter { obd ->
                if (normalizedQuery.isBlank()) {
                    true
                } else {
                    normalizeText(obd.code).contains(normalizedQuery) ||
                        normalizeText(obd.titleFa).contains(normalizedQuery) ||
                        normalizeText(obd.descriptionFa).contains(normalizedQuery) ||
                        obd.commonCausesFa.any { normalizeText(it).contains(normalizedQuery) }
                }
            }
        }

        return SearchResults(causes = filteredCauses, obdCodes = filteredObd)
    }

    fun normalizeText(input: String): String {
        return input
            .trim()
            .lowercase()
            .replace('ي', 'ی')
            .replace('ى', 'ی')
            .replace('ك', 'ک')
            .replace('ة', 'ه')
            .replace('ؤ', 'و')
            .replace('إ', 'ا')
            .replace('أ', 'ا')
            .replace('۰', '0')
            .replace('۱', '1')
            .replace('۲', '2')
            .replace('۳', '3')
            .replace('۴', '4')
            .replace('۵', '5')
            .replace('۶', '6')
            .replace('۷', '7')
            .replace('۸', '8')
            .replace('۹', '9')
    }
}
