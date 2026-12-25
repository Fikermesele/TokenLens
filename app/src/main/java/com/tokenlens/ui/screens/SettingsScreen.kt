package com.tokenlens.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tokenlens.ui.components.PageColumn
import com.tokenlens.ui.components.SectionTitle

@Composable
fun SettingsScreen() {
    var theme by remember { mutableStateOf("System") }
    PageColumn {
        SectionTitle("Settings", "Preferences & data")
        Text("Appearance", style = MaterialTheme.typography.titleMedium)
        Card {
            Column(Modifier.padding(14.dp)) {
                Text("Theme mode")
                Spacer(Modifier.height(8.dp))
                SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
                    listOf("Light", "Dark", "System").forEachIndexed { index, item ->
                        SegmentedButton(
                            selected = theme == item,
                            onClick = { theme = item },
                            shape = SegmentedButtonDefaults.itemShape(index, 3)
                        ) { Text(item) }
                    }
                }
                Text("Theme selection is a visual placeholder in this first build.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        SectionTitle("Provider & security")
        SettingsRow("OpenAI connection", "Not connected")
        SettingsRow("API key management", "Secure on-device storage will be added")
        SectionTitle("Data & privacy")
        SettingsRow("Local usage history", "Stored on this device")
        SettingsRow("Export usage data", "Coming in a later milestone")
        SettingsRow("Privacy & security", "TokenLens does not read ChatGPT app data")
        SectionTitle("About TokenLens")
        Text("Android • Kotlin • Jetpack Compose • v0.1.0", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun SettingsRow(title: String, detail: String) {
    Card {
        Column(Modifier.fillMaxWidth().padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleSmall)
            Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
