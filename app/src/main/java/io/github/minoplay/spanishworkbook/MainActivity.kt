package io.github.minoplay.spanishworkbook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import io.github.minoplay.spanishworkbook.audio.SpanishSpeaker
import io.github.minoplay.spanishworkbook.data.ProgressStore
import io.github.minoplay.spanishworkbook.ui.SpanishWorkbookApp
import io.github.minoplay.spanishworkbook.ui.theme.SpanishWorkbookTheme

class MainActivity : ComponentActivity() {
    private lateinit var speaker: SpanishSpeaker
    private lateinit var progressStore: ProgressStore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        progressStore = ProgressStore(this)
        speaker = SpanishSpeaker(this)

        setContent {
            SpanishWorkbookTheme {
                SpanishWorkbookApp(
                    progressStore = progressStore,
                    speaker = speaker,
                )
            }
        }
    }

    override fun onResume() {
        super.onResume()
        speaker.refreshVoices()
    }

    override fun onDestroy() {
        speaker.shutdown()
        super.onDestroy()
    }
}
