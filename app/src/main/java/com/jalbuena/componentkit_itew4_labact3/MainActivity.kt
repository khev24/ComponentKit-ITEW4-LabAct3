package com.jalbuena.componentkit_itew4_labact3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.jalbuena.componentkit_itew4_labact3.ui.theme.ComponentKitITEW4LabAct3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var useDynamic by rememberSaveable { mutableStateOf(true) }
            ComponentKitITEW4LabAct3Theme(dynamicColor = useDynamic) {
                Surface {
                    Text("Component Kit", style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}