package com.example.campusjules

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewFontScale
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import com.example.campusjules.data.Event
import com.example.campusjules.ui.theme.CampusJulesTheme

private const val TAG = "Campus"

private val events = listOf(
    Event(
        1, "Conférence Kotlin", "TECH", "Amphi A", 120,
        description = "Une heure pour découvrir les nouveautés du langage Kotlin : coroutines, Flow et Kotlin Multiplatform, avec des exemples concrets tirés d'applications Android en production."
    ),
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
    val queryState = rememberTextFieldState()
    var selectedCategory by rememberSaveable { mutableStateOf<String?>(null) }
    var favoriteIds by rememberSaveable { mutableStateOf(listOf<Int>()) }

    val categories = events.map { it.category }.distinct()
    val visibleEvents = events.filter {
        it.title.contains(queryState.text, ignoreCase = true) &&
            (selectedCategory == null || it.category == selectedCategory)
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(stringResource(R.string.app_title)) })
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {
            SearchField(
                state = queryState,
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth()
            )
            Text(
                text = pluralStringResource(R.plurals.results, visibleEvents.size, visibleEvents.size),
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            LazyColumn(
                contentPadding = PaddingValues(bottom = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    CategoryRow(
                        categories = categories,
                        selected = selectedCategory,
                        onCategorySelect = { category ->
                            selectedCategory = if (category == selectedCategory) null else category
                        }
                    )
                }
                item {
                    Text(
                        text = stringResource(R.string.my_favorites, favoriteIds.size),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
                items(visibleEvents, key = { it.id }) { event ->
                    val isFavorite = event.id in favoriteIds
                    EventCard(
                        event = event,
                        isFavorite = isFavorite,
                        onFavoriteClick = {
                            favoriteIds = if (isFavorite) favoriteIds - event.id
                            else favoriteIds + event.id
                        },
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
}

@Composable
fun SearchField(state: TextFieldState, modifier: Modifier = Modifier) {
    TextField(
        state = state,
        label = { Text(stringResource(R.string.search)) },
        trailingIcon = {
            if (state.text.isNotEmpty()) {
                TextButton(onClick = { state.clearText() }) {
                    Text(stringResource(R.string.clear))
                }
            }
        },
        modifier = modifier
    )
}

@Composable
fun CategoryRow(
    categories: List<String>,
    selected: String?,
    onCategorySelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            FilterChip(
                selected = category == selected,
                onClick = { onCategorySelect(category) },
                label = { Text(category) }
            )
        }
    }
}

@Composable
fun EventCard(
    event: Event,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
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
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = event.category,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.labelLarge
                )
            }
            Text(event.location ?: stringResource(R.string.location_unknown))
            Seats(capacity = event.capacity)
            TextButton(onClick = onFavoriteClick) {
                Text(
                    stringResource(
                        if (isFavorite) R.string.favorite_on else R.string.favorite_off
                    )
                )
            }
            Row(
                modifier = Modifier.align(Alignment.End),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = onClick) {
                    Text(stringResource(R.string.details))
                }
                Button(
                    onClick = onBook,
                    enabled = event.capacity > 0
                ) {
                    Text(stringResource(R.string.book))
                }
            }
        }
    }
}

@Composable
fun Seats(capacity: Int, modifier: Modifier = Modifier) {
    Text(
        text = if (capacity == 0) {
            stringResource(R.string.full)
        } else {
            pluralStringResource(R.plurals.available_seats, capacity, capacity)
        },
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier
    )
}

@Composable
fun EventDetailScreen(
    event: Event,
    onBook: () -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(modifier = modifier) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Image(
                painter = painterResource(R.drawable.event_banner),
                contentDescription = stringResource(R.string.banner_desc),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = event.title,
                    style = MaterialTheme.typography.headlineSmall
                )
                Text(
                    text = event.location ?: stringResource(R.string.location_unknown),
                    style = MaterialTheme.typography.titleMedium
                )
                Seats(capacity = event.capacity)
                Text(
                    text = event.description,
                    style = MaterialTheme.typography.bodyLarge
                )
                Button(
                    onClick = onBook,
                    enabled = event.capacity > 0,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.book))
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
            isFavorite = true,
            onFavoriteClick = { },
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
            isFavorite = false,
            onFavoriteClick = { },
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
            isFavorite = false,
            onFavoriteClick = { },
            onClick = { },
            onBook = { },
            modifier = Modifier.fillMaxWidth()
        )
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
private fun EventListScreenPreview() {
    CampusJulesTheme {
        EventListScreen(events = events)
    }
}

@PreviewLightDark
@PreviewFontScale
@PreviewScreenSizes
@Composable
private fun EventDetailScreenPreview() {
    CampusJulesTheme {
        EventDetailScreen(event = events[0], onBook = { })
    }
}
