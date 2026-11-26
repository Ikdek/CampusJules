package com.example.campusjules

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campusjules.data.Event
import com.example.campusjules.ui.theme.CampusJulesTheme

private const val TAG = "Campus"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1 Dans Build Outpout -> Erreur de Build l'app ne se lance pas
        // 2 FATAL EXCEPTION Ligne 19
        val capacity = "douze".toIntOrNull() ?: 0
        Log.d(TAG, "Places :$capacity")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val event = Event(
            id = 1,
            title = "Bonjour je suis un text vraiment interressant il faut me lire.",
            category = "Nice",
            location = "Lille",
            capacity = capacity
        )
        setContent {
            CampusJulesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    EventCard(
                        event = event,
                        onClick = { Log.d(TAG, "Ouvrir ${event.id}") },
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(onClick = onClick, modifier = modifier) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = event.title,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(event.category)
            }
            Text(event.location ?: "Lieu à confirmer")
            TextButton(
                onClick = onClick,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Voir")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun EventCardLongTitlePreview() {
    CampusJulesTheme {
        EventCard(
            event = Event(
                id = 1,
                // 80 caractères
                title = "azertyuiopqsdfghjklmwxcvbnazertyuiopqsdfghjklmwxcvbnazertyuiopqsdfghjklmwxcvbn",
                category = "Nice",
                location = "Lille",
                capacity = 120
            ),
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EventCardNoLocationPreview() {
    CampusJulesTheme {
        EventCard(
            event = Event(
                id = 2,
                title = "Bonjour je suis un text vraiment interressant il faut me lire.",
                category = "Nice",
                location = null,
                capacity = 30
            ),
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
