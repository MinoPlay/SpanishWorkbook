package io.github.minoplay.spanishworkbook.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.minoplay.spanishworkbook.data.VocabularyData
import io.github.minoplay.spanishworkbook.model.PracticeDirection
import io.github.minoplay.spanishworkbook.model.VocabWord
import io.github.minoplay.spanishworkbook.ui.components.AudioButtons
import kotlin.random.Random

private data class QuizQuestion(
    val target: VocabWord,
    val options: List<VocabWord>,
    val esToEn: Boolean,
)

@Composable
fun QuizScreen(
    title: String,
    initialWords: List<VocabWord>,
    distractorPool: List<VocabWord>,
    direction: PracticeDirection,
    autoPlayAudio: Boolean,
    audioReady: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onWordResult: (wordId: String, mastered: Boolean) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var restartSeed by remember { mutableIntStateOf(0) }
    val questions = remember(initialWords, direction, restartSeed) {
        val rng = Random(restartSeed + 42)
        initialWords.shuffled(rng).take(minOf(12, initialWords.size)).mapIndexed { idx, word ->
            val esToEn = when (direction) {
                PracticeDirection.ES_TO_EN -> true
                PracticeDirection.EN_TO_ES -> false
                PracticeDirection.MIXED -> rng.nextBoolean()
            }
            QuizQuestion(
                target = word,
                options = VocabularyData.buildQuizOptions(
                    target = word,
                    pool = distractorPool,
                    randomSeed = restartSeed * 100 + idx,
                ),
                esToEn = esToEn,
            )
        }
    }

    var currentIndex by remember(restartSeed) { mutableIntStateOf(0) }
    var selectedWordId by remember(restartSeed) { mutableStateOf<String?>(null) }
    var score by remember(restartSeed) { mutableIntStateOf(0) }
    var finished by remember(restartSeed) { mutableStateOf(false) }

    val question = questions.getOrNull(currentIndex)

    LaunchedEffect(currentIndex, restartSeed) {
        if (question != null && question.esToEn && autoPlayAudio && audioReady) {
            onSpeak(question.target.spanish, false)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(text = "$title Quiz", style = MaterialTheme.typography.titleLarge)
                Text(
                    text = if (finished) {
                        "Final score: $score / ${questions.size}"
                    } else {
                        "Question ${currentIndex + 1} of ${questions.size} · Score $score"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        LinearProgressIndicator(
            progress = {
                if (finished || questions.isEmpty()) 1f else currentIndex.toFloat() / questions.size.toFloat()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(6.dp)),
            strokeCap = StrokeCap.Round,
        )

        Spacer(Modifier.height(16.dp))

        if (finished || question == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.padding(24.dp),
                ) {
                    Icon(
                        Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.size(60.dp),
                    )
                    val pct = if (questions.isNotEmpty()) (score * 100) / questions.size else 0
                    Text(
                        text = "$score / ${questions.size} ($pct%)",
                        style = MaterialTheme.typography.displaySmall,
                    )
                    Text(
                        text = when {
                            pct >= 90 -> "¡Excelente! You know these words cold."
                            pct >= 65 -> "¡Muy bien! Solid progress."
                            else -> "Keep listening and practicing — you'll get there fast."
                        },
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(8.dp))
                    Button(
                        onClick = { restartSeed++ },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                    ) { Text("New Quiz Round") }
                    TextButton(onClick = onBack) { Text("Back to Categories") }
                }
            }
        } else {
            val answered = selectedWordId != null
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                    ),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surface,
                        ) {
                            Text(
                                text = if (question.esToEn) "Spanish → English" else "English → Spanish",
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        Text(
                            text = if (question.esToEn) question.target.spanish else question.target.english,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                        )

                        if (question.esToEn || answered) {
                            AudioButtons(
                                enabled = audioReady,
                                onPlayNormal = { onSpeak(question.target.spanish, false) },
                                onPlaySlow = { onSpeak(question.target.spanish, true) },
                            )
                        }
                    }
                }

                question.options.forEach { option ->
                    val isSelected = selectedWordId == option.id
                    val isCorrect = option.id == question.target.id
                    val label = if (question.esToEn) option.english else option.spanish

                    val containerColor = when {
                        !answered -> MaterialTheme.colorScheme.surface
                        isCorrect -> Color(0xFF15803D).copy(alpha = 0.16f)
                        isSelected && !isCorrect -> Color(0xFFB91C1C).copy(alpha = 0.16f)
                        else -> MaterialTheme.colorScheme.surface.copy(alpha = 0.65f)
                    }
                    val borderColor = when {
                        !answered -> MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                        isCorrect -> Color(0xFF15803D)
                        isSelected && !isCorrect -> Color(0xFFB91C1C)
                        else -> MaterialTheme.colorScheme.outline.copy(alpha = 0.25f)
                    }

                    Surface(
                        onClick = {
                            if (!answered) {
                                selectedWordId = option.id
                                val correct = option.id == question.target.id
                                if (correct) score++
                                onWordResult(question.target.id, correct)
                                if (autoPlayAudio && audioReady && !question.esToEn) {
                                    onSpeak(question.target.spanish, false)
                                }
                            }
                        },
                        shape = RoundedCornerShape(16.dp),
                        color = containerColor,
                        border = BorderStroke(1.5.dp, borderColor),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp, vertical = 16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = if (answered && (isCorrect || isSelected)) {
                                    FontWeight.SemiBold
                                } else {
                                    FontWeight.Normal
                                },
                                modifier = Modifier.weight(1f),
                            )
                            if (answered && isCorrect) {
                                Icon(
                                    Icons.Rounded.CheckCircle,
                                    contentDescription = "Correct",
                                    tint = Color(0xFF15803D),
                                )
                            } else if (answered && isSelected) {
                                Icon(
                                    Icons.Rounded.Cancel,
                                    contentDescription = "Incorrect",
                                    tint = Color(0xFFB91C1C),
                                )
                            }
                        }
                    }
                }

                if (answered) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            Text(
                                text = if (question.target.phoneticHint.isNotBlank()) {
                                    "${question.target.spanish} (${question.target.phoneticHint})"
                                } else {
                                    question.target.spanish
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                            )
                            if (question.target.exampleEs.isNotBlank()) {
                                Text(
                                    text = question.target.exampleEs,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            if (question.target.exampleEn.isNotBlank()) {
                                Text(
                                    text = question.target.exampleEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            if (answered) {
                Button(
                    onClick = {
                        if (currentIndex + 1 >= questions.size) {
                            finished = true
                        } else {
                            currentIndex++
                            selectedWordId = null
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text(if (currentIndex + 1 >= questions.size) "See Results" else "Next Question")
                }
            } else {
                OutlinedButton(
                    onClick = {
                        selectedWordId = "__skipped__"
                        onWordResult(question.target.id, false)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text("Reveal Answer")
                }
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}
