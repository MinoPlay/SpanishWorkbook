package io.github.minoplay.spanishworkbook.model

enum class PracticeDirection(val label: String, val shortLabel: String) {
    ES_TO_EN("Spanish → English", "ES → EN"),
    EN_TO_ES("English → Spanish", "EN → ES"),
    MIXED("Mixed", "ES ↔ EN"),
}

enum class PracticeMode(val label: String) {
    FLASHCARDS("Flashcards"),
    QUIZ("Quiz"),
}

data class Category(
    val id: String,
    val titleEn: String,
    val titleEs: String,
    val description: String,
    val iconName: String,
    val accentHex: Long,
)

data class VocabWord(
    val id: String,
    val categoryId: String,
    val spanish: String,
    val english: String,
    val phoneticHint: String,
    val exampleEs: String,
    val exampleEn: String,
    val partOfSpeech: String,
    val mxNote: String? = null,
    val isCustom: Boolean = false,
)
