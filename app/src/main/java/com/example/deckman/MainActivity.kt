package com.example.deckman
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.deckman.data.AppDatabase
import com.example.deckman.viewmodel.CardViewModel
import com.example.deckman.screen.*
import com.example.deckman.ui.theme.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val database = AppDatabase.getInstance(applicationContext)
        setContent {
            DeckManTheme(
                dynamicColor = false,
                content = {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        val model: CardViewModel = viewModel(
                            factory = CardViewModel.Factory(database.cardDao())
                        )
                        CardsApp(model)
                    }
                },
            )
        }
    }
}

private enum class Destination(val label: String, @DrawableRes val icon: Int) {
    DECK("Deck",R.drawable.deck),
    CARDS("Cards", R.drawable.card),
    DICE("Dice", R.drawable.dice)
}

@Composable
private fun CardsApp(model: CardViewModel) {
    var selected by rememberSaveable { mutableStateOf(Destination.DECK) }
    val error by model.error.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }

    LaunchedEffect(error) {
        error?.let {
            snackbar.showSnackbar(it)
            model.clearError()
        }
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Destination.entries.forEach { destination ->
                item(
                    selected = selected == destination,
                    onClick = { selected = destination },
                    icon = {
                        Icon(
                            painter = painterResource(destination.icon),
                            contentDescription = destination.label
                        )
                    },
                    label = { Text(destination.label) }
                )
            }
        }
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbar) }
        ) { padding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .imePadding(),
                color = MaterialTheme.colorScheme.background
            ) {
                when (selected) {
                    Destination.DECK -> DeckScreen(model)
                    Destination.CARDS -> CardsScreen(model)
                    Destination.DICE -> DiceScreen(model)
                }
            }
        }
    }
}
