package io.github.minoplay.spanishworkbook.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import io.github.minoplay.spanishworkbook.data.VocabularyData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddWordDialog(
    initialCategoryId: String,
    audioReady: Boolean,
    onPreviewAudio: (String) -> Unit,
    onSave: (
        categoryId: String,
        spanish: String,
        english: String,
        phoneticHint: String,
        exampleEs: String,
        exampleEn: String,
        mxNote: String?,
    ) -> Unit,
    onDismiss: () -> Unit,
) {
    var selectedCategoryId by remember { mutableStateOf(initialCategoryId) }
    var categoryExpanded by remember { mutableStateOf(false) }
    var spanish by remember { mutableStateOf("") }
    var english by remember { mutableStateOf("") }
    var exampleEs by remember { mutableStateOf("") }
    var exampleEn by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }

    val selectedCategory = VocabularyData.categoryById(selectedCategoryId)
        ?: VocabularyData.categories.first()
    val canSave = spanish.isNotBlank() && english.isNotBlank()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Word or Phrase") },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = it },
                ) {
                    OutlinedTextField(
                        value = selectedCategory.titleEn,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded)
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                            .fillMaxWidth(),
                    )
                    ExposedDropdownMenu(
                        expanded = categoryExpanded,
                        onDismissRequest = { categoryExpanded = false },
                    ) {
                        VocabularyData.categories.forEach { cat ->
                            DropdownMenuItem(
                                text = {
                                    Column {
                                        Text(cat.titleEn, style = MaterialTheme.typography.bodyMedium)
                                        Text(
                                            cat.titleEs,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                },
                                onClick = {
                                    selectedCategoryId = cat.id
                                    categoryExpanded = false
                                },
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = spanish,
                    onValueChange = { spanish = it },
                    label = { Text("Spanish word or phrase *") },
                    placeholder = { Text("e.g., ¿Cómo amaneciste?") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                if (spanish.isNotBlank() && audioReady) {
                    OutlinedButton(
                        onClick = { onPreviewAudio(spanish) },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = null)
                        Spacer(Modifier.width(6.dp))
                        Text("Preview pronunciation")
                    }
                }

                OutlinedTextField(
                    value = english,
                    onValueChange = { english = it },
                    label = { Text("English meaning *") },
                    placeholder = { Text("e.g., How did you wake up?") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                OutlinedTextField(
                    value = exampleEs,
                    onValueChange = { exampleEs = it },
                    label = { Text("Example sentence in Spanish (optional)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                OutlinedTextField(
                    value = exampleEn,
                    onValueChange = { exampleEn = it },
                    label = { Text("Example meaning in English (optional)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Note (optional)") },
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth(),
                )

                Spacer(Modifier.height(2.dp))
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "* Saved locally on this device and included in flashcards & quizzes.",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onSave(
                        selectedCategoryId,
                        spanish,
                        english,
                        "",
                        exampleEs,
                        exampleEn,
                        note.ifBlank { null },
                    )
                },
                enabled = canSave,
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        },
    )
}
