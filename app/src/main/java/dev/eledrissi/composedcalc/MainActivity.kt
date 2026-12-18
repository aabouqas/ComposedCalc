package dev.eledrissi.composedcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.navigation3.runtime.NavEntry
import dev.eledrissi.composedcalc.ui.theme.ComposedCalcTheme
import androidx.navigation3.ui.NavDisplay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

//@Keep
//@Serializable
//data object Calculator
//
//@Keep
//@Serializable
//data object History

sealed interface Screen {
    data object Calculator : Screen
    data object History : Screen
}

@Composable
fun AppNavigation() {
    val backStack = remember { mutableStateListOf<Screen>(Screen.Calculator) }

    ComposedCalcTheme {
        NavDisplay(
            backStack = backStack,
            onBack = {
                if (backStack.size > 1) {
                    backStack.removeLastOrNull()
                }
            },
            transitionSpec = {
                // Push: new screen slides in from the right, old slides out to the left
                slideInHorizontally(
                    initialOffsetX = { it },
                    animationSpec = tween(250)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { -it / 3 },
                    animationSpec = tween(250)
                )
            },
            popTransitionSpec = {
                // Pop: previous screen slides back in from the left, current exits to the right
                slideInHorizontally(
                    initialOffsetX = { -it / 3 },
                    animationSpec = tween(250)
                ) togetherWith slideOutHorizontally(
                    targetOffsetX = { it },
                    animationSpec = tween(250)
                )
            },
            entryProvider = { screen ->
                when (screen) {
                    is Screen.Calculator -> NavEntry(screen) {
                        CalculatorScreen {
                            backStack.add(Screen.History)

                        }
                    }

                    is Screen.History -> NavEntry(screen) {
                        HistoryScreen {
                            backStack.removeLastOrNull()
                        }
                    }
                }
            }
        )
    }
}

