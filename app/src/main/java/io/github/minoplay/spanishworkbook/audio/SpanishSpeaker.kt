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

    var status by mutableStateOf(TtsStatus.INITIALIZING)
        private set

    var activeLocaleLabel by mutableStateOf("Latin American Spanish")
        private set

    var isSpeaking by mutableStateOf(false)
        private set

    override fun onInit(initStatus: Int) {
        val engine = tts
        if (initStatus != TextToSpeech.SUCCESS || engine == null) {
            status = TtsStatus.UNAVAILABLE
            return
        }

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

        // Prefer Latin American Spanish locales before falling back to any Spanish locale.
        val preferredLocales = listOf(
            Locale.forLanguageTag("es-MX") to "Spanish (Mexico · es-MX)",
            Locale.forLanguageTag("es-419") to "Latin American Spanish (es-419)",
            Locale.forLanguageTag("es-US") to "Spanish (US · es-US)",
            Locale.forLanguageTag("es-CO") to "Spanish (Colombia · es-CO)",
            Locale.forLanguageTag("es-AR") to "Spanish (Argentina · es-AR)",
            Locale.forLanguageTag("es-ES") to "Spanish (Spain fallback · es-ES)",
            Locale.forLanguageTag("es") to "Spanish (es)",
        )

        var selectedLocale: Locale? = null
        var selectedLabel = "Spanish"

        for ((locale, label) in preferredLocales) {
            val result = engine.isLanguageAvailable(locale)
            if (result >= TextToSpeech.LANG_AVAILABLE) {
                engine.language = locale
                selectedLocale = locale
                selectedLabel = label
                break
            }
        }

        if (selectedLocale != null) {
            activeLocaleLabel = selectedLabel
            // Pick a matching offline-capable voice if available for clearer LatAm pronunciation.
            val matchingVoice = engine.voices
                ?.filter { it.locale.language == "es" }
                ?.sortedByDescending { voice ->
                    when (voice.locale.toLanguageTag()) {
                        "es-MX" -> 100
                        "es-419" -> 95
                        "es-US" -> 90
                        "es-CO" -> 85
                        "es-AR" -> 80
                        else -> 50
                    } + if (!voice.isNetworkConnectionRequired) 10 else 0
                }
                ?.firstOrNull()
            if (matchingVoice != null) {
                engine.voice = matchingVoice
            }
            status = TtsStatus.READY
        } else {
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
        tts?.stop()
        tts?.shutdown()
        tts = null
        isSpeaking = false
    }
}
