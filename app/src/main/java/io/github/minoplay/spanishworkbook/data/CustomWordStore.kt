package io.github.minoplay.spanishworkbook.data

import android.content.Context
import io.github.minoplay.spanishworkbook.model.VocabWord
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

class CustomWordStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadWords(): List<VocabWord> {
        val raw = prefs.getString(KEY_CUSTOM_WORDS, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        VocabWord(
                            id = obj.getString("id"),
                            categoryId = obj.optString("categoryId", VocabularyData.CUSTOM_CATEGORY_ID),
                            spanish = obj.getString("spanish"),
                            english = obj.getString("english"),
                            phoneticHint = obj.optString("phoneticHint", ""),
                            exampleEs = obj.optString("exampleEs", ""),
                            exampleEn = obj.optString("exampleEn", ""),
                            partOfSpeech = obj.optString("partOfSpeech", "Custom"),
                            mxNote = obj.optString("mxNote", "").ifBlank { null },
                            isCustom = true,
                        ),
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun addWord(
        categoryId: String,
        spanish: String,
        english: String,
        phoneticHint: String = "",
        exampleEs: String = "",
        exampleEn: String = "",
        mxNote: String? = null,
    ): VocabWord {
        val word = VocabWord(
            id = "custom_${UUID.randomUUID()}",
            categoryId = categoryId,
            spanish = spanish.trim(),
            english = english.trim(),
            phoneticHint = phoneticHint.trim(),
            exampleEs = exampleEs.trim(),
            exampleEn = exampleEn.trim(),
            partOfSpeech = "Custom",
            mxNote = mxNote?.trim()?.ifBlank { null },
            isCustom = true,
        )
        val updated = listOf(word) + loadWords()
        saveWords(updated)
        return word
    }

    fun deleteWord(wordId: String) {
        val updated = loadWords().filterNot { it.id == wordId }
        saveWords(updated)
    }

    private fun saveWords(words: List<VocabWord>) {
        val array = JSONArray()
        for (word in words) {
            val obj = JSONObject().apply {
                put("id", word.id)
                put("categoryId", word.categoryId)
                put("spanish", word.spanish)
                put("english", word.english)
                put("phoneticHint", word.phoneticHint)
                put("exampleEs", word.exampleEs)
                put("exampleEn", word.exampleEn)
                put("partOfSpeech", word.partOfSpeech)
                put("mxNote", word.mxNote ?: "")
            }
            array.put(obj)
        }
        prefs.edit().putString(KEY_CUSTOM_WORDS, array.toString()).apply()
    }

    companion object {
        private const val PREFS_NAME = "spanish_workbook_custom_words"
        private const val KEY_CUSTOM_WORDS = "custom_words_json"
    }
}
