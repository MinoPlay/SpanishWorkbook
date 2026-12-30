package io.github.minoplay.spanishworkbook.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import io.github.minoplay.spanishworkbook.audio.SpanishSpeaker
import io.github.minoplay.spanishworkbook.audio.TtsStatus
import io.github.minoplay.spanishworkbook.data.CustomWordStore
import io.github.minoplay.spanishworkbook.data.ProgressStore
import io.github.minoplay.spanishworkbook.data.VocabularyData
import io.github.minoplay.spanishworkbook.model.Category
import io.github.minoplay.spanishworkbook.model.PracticeMode
import io.github.minoplay.spanishworkbook.ui.components.AddWordDialog
import io.github.minoplay.spanishworkbook.ui.screens.FlashcardScreen
import io.github.minoplay.spanishworkbook.ui.screens.HomeScreen
import io.github.minoplay.spanishworkbook.ui.screens.QuizScreen
import io.github.minoplay.spanishworkbook.ui.screens.WordListScreen

private sealed interface Screen {
    data object Home : Screen
    data class Flashcards(val category: Category?) : Screen
    data class Quiz(val category: Category?) : Screen
    data class WordList(val category: Category) : Screen
}

@Composable
fun SpanishWorkbookApp(
    progressStore: ProgressStore,
    customWordStore: CustomWordStore,
    speaker: SpanishSpeaker,
) {
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }
    var masteredIds by remember { mutableStateOf(progressStore.getMasteredIds()) }
    var customWords by remember { mutableStateOf(customWordStore.loadWords()) }
    var streak by remember { mutableIntStateOf(progressStore.getStreak()) }
    var totalReviews by remember { mutableIntStateOf(progressStore.getTotalReviews()) }
    var direction by remember { mutableStateOf(progressStore.getDirection()) }
    var mode by remember { mutableStateOf(progressStore.getMode()) }
    var autoPlayAudio by remember { mutableStateOf(progressStore.getAutoPlayAudio()) }
    var addDialogInitialCategoryId by remember { mutableStateOf<String?>(null) }

    fun recordResult(wordId: String, mastered: Boolean) {
        progressStore.setMastered(wordId, mastered)
        progressStore.recordReview(1)
        masteredIds = progressStore.getMasteredIds()
        streak = progressStore.getStreak()
        totalReviews = progressStore.getTotalReviews()
    }

    val audioReady = speaker.status == TtsStatus.READY
    val allWords = remember(customWords) { VocabularyData.allWords(customWords) }

    addDialogInitialCategoryId?.let { initialCategory ->
        AddWordDialog(
            initialCategoryId = initialCategory,
            audioReady = audioReady,
            onPreviewAudio = { speaker.speak(it, false) },
            onSave = { categoryId, spanish, english, phoneticHint, exampleEs, exampleEn, mxNote ->
                customWordStore.addWord(
                    categoryId = categoryId,
                    spanish = spanish,
                    english = english,
                    phoneticHint = phoneticHint,
                    exampleEs = exampleEs,
                    exampleEn = exampleEn,
                    mxNote = mxNote,
                )
                customWords = customWordStore.loadWords()
                addDialogInitialCategoryId = null
            },
            onDismiss = { addDialogInitialCategoryId = null },
        )
    }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        val contentModifier = Modifier.padding(innerPadding)

        when (val screen = currentScreen) {
            is Screen.Home -> HomeScreen(
                masteredIds = masteredIds,
                customWords = customWords,
                streak = streak,
                totalReviews = totalReviews,
                direction = direction,
                mode = mode,
                autoPlayAudio = autoPlayAudio,
                ttsStatus = speaker.status,
                activeLocaleLabel = speaker.activeLocaleLabel,
                needsMexicanVoiceDownload = speaker.needsMexicanVoiceDownload,
                onDirectionChange = {
                    direction = it
                    progressStore.setDirection(it)
                },
                onModeChange = {
                    mode = it
                    progressStore.setMode(it)
                },
                onAutoPlayChange = {
                    autoPlayAudio = it
                    progressStore.setAutoPlayAudio(it)
                },
                onTestAudio = { speaker.speak("¡Hola! ¿Qué tal? Vamos a practicar español de México.", false) },
                onInstallVoices = { speaker.openInstallVoiceData() },
                onStartPracticeAll = {
                    currentScreen = if (mode == PracticeMode.FLASHCARDS) {
                        Screen.Flashcards(null)
                    } else {
                        Screen.Quiz(null)
                    }
                },
                onStartCategory = { category ->
                    currentScreen = if (mode == PracticeMode.FLASHCARDS) {
                        Screen.Flashcards(category)
                    } else {
                        Screen.Quiz(category)
                    }
                },
                onBrowseCategory = { category ->
                    currentScreen = Screen.WordList(category)
                },
                onAddWordClick = {
                    addDialogInitialCategoryId = VocabularyData.CUSTOM_CATEGORY_ID
                },
                onResetProgress = {
                    progressStore.resetProgress()
                    masteredIds = emptySet()
                    streak = 0
                    totalReviews = 0
                },
                modifier = contentModifier,
            )

            is Screen.Flashcards -> {
                val words = screen.category?.let {
                    VocabularyData.wordsForCategory(it.id, customWords)
                } ?: allWords
                val title = screen.category?.titleEn ?: "All Categories"
                FlashcardScreen(
                    title = title,
                    initialWords = words,
                    direction = direction,
                    autoPlayAudio = autoPlayAudio,
                    audioReady = audioReady,
                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                    onWordResult = ::recordResult,
                    onSwitchToQuiz = { currentScreen = Screen.Quiz(screen.category) },
                    onBack = {
                        speaker.stop()
                        currentScreen = Screen.Home
                    },
                    modifier = contentModifier,
                )
            }

            is Screen.Quiz -> {
                val words = screen.category?.let {
                    VocabularyData.wordsForCategory(it.id, customWords)
                } ?: allWords
                val title = screen.category?.titleEn ?: "All Categories"
                QuizScreen(
                    title = title,
                    initialWords = words,
                    distractorPool = allWords,
                    direction = direction,
                    autoPlayAudio = autoPlayAudio,
                    audioReady = audioReady,
                    onSpeak = { text, slow -> speaker.speak(text, slow) },
                    onWordResult = ::recordResult,
                    onBack = {
                        speaker.stop()
                        currentScreen = Screen.Home
                    },
                    modifier = contentModifier,
                )
            }

            is Screen.WordList -> WordListScreen(
                category = screen.category,
                words = VocabularyData.wordsForCategory(screen.category.id, customWords),
                masteredIds = masteredIds,
                audioReady = audioReady,
                onSpeak = { text, slow -> speaker.speak(text, slow) },
                onToggleMastered = { wordId, isMastered ->
                    progressStore.setMastered(wordId, isMastered)
                    masteredIds = progressStore.getMasteredIds()
                },
                onAddWordClick = {
                    addDialogInitialCategoryId = screen.category.id
                },
                onDeleteCustomWord = { wordId ->
                    customWordStore.deleteWord(wordId)
                    progressStore.setMastered(wordId, false)
                    customWords = customWordStore.loadWords()
                    masteredIds = progressStore.getMasteredIds()
                },
                onStartFlashcards = { currentScreen = Screen.Flashcards(screen.category) },
                onStartQuiz = { currentScreen = Screen.Quiz(screen.category) },
                onBack = {
                    speaker.stop()
                    currentScreen = Screen.Home
                },
                modifier = contentModifier,
            )
        }
    }
}
