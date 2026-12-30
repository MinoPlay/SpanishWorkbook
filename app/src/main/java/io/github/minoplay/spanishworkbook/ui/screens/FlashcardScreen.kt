package io.github.minoplay.spanishworkbook.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import io.github.minoplay.spanishworkbook.model.PracticeDirection
import io.github.minoplay.spanishworkbook.model.VocabWord
import io.github.minoplay.spanishworkbook.ui.components.AudioButtons
import kotlin.random.Random

@Composable
fun FlashcardScreen(
    title: String,
    initialWords: List<VocabWord>,
    direction: PracticeDirection,
    autoPlayAudio: Boolean,
    audioReady: Boolean,
    onSpeak: (String, Boolean) -> Unit,
    onWordResult: (wordId: String, mastered: Boolean) -> Unit,
    onSwitchToQuiz: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val queue = remember(initialWords) {
        mutableStateListOf<VocabWord>().apply { addAll(initialWords.shuffled()) }
    }
    var cardIsSpanishPrompt by remember { mutableStateOf(true) }
    var isFlipped by remember { mutableStateOf(false) }
    var gotItCount by remember { mutableIntStateOf(0) }
    var reviewAgainCount by remember { mutableIntStateOf(0) }
    var sessionFinished by remember { mutableStateOf(false) }
    var cardNonce by remember { mutableIntStateOf(0) }

    val currentWord = queue.firstOrNull()
    val totalInitial = initialWords.size.coerceAtLeast(1)

    LaunchedEffect(cardNonce, currentWord?.id, direction) {
        val resolvedEsToEn = when (direction) {
            PracticeDirection.ES_TO_EN -> true
            PracticeDirection.EN_TO_ES -> false
            PracticeDirection.MIXED -> Random.nextBoolean()
        }
        cardIsSpanishPrompt = resolvedEsToEn
        isFlipped = false
        if (autoPlayAudio && audioReady && resolvedEsToEn && currentWord != null) {
            onSpeak(currentWord.spanish, false)
        }
    }

    LaunchedEffect(isFlipped) {
        if (isFlipped && autoPlayAudio && audioReady && !cardIsSpanishPrompt && currentWord != null) {
            onSpeak(currentWord.spanish, false)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Back")
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(text = title, style = MaterialTheme.typography.titleLarge)
                Text(
                    text = if (sessionFinished) {
                        "Session complete"
                    } else {
                        "${queue.size} remaining · ${direction.shortLabel}"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }

        LinearProgressIndicator(
            progress = {
                if (sessionFinished) 1f else gotItCount.toFloat() / totalInitial.toFloat()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(6.dp)),
            strokeCap = StrokeCap.Round,
        )

        Spacer(Modifier.height(16.dp))

        if (sessionFinished || currentWord == null) {
            SessionCompleteView(
                gotItCount = gotItCount,
                reviewAgainCount = reviewAgainCount,
                onRestart = {
                    queue.clear()
                    queue.addAll(initialWords.shuffled())
                    gotItCount = 0
                    reviewAgainCount = 0
                    sessionFinished = false
                    cardNonce++
                },
                onSwitchToQuiz = onSwitchToQuiz,
                onBack = onBack,
            )
        } else {
            // Card area
            AnimatedContent(
                targetState = "${currentWord.id}_${isFlipped}_$cardNonce",
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                label = "flashcard",
            ) {
                Card(
                    shape = RoundedCornerShape(26.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (isFlipped) {
                            MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f)
                        } else {
                            MaterialTheme.colorScheme.surfaceVariant
                        },
                    ),
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { isFlipped = !isFlipped },
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center,
                    ) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                        ) {
                            Text(
                                text = (if (cardIsSpanishPrompt) "ES → EN" else "EN → ES") +
                                    " · ${currentWord.partOfSpeech}",
                                style = MaterialTheme.typography.labelMedium,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        Spacer(Modifier.height(26.dp))

                        val promptText = if (cardIsSpanishPrompt) currentWord.spanish else currentWord.english
                        val answerText = if (cardIsSpanishPrompt) currentWord.english else currentWord.spanish

                        Text(
                            text = promptText,
                            style = MaterialTheme.typography.displaySmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                        )

                        if (cardIsSpanishPrompt) {
                            if (currentWord.phoneticHint.isNotBlank()) {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = currentWord.phoneticHint,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontStyle = FontStyle.Italic,
                                    textAlign = TextAlign.Center,
                                )
                            }
                            Spacer(Modifier.height(16.dp))
                            AudioButtons(
                                enabled = audioReady,
                                onPlayNormal = { onSpeak(currentWord.spanish, false) },
                                onPlaySlow = { onSpeak(currentWord.spanish, true) },
                            )
                        }

                        Spacer(Modifier.height(24.dp))

                        if (isFlipped) {
                            HorizontalDivider(
                                modifier = Modifier.fillMaxWidth(0.7f),
                                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f),
                            )
                            Spacer(Modifier.height(20.dp))

                            Text(
                                text = answerText,
                                style = MaterialTheme.typography.headlineMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                            )

                            if (!cardIsSpanishPrompt) {
                                if (currentWord.phoneticHint.isNotBlank()) {
                                    Spacer(Modifier.height(6.dp))
                                    Text(
                                        text = currentWord.phoneticHint,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontStyle = FontStyle.Italic,
                                        textAlign = TextAlign.Center,
                                    )
                                }
                                Spacer(Modifier.height(12.dp))
                                AudioButtons(
                                    enabled = audioReady,
                                    onPlayNormal = { onSpeak(currentWord.spanish, false) },
                                    onPlaySlow = { onSpeak(currentWord.spanish, true) },
                                )
                            }

                            if (currentWord.exampleEs.isNotBlank() || currentWord.mxNote != null) {
                                Spacer(Modifier.height(20.dp))

                                Surface(
                                    shape = RoundedCornerShape(16.dp),
                                    color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        if (currentWord.exampleEs.isNotBlank()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                            ) {
                                                Text(
                                                    text = "Example",
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.secondary,
                                                )
                                                TextButton(
                                                    onClick = { onSpeak(currentWord.exampleEs, false) },
                                                    enabled = audioReady,
                                                ) {
                                                    Icon(
                                                        Icons.AutoMirrored.Rounded.VolumeUp,
                                                        contentDescription = "Play example",
                                                        modifier = Modifier.size(16.dp),
                                                    )
                                                    Spacer(Modifier.width(4.dp))
                                                    Text("Hear sentence")
                                                }
                                            }
                                            Text(
                                                text = currentWord.exampleEs,
                                                style = MaterialTheme.typography.bodyLarge,
                                                fontWeight = FontWeight.Medium,
                                            )
                                            if (currentWord.exampleEn.isNotBlank()) {
                                                Text(
                                                    text = currentWord.exampleEn,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                )
                                            }
                                        }
                                        if (currentWord.mxNote != null) {
                                            if (currentWord.exampleEs.isNotBlank()) Spacer(Modifier.height(6.dp))
                                            Text(
                                                text = "Mexico note: ${currentWord.mxNote}",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = MaterialTheme.colorScheme.primary,
                                            )
                                        }
                                    }
                                }
                            }
                        } else {
                            Text(
                                text = "Tap card to reveal translation",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Controls
            if (!isFlipped) {
                Button(
                    onClick = { isFlipped = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                ) {
                    Text("Show Answer")
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedButton(
                        onClick = {
                            onWordResult(currentWord.id, false)
                            reviewAgainCount++
                            queue.removeAt(0)
                            val insertAt = minOf(queue.size, 3)
                            queue.add(insertAt, currentWord)
                            cardNonce++
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                    ) {
                        Icon(Icons.Rounded.Replay, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Again")
                    }
                    Button(
                        onClick = {
                            onWordResult(currentWord.id, true)
                            gotItCount++
                            queue.removeAt(0)
                            if (queue.isEmpty()) {
                                sessionFinished = true
                            } else {
                                cardNonce++
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.secondary,
                        ),
                    ) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Got it")
                    }
                }
            }
            Spacer(Modifier.height(10.dp))
        }
    }
}

@Composable
private fun SessionCompleteView(
    gotItCount: Int,
    reviewAgainCount: Int,
    onRestart: () -> Unit,
    onSwitchToQuiz: () -> Unit,
    onBack: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
            modifier = Modifier.padding(24.dp),
        ) {
            Icon(
                Icons.Rounded.School,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.size(56.dp),
            )
            Text(
                text = "¡Buen trabajo!",
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.primary,
            )
            Text(
                text = "You mastered $gotItCount cards" +
                    if (reviewAgainCount > 0) " ($reviewAgainCount re-practiced)." else ".",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = onRestart,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
            ) {
                Text("Practice Again")
            }
            OutlinedButton(
                onClick = onSwitchToQuiz,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
            ) {
                Text("Try Multiple-Choice Quiz")
            }
            TextButton(onClick = onBack) {
                Text("Back to Categories")
            }
        }
    }
}
