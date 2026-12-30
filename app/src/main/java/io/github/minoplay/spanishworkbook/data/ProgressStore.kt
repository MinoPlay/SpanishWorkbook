package io.github.minoplay.spanishworkbook.data

import android.content.Context
import io.github.minoplay.spanishworkbook.model.PracticeDirection
import io.github.minoplay.spanishworkbook.model.PracticeMode
import java.time.LocalDate

class ProgressStore(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getMasteredIds(): Set<String> =
        prefs.getStringSet(KEY_MASTERED, emptySet())?.toSet() ?: emptySet()

    fun setMastered(wordId: String, mastered: Boolean) {
        val updated = getMasteredIds().toMutableSet()
        if (mastered) updated.add(wordId) else updated.remove(wordId)
        prefs.edit().putStringSet(KEY_MASTERED, updated).apply()
    }

    fun recordReview(count: Int = 1) {
        val today = LocalDate.now().toString()
        val lastDate = prefs.getString(KEY_LAST_DATE, null)
        val currentStreak = prefs.getInt(KEY_STREAK, 0)
        val nextStreak = when (lastDate) {
            today -> if (currentStreak == 0) 1 else currentStreak
            LocalDate.now().minusDays(1).toString() -> currentStreak + 1
            else -> 1
        }
        val total = prefs.getInt(KEY_TOTAL_REVIEWS, 0) + count
        prefs.edit()
            .putString(KEY_LAST_DATE, today)
            .putInt(KEY_STREAK, nextStreak)
            .putInt(KEY_TOTAL_REVIEWS, total)
            .apply()
    }

    fun getStreak(): Int {
        val lastDate = prefs.getString(KEY_LAST_DATE, null) ?: return 0
        val today = LocalDate.now().toString()
        val yesterday = LocalDate.now().minusDays(1).toString()
        return if (lastDate == today || lastDate == yesterday) {
            prefs.getInt(KEY_STREAK, 0)
        } else {
            0
        }
    }

    fun getTotalReviews(): Int = prefs.getInt(KEY_TOTAL_REVIEWS, 0)

    fun getDirection(): PracticeDirection {
        val raw = prefs.getString(KEY_DIRECTION, PracticeDirection.ES_TO_EN.name)
        return runCatching { PracticeDirection.valueOf(raw ?: "") }.getOrDefault(PracticeDirection.ES_TO_EN)
    }

    fun setDirection(direction: PracticeDirection) {
        prefs.edit().putString(KEY_DIRECTION, direction.name).apply()
    }

    fun getMode(): PracticeMode {
        val raw = prefs.getString(KEY_MODE, PracticeMode.FLASHCARDS.name)
        return runCatching { PracticeMode.valueOf(raw ?: "") }.getOrDefault(PracticeMode.FLASHCARDS)
    }

    fun setMode(mode: PracticeMode) {
        prefs.edit().putString(KEY_MODE, mode.name).apply()
    }

    fun getAutoPlayAudio(): Boolean = prefs.getBoolean(KEY_AUTO_PLAY, true)

    fun setAutoPlayAudio(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_PLAY, enabled).apply()
    }

    fun resetProgress() {
        prefs.edit()
            .remove(KEY_MASTERED)
            .remove(KEY_TOTAL_REVIEWS)
            .remove(KEY_STREAK)
            .remove(KEY_LAST_DATE)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "spanish_workbook_prefs"
        private const val KEY_MASTERED = "mastered_ids"
        private const val KEY_STREAK = "streak_days"
        private const val KEY_LAST_DATE = "last_review_date"
        private const val KEY_TOTAL_REVIEWS = "total_reviews"
        private const val KEY_DIRECTION = "direction"
        private const val KEY_MODE = "mode"
        private const val KEY_AUTO_PLAY = "auto_play_audio"
    }
}
