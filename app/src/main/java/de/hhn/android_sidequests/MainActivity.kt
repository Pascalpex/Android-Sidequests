package de.hhn.android_sidequests

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import de.hhn.android_sidequests.ui.theme.AndroidSidequestsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AndroidSidequestsTheme {
                Scaffold( modifier = Modifier.fillMaxSize() ) { innerPadding ->
                    Text("Android", modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
