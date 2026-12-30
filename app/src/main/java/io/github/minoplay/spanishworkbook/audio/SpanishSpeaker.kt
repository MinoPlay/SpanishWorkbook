package io.github.minoplay.spanishworkbook.audio

import android.content.Context
import android.content.Intent
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale
import java.util.UUID

enum class TtsStatus {
    INITIALIZING,
    READY,
    MISSING_SPANISH_VOICE,
    UNAVAILABLE,
}

class SpanishSpeaker(private val context: Context) : TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var initialized = false

    var status by mutableStateOf(TtsStatus.INITIALIZING)
        private set

    var activeLocaleLabel by mutableStateOf("Mexican Spanish (es-MX)")
        private set

    var isExactMexicanVoice by mutableStateOf(false)
        private set

    var needsMexicanVoiceDownload by mutableStateOf(false)
        private set

    var isSpeaking by mutableStateOf(false)
        private set

    override fun onInit(initStatus: Int) {
        val engine = tts
        if (initStatus != TextToSpeech.SUCCESS || engine == null) {
            status = TtsStatus.UNAVAILABLE
            return
        }

        initialized = true
        engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                isSpeaking = true
            }

            override fun onDone(utteranceId: String?) {
                isSpeaking = false
            }

            @Deprecated("Deprecated in Java")
            override fun onError(utteranceId: String?) {
                isSpeaking = false
            }

            override fun onError(utteranceId: String?, errorCode: Int) {
                isSpeaking = false
            }
        })

        selectBestVoice(engine)
    }

    /**
     * Re-evaluates installed voices (useful after returning from Android TTS Settings).
     */
    fun refreshVoices() {
        val engine = tts ?: return
        if (!initialized) return
        selectBestVoice(engine)
    }

    private fun selectBestVoice(engine: TextToSpeech) {
        val spanishVoices = engine.voices
            ?.filter { it.locale.language.equals("es", ignoreCase = true) }
            .orEmpty()

        val bestVoice = spanishVoices
            .sortedByDescending { voice ->
                scoreSpanishVoice(
                    languageTag = normalizeTag(voice.locale),
                    isNetworkRequired = voice.isNetworkConnectionRequired,
                )
            }
            .firstOrNull()

        if (bestVoice != null) {
            val tag = normalizeTag(bestVoice.locale)
            val isNetwork = bestVoice.isNetworkConnectionRequired
            engine.language = bestVoice.locale
            engine.voice = bestVoice
            activeLocaleLabel = formatVoiceLabel(tag, isNetwork)
            isExactMexicanVoice = tag.equals("es-MX", ignoreCase = true)
            needsMexicanVoiceDownload = !isExactMexicanVoice || isNetwork
            status = TtsStatus.READY
            return
        }

        // Fallback when engine.voices is empty on older/custom TTS implementations.
        val fallbackLocales = listOf(
            Locale.forLanguageTag("es-MX"),
            Locale.forLanguageTag("es-419"),
            Locale.forLanguageTag("es-US"),
            Locale.forLanguageTag("es-CO"),
            Locale.forLanguageTag("es-AR"),
            Locale.forLanguageTag("es-ES"),
            Locale.forLanguageTag("es"),
        )

        val matched = fallbackLocales.firstOrNull { locale ->
            engine.isLanguageAvailable(locale) >= TextToSpeech.LANG_AVAILABLE
        }

        if (matched != null) {
            val tag = normalizeTag(matched)
            engine.language = matched
            activeLocaleLabel = formatVoiceLabel(tag, isNetworkRequired = false)
            isExactMexicanVoice = tag.equals("es-MX", ignoreCase = true)
            needsMexicanVoiceDownload = !isExactMexicanVoice
            status = TtsStatus.READY
        } else {
            activeLocaleLabel = "Mexican Spanish (es-MX)"
            isExactMexicanVoice = false
            needsMexicanVoiceDownload = true
            status = TtsStatus.MISSING_SPANISH_VOICE
        }
    }

    fun speak(text: String, slow: Boolean = false) {
        val engine = tts ?: return
        if (status != TtsStatus.READY) return
        val cleanText = text.replace("¿", "").replace("¡", "").trim()
        if (cleanText.isEmpty()) return

        engine.setSpeechRate(if (slow) 0.65f else 0.96f)
        engine.setPitch(1.0f)
        engine.speak(
            cleanText,
            TextToSpeech.QUEUE_FLUSH,
            null,
            UUID.randomUUID().toString(),
        )
    }

    fun stop() {
        tts?.stop()
        isSpeaking = false
    }

    fun openInstallVoiceData() {
        runCatching {
            val intent = Intent(TextToSpeech.Engine.ACTION_INSTALL_TTS_DATA).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        }
    }

    fun shutdown() {
        initialized = false
        tts?.stop()
        tts?.shutdown()
        tts = null
        isSpeaking = false
    }

    companion object {
        private fun normalizeTag(locale: Locale): String {
            val raw = locale.toLanguageTag()
            if (raw.isNotBlank() && raw != "und") return raw
            return if (locale.country.isNotBlank()) "${locale.language}-${locale.country}" else locale.language
        }

        /**
         * Scores Spanish TTS voices so Mexican Spanish (es-MX) strictly outranks
         * every other locale, even if another locale is offline. Offline beats
         * online only within the same locale.
         */
        fun scoreSpanishVoice(languageTag: String, isNetworkRequired: Boolean): Int {
            val normalized = languageTag.replace('_', '-')
            val baseScore = when {
                normalized.equals("es-MX", ignoreCase = true) -> 200
                normalized.equals("es-419", ignoreCase = true) -> 140
                normalized.equals("es-US", ignoreCase = true) -> 120
                normalized.equals("es-CO", ignoreCase = true) -> 100
                normalized.equals("es-AR", ignoreCase = true) -> 90
                normalized.equals("es-ES", ignoreCase = true) -> 60
                normalized.startsWith("es", ignoreCase = true) -> 50
                else -> 0
            }
            return baseScore + if (!isNetworkRequired && baseScore > 0) 15 else 0
        }

        fun formatVoiceLabel(languageTag: String, isNetworkRequired: Boolean): String {
            val normalized = languageTag.replace('_', '-')
            val suffix = if (isNetworkRequired) " · online" else ""
            return when {
                normalized.equals("es-MX", ignoreCase = true) -> "Mexican Spanish (es-MX$suffix)"
                normalized.equals("es-419", ignoreCase = true) -> "Fallback: LatAm Spanish (es-419$suffix)"
                normalized.equals("es-US", ignoreCase = true) -> "Fallback: US Spanish (es-US$suffix)"
                normalized.equals("es-CO", ignoreCase = true) -> "Fallback: Colombian Spanish (es-CO$suffix)"
                normalized.equals("es-AR", ignoreCase = true) -> "Fallback: Argentine Spanish (es-AR$suffix)"
                normalized.equals("es-ES", ignoreCase = true) -> "Fallback: Spain Spanish (es-ES$suffix)"
                else -> "Fallback: Spanish ($normalized$suffix)"
            }
        }
    }
}
