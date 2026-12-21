package com.example.domain.util

import java.text.NumberFormat
import java.util.Calendar
import java.util.Locale

data class JalaliDate(
    val year: Int,
    val month: Int,
    val day: Int
) {
    val monthNameFa: String
        get() = MONTH_NAMES.getOrElse(month - 1) { "" }

    val yearMonthKey: String
        get() = "%04d-%02d".format(Locale.US, year, month)

    fun formatShortFa(): String = "$day $monthNameFa $year"

    fun formatMonthYearFa(): String = "$monthNameFa $year"

    companion object {
        val MONTH_NAMES = listOf(
            "فروردین", "اردیبهشت", "خرداد",
            "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر",
            "دی", "بهمن", "اسفند"
        )

        fun fromMillis(millis: Long): JalaliDate {
            val cal = Calendar.getInstance().apply { timeInMillis = millis }
            return gregorianToJalali(
                cal.get(Calendar.YEAR),
                cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH)
            )
        }

        fun gregorianToJalali(gy: Int, gm: Int, gd: Int): JalaliDate {
            val gdm = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
            val gy2 = if (gm > 2) gy + 1 else gy
            var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) +
                ((gy2 + 399) / 400) + gd + gdm[gm - 1]
            var jy = -1595 + (33 * (days / 12053))
            days %= 12053
            jy += 4 * (days / 1461)
            days %= 1461
            if (days > 365) {
                jy += (days - 1) / 365
                days = (days - 1) % 365
            }
            val jm: Int
            val jd: Int
            if (days < 186) {
                jm = 1 + (days / 31)
                jd = 1 + (days % 31)
            } else {
                jm = 7 + ((days - 186) / 30)
                jd = 1 + ((days - 186) % 30)
            }
            return JalaliDate(jy, jm, jd)
        }
    }
}

fun formatToman(amount: Long): String {
    val formatter = NumberFormat.getIntegerInstance(Locale.US)
    return "${formatter.format(amount)} تومان"
}

fun formatKm(km: Int): String {
    val formatter = NumberFormat.getIntegerInstance(Locale.US)
    return "${formatter.format(km)} کیلومتر"
}
