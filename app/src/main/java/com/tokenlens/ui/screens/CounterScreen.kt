
package com.tokenlens.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tokenlens.ui.components.PageColumn
import com.tokenlens.ui.components.SectionTitle

@Composable
fun CounterScreen() {
    var input by remember { mutableStateOf("") }

    val words = input.trim()
        .split(Regex("\\s+"))
        .count { it.isNotBlank() }

    val chars = input.length

    val estimatedTokens = if (input.isBlank()) {
        0
    } else {
        (chars / 4.0).toInt().coerceAtLeast(1)
    }

    PageColumn {
        SectionTitle("Token Counter", "Offline text estimator")

        Text(
            "Selected tokenizer",
            style = MaterialTheme.typography.labelLarge
        )

        OutlinedTextField(
            value = "Approximate estimate",
            onValueChange = {},
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Tokenizer") }
        )

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 180.dp),
            label = { Text("Prompt or payload text") },
            placeholder = {
                Text("Paste or type text to estimate its size...")
            }
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = { input = "" },
                modifier = Modifier.weight(1f)
            ) {
                Text("Clear")
            }

            TextButton(onClick = { input = "" }) {
                Text("Reset")
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            CounterMetric("Words", words.toString(), Modifier.weight(1f))
            CounterMetric("Characters", chars.toString(), Modifier.weight(1f))
            CounterMetric(
                "Token estimate",
                estimatedTokens.toString(),
                Modifier.weight(1f)
            )
        }

        Text(
            "Token estimate is approximate. Exact counts require the selected model's tokenizer.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun CounterMetric(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(Modifier.padding(12.dp)) {
            Text(label, style = MaterialTheme.typography.labelSmall)
            Text(value, style = MaterialTheme.typography.titleMedium)
        }
    }
}
