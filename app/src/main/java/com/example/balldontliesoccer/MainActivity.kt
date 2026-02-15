package com.example.balldontliesoccer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.balldontliesoccer.screens.PlayerScreen
import com.example.balldontliesoccer.ui.theme.BalldontlieSoccerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BalldontlieSoccerTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding->
                    PlayerScreen(
                        modifier = Modifier.padding(innerPadding)
                    )

                }
            }
        }
    }
}

