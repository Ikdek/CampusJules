package com.example.campusjules

import android.os.Bundle
import android.util.Log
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
import com.example.campusjules.ui.theme.CampusJulesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1 Dans Build Outpout -> Erreur de Build l'app ne se lance pas
        // 2 FATAL EXCEPTION Ligne 19
        val TAG = "Campus"
        val capacity = "douze".toIntOrNull() ?: 0
        Log.d(TAG, "Places :$capacity")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampusJulesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CampusJulesTheme {
        Greeting("Android")
    }
}