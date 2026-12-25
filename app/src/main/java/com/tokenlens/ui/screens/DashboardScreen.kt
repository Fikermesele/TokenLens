package com.tokenlens.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tokenlens.ui.components.MetricCard
import com.tokenlens.ui.components.PageColumn
import com.tokenlens.ui.components.SectionTitle

@Composable
fun DashboardScreen() {
    PageColumn {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Column {
                Text("TokenLens", style = MaterialTheme.typography.headlineMedium)
                Text("AI API usage monitor", color = MaterialTheme.colorScheme.onSurfaceVariant, style = MaterialTheme.typography.bodySmall)
            }
            AssistChip(onClick = {}, label = { Text("Demo data") })
        }
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("●", color = MaterialTheme.colorScheme.primary)
                    Text("OpenAI API", style = MaterialTheme.typography.titleMedium)
                }
                Text("Not connected yet", color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text("Connect an API key in Settings to begin tracking real requests.", style = MaterialTheme.typography.bodySmall)
            }
        }
        SectionTitle("Usage overview", "Illustrative figures only")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("Total tokens", "1,482,910", "Last 30 days", Modifier.weight(1f))
            MetricCard("API spending", "$18.42", "Demo amount", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("Input tokens", "1,041,280", "70.2% of total", Modifier.weight(1f))
            MetricCard("Output tokens", "441,630", "29.8% of total", Modifier.weight(1f))
        }
        SectionTitle("Recent activity")
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("No live requests yet")
                Text("Once TokenLens makes or records API requests, usage details will appear here.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
