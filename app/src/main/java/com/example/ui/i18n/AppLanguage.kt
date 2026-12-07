package com.example.ui.i18n

import androidx.compose.runtime.Immutable

enum class AppLanguage(val code: String, val badgeLabel: String, val fullLabel: String) {
    ENGLISH("en", "EN", "English"),
    HINDI("hi", "हिं", "हिन्दी");

    fun toggle(): AppLanguage = if (this == ENGLISH) HINDI else ENGLISH
}

@Immutable
data class BilingualText(
    val en: String,
    val hi: String,
) {
    fun resolve(language: AppLanguage): String = when (language) {
        AppLanguage.ENGLISH -> en
        AppLanguage.HINDI -> hi
    }
}

fun bt(en: String, hi: String): BilingualText = BilingualText(en = en, hi = hi)

fun tr(language: AppLanguage, en: String, hi: String): String =
    if (language == AppLanguage.HINDI) hi else en
