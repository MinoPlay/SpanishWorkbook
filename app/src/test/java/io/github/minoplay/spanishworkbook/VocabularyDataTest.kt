package io.github.minoplay.spanishworkbook

import io.github.minoplay.spanishworkbook.audio.SpanishSpeaker
import io.github.minoplay.spanishworkbook.data.VocabularyData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class VocabularyDataTest {

    @Test
    fun allCategoriesHaveWords() {
        assertTrue(VocabularyData.categories.isNotEmpty())
        for (category in VocabularyData.categories) {
            val words = VocabularyData.wordsForCategory(category.id)
            assertTrue("Category ${category.id} should have at least 10 words", words.size >= 10)
        }
    }

    @Test
    fun wordIdsAreUniqueAndFieldsNonBlank() {
        val ids = VocabularyData.words.map { it.id }
        assertEquals("Duplicate word IDs found", ids.size, ids.toSet().size)

        val validCategoryIds = VocabularyData.categories.map { it.id }.toSet()
        for (word in VocabularyData.words) {
            assertTrue("Unknown category ${word.categoryId}", word.categoryId in validCategoryIds)
            assertTrue(word.spanish.isNotBlank())
            assertTrue(word.english.isNotBlank())
            assertTrue(word.phoneticHint.isNotBlank())
            assertTrue(word.exampleEs.isNotBlank())
            assertTrue(word.exampleEn.isNotBlank())
        }
    }

    @Test
    fun quizOptionsIncludeTargetAndFourUniqueChoices() {
        for (word in VocabularyData.words.take(25)) {
            val options = VocabularyData.buildQuizOptions(word, randomSeed = 7)
            assertEquals(4, options.size)
            assertTrue(options.any { it.id == word.id })
            assertEquals(4, options.map { it.english.lowercase() }.toSet().size)
        }
    }

    @Test
    fun mexicanExpressionsCategoryIsPopulated() {
        val cat = VocabularyData.categoryById("mexican_expressions")
        assertTrue("Expected mexican_expressions category", cat != null)
        val words = VocabularyData.wordsForCategory("mexican_expressions")
        assertTrue("Expected at least 15 Mexican expressions", words.size >= 15)
        assertTrue(words.any { it.spanish.contains("Mande") })
    }

    @Test
    fun mexicanVoiceStrictlyOutranksOtherLocales() {
        val onlineMx = SpanishSpeaker.scoreSpanishVoice("es-MX", isNetworkRequired = true)
        val offlineMx = SpanishSpeaker.scoreSpanishVoice("es-MX", isNetworkRequired = false)
        val offlineUs = SpanishSpeaker.scoreSpanishVoice("es-US", isNetworkRequired = false)
        val offline419 = SpanishSpeaker.scoreSpanishVoice("es-419", isNetworkRequired = false)
        val offlineEs = SpanishSpeaker.scoreSpanishVoice("es-ES", isNetworkRequired = false)

        assertTrue(offlineMx > onlineMx)
        assertTrue(onlineMx > offline419)
        assertTrue(onlineMx > offlineUs)
        assertTrue(onlineMx > offlineEs)
        assertEquals("Mexican Spanish (es-MX)", SpanishSpeaker.formatVoiceLabel("es-MX", false))
        assertEquals("Fallback: US Spanish (es-US)", SpanishSpeaker.formatVoiceLabel("es-US", false))
    }
}
