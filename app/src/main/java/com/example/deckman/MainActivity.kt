package com.example.deckman
import android.os.Bundle
import androidx.activity.compose.LocalActivity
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
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.deckman.data.AppDatabase
import com.example.deckman.viewmodel.*
import com.example.deckman.screen.*
import com.example.deckman.ui.theme.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

class MainActivity : FragmentActivity() {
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
                        val sessionModel: SessionViewModel = viewModel()
                        CardsApp(model, sessionModel)
                    }
                },
            )
        }
    }
}

private enum class Destination(val label: Int, @DrawableRes val icon: Int) {
    DECK(R.string.deck, R.drawable.deck),
    CARDS(R.string.cards, R.drawable.card),
    DICE(R.string.dice, R.drawable.dice)
}

@Composable
private fun CardsApp(model: CardViewModel, sessionModel: SessionViewModel) {
    var selected by rememberSaveable { mutableStateOf(Destination.DECK) }
    val error by model.error.collectAsStateWithLifecycle()
    val snackbar = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val activity = LocalActivity.current as FragmentActivity

    LaunchedEffect(error) {
        error?.let {
            snackbar.showSnackbar(it)
            model.clearError()
        }
    }

    fun requestCards() {
        activity.authenticate(
            title = "Unlock Cards",
            onSuccess = {
                sessionModel.unlockCards()
                selected = Destination.CARDS
            },
            onError = { message -> scope.launch { snackbar.showSnackbar(message) } }
        )
    }

    NavigationSuiteScaffold(
        navigationSuiteItems = {
            Destination.entries.forEach { destination ->
                item(
                    selected = selected == destination,
                    onClick = {
                        if (destination == Destination.CARDS && !sessionModel.cardsUnlocked) {
                            requestCards()
                        } else {
                            selected = destination
                        }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(destination.icon),
                            contentDescription = stringResource(destination.label)
                        )
                    },
                    label = { Text(stringResource(destination.label)) }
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
                    Destination.CARDS ->
                        if (sessionModel.cardsUnlocked) {
                            CardsScreen(model)
                        } else {
                            LockedPlaceholder(onUnlock = { requestCards() })
                        }
                    Destination.DICE -> DiceScreen(model)
                }
            }
        }
    }
}

@Composable
private fun LockedPlaceholder(onUnlock: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(stringResource(R.string.cards_is_locked))
        Spacer(Modifier.height(16.dp))
        Button(onClick = onUnlock) { Text(stringResource(R.string.unlock)) }
    }
}