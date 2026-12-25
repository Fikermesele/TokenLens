package com.tokenlens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.tokenlens.ui.TokenLensApp
import com.tokenlens.ui.theme.TokenLensTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TokenLensTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TokenLensApp()
                }
            }
        }
    }
}
