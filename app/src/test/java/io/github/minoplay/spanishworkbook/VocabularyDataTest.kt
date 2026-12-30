package io.github.minoplay.spanishworkbook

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
}
