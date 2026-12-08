package com.example.ternakku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.ternakku.ui.theme.TernakkuTheme
import com.example.ternakku.uicontroller.TernakApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TernakkuTheme {
                Surface(color = Color.White) {
                    TernakApp(
                        modifier = Modifier
                            .fillMaxSize()
                            .navigationBarsPadding()  // tidak tertutup tombol navigasi HP
                            .imePadding()             // form naik saat keyboard muncul
                    )
                }
            }
        }
    }
}