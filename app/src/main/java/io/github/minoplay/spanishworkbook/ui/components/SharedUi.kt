package io.github.minoplay.spanishworkbook.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Chat
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.BookmarkAdd
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Flight
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Laptop
import androidx.compose.material.icons.rounded.Mood
import androidx.compose.material.icons.rounded.Restaurant
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.WavingHand
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

fun categoryIcon(iconName: String): ImageVector = when (iconName) {
    "waving_hand" -> Icons.Rounded.WavingHand
    "restaurant" -> Icons.Rounded.Restaurant
    "flight" -> Icons.Rounded.Flight
    "home" -> Icons.Rounded.Home
    "schedule" -> Icons.Rounded.Schedule
    "laptop" -> Icons.Rounded.Laptop
    "groups" -> Icons.Rounded.Groups
    "bolt" -> Icons.Rounded.Bolt
    "chat" -> Icons.AutoMirrored.Rounded.Chat
    "favorite" -> Icons.Rounded.Favorite
    "forum" -> Icons.Rounded.Forum
    "mood" -> Icons.Rounded.Mood
    "bookmark_add" -> Icons.Rounded.BookmarkAdd
    else -> Icons.AutoMirrored.Rounded.MenuBook
}

@Composable
fun AudioButtons(
    enabled: Boolean,
    onPlayNormal: () -> Unit,
    onPlaySlow: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        FilledTonalButton(
            onClick = onPlayNormal,
            enabled = enabled,
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.filledTonalButtonColors(
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
            ),
        ) {
            Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Listen")
            Spacer(Modifier.width(6.dp))
            Text("Listen")
        }
        OutlinedButton(
            onClick = onPlaySlow,
            enabled = enabled,
            shape = RoundedCornerShape(14.dp),
        ) {
            Icon(Icons.Rounded.SlowMotionVideo, contentDescription = "Listen slowly")
            Spacer(Modifier.width(6.dp))
            Text("Slow")
        }
    }
}
