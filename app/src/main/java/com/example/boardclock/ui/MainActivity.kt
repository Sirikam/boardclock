package com.example.boardclock.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.boardclock.R
import com.example.boardclock.model.GameSetup
import com.example.boardclock.model.PlayerClock
import com.example.boardclock.rulesets.RulesetRepository
import com.example.boardclock.ui.theme.BoardclockTheme
import com.example.boardclock.util.formatTime
import com.example.boardclock.viewmodel.ClockViewModel
import com.example.boardclock.ui.game.BoardclockApp
import com.example.boardclock.ui.setup.AdvancedRulesetScreen
import com.example.boardclock.ui.setup.SetupScreen
import kotlin.text.format

class MainActivity : ComponentActivity() {

    private val clockViewModel: ClockViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MainActivity", "App launched")

        setContent {
            BoardclockTheme {

                // --- Create the NavController at the root ---
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "setup_screen") {

                    // --- SetupScreen ---
                    composable("setup_screen") {
                        Log.d("MainActivity", "Displaying SetupScreen")
                        SetupScreen(
                            onStartGame = { setup ->
                                Log.d("MainActivity", "Start Game clicked: $setup")

                                // Initialize players in ViewModel
                                val players = List(setup.numPlayers) { index ->
                                    PlayerClock("Player ${index + 1}", setup.initialTimeMillis)
                                }
                                clockViewModel.initialize(setup)

                                // Optionally start the clock automatically
                                clockViewModel.startClock()

                                // Navigate to game screen
                                navController.navigate("game_screen") {
                                    // Remove setup from backstack so back button exits
                                    popUpTo("setup_screen") { inclusive = true }
                                }
                            },
                            navController = navController
                        )
                    }

                    // --- Game Screen ---
                    composable("game_screen") {
                        Log.d("MainActivity", "Displaying BoardclockApp")
                        BoardclockApp(clockViewModel, navController)
                    }

                    // --- Advanced Ruleset Screen ---
                    composable(
                        "advanced_ruleset/{rulesetId}",
                        arguments = listOf(navArgument("rulesetId") { type = NavType.StringType })
                    ) { backStackEntry ->

                        // 1️⃣ Extract the ID from the nav arguments
                        val rulesetId = backStackEntry.arguments?.getString("rulesetId") ?: ""

                        // 2️⃣ Look up the actual GameRuleset from your repository
                        val rulesetRepo = RulesetRepository(LocalContext.current)
                        val ruleset = rulesetRepo.getAllRulesets().firstOrNull { it.id == rulesetId }

                        if (ruleset != null) {
                            // 3️⃣ Pass the full object to the AdvancedRulesetScreen
                            AdvancedRulesetScreen(
                                ruleset = ruleset,
                                onSave = { updatedRuleset ->
                                    Log.d("MainActivity", "Ruleset saved: $updatedRuleset")
                                    navController.popBackStack() // Return to SetupScreen
                                }
                            )
                        } else {
                            // Optional fallback if ruleset not found
                            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                                Text("Ruleset not found", style = MaterialTheme.typography.titleLarge)
                            }
                        }
                    }
                }
            }
        }
    }
}
//@PreviewScreenSizes

enum class AppDestinations(
    val label: String,
    val icon: Int,
) {
    HOME("Home", R.drawable.ic_home),
    FAVORITES("Favorites", R.drawable.ic_favorite),
    PROFILE("Profile", R.drawable.ic_account_box),
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier.Companion) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BoardclockTheme {
        Greeting("Android")
    }
}