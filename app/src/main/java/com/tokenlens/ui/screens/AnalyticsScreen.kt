package com.tokenlens.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tokenlens.ui.components.MetricCard
import com.tokenlens.ui.components.PageColumn
import com.tokenlens.ui.components.SectionTitle

@Composable
fun AnalyticsScreen() {
    var period by remember { mutableStateOf("Monthly") }
    PageColumn {
        SectionTitle("Analytics", "OpenAI usage breakdown")
        SingleChoiceSegmentedButtonRow(Modifier.fillMaxWidth()) {
            listOf("Daily", "Weekly", "Monthly").forEachIndexed { index, item ->
                SegmentedButton(
                    selected = period == item,
                    onClick = { period = item },
                    shape = SegmentedButtonDefaults.itemShape(index, 3)
                ) { Text(item) }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("Consumption", "1,482,910", "Total tokens", Modifier.weight(1f))
            MetricCard("Total spend", "$18.42", "Demo data", Modifier.weight(1f))
        }
        Card {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Input vs output", style = MaterialTheme.typography.titleMedium)
                LinearProgressIndicator(progress = { 0.702f }, modifier = Modifier.fillMaxWidth())
                Text("Input 70.2%  •  Output 29.8%", style = MaterialTheme.typography.bodySmall)
                Text("Chart data will become live after API usage integration.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        SectionTitle("Model breakdown")
        listOf("gpt-4o", "o1-mini", "gpt-4o-mini", "text-embedding-3-small").forEach {
            ListItem(headlineContent = { Text(it) }, supportingContent = { Text("No live model data yet") })
        }
    }
}
