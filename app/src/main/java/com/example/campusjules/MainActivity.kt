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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.campusjules.data.Event
import com.example.campusjules.ui.theme.CampusJulesTheme

private const val TAG = "Campus"

private val events = listOf(
    Event(1, "Conférence Kotlin", "TECH", "Amphi A", 120),
    Event(2, "Atelier Compose", "TECH", "Salle 204", 12),
    Event(3, "Tournoi de basket", "SPORT", "Gymnase", 0),
    Event(4, "Forum entreprises", "CARRIÈRE", null, 300),
    Event(5, "Meetup Android", "TECH", "Amphi B", 45)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // 1 Dans Build Outpout -> Erreur de Build l'app ne se lance pas
        // 2 FATAL EXCEPTION Ligne 19
        val capacity = "douze".toIntOrNull() ?: 0
        Log.d(TAG, "Places :$capacity")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CampusJulesTheme {
                EventListScreen(events = events)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventListScreen(events: List<Event>) {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Campus") })
        }
    ) { innerPadding ->
        LazyColumn(
            contentPadding = innerPadding,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(events) { event ->
                EventCard(
                    event = event,
                    onClick = { Log.d(TAG, "Ouvrir ${event.id}") },
                    onBook = { Log.d(TAG, "Réserver ${event.id}") },
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun EventCard(
    event: Event,
    onClick: () -> Unit,
    onBook: () -> Unit,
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
            Row(
                modifier = Modifier.align(Alignment.End),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = onClick) {
                    Text("Voir")
                }
                Button(
                    onClick = onBook,
                    enabled = event.capacity > 0
                ) {
                    Text("Réserver")
                }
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
                title = "azertyuiopqsdfghjklmwxcvbnazertyuiopqsdfghjklmwxcvbnazertyuiopqsdfghjklmwxcvbn",
                category = "Nice",
                location = "Lille",
                capacity = 120
            ),
            onClick = { },
            onBook = { },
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
            onBook = { },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EventCardFullPreview() {
    CampusJulesTheme {
        EventCard(
            event = Event(
                id = 3,
                title = "Tournoi de basket",
                category = "SPORT",
                location = "Gymnase",
                capacity = 0
            ),
            onClick = { },
            onBook = { },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun EventListScreenPreview() {
    CampusJulesTheme {
        EventListScreen(events = events)
    }
}
