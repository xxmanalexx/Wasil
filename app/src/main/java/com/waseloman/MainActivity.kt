package com.waseloman

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import com.waseloman.ui.navigation.WaselNavGraph
import com.waseloman.ui.theme.WaselOmanTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WaselOmanTheme {
                Surface {
                    WaselNavGraph()
                }
            }
        }
    }
}
