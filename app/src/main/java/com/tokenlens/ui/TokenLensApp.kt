package com.tokenlens.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Analytics
import androidx.compose.material.icons.filled.Calculate
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.tokenlens.ui.screens.AnalyticsScreen
import com.tokenlens.ui.screens.CounterScreen
import com.tokenlens.ui.screens.DashboardScreen
import com.tokenlens.ui.screens.SettingsScreen

private enum class Destination(val label: String) {
    Dashboard("Dashboard"), Analytics("Analytics"), Counter("Counter"), Settings("Settings")
}

@Composable
fun TokenLensApp() {
    var selected by remember { mutableStateOf(Destination.Dashboard) }
    Scaffold(
        bottomBar = {
            NavigationBar {
                Destination.entries.forEach { destination ->
                    val icon = when (destination) {
                        Destination.Dashboard -> Icons.Default.Dashboard
                        Destination.Analytics -> Icons.Default.Analytics
                        Destination.Counter -> Icons.Default.Calculate
                        Destination.Settings -> Icons.Default.Settings
                    }
                    NavigationBarItem(
                        selected = selected == destination,
                        onClick = { selected = destination },
                        icon = { Icon(icon, contentDescription = destination.label) },
                        label = { Text(destination.label) }
                    )
                }
            }
        }
    ) { innerPadding ->
        androidx.compose.foundation.layout.Box(Modifier.padding(innerPadding)) {
            when (selected) {
                Destination.Dashboard -> DashboardScreen()
                Destination.Analytics -> AnalyticsScreen()
                Destination.Counter -> CounterScreen()
                Destination.Settings -> SettingsScreen()
            }
        }
    }
}
