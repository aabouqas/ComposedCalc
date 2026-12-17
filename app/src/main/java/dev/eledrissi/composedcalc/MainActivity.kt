package dev.eledrissi.composedcalc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.annotation.Keep
import dev.eledrissi.composedcalc.ui.theme.ComposedCalcTheme
import kotlinx.serialization.Serializable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavigation()
        }
    }
}

@Keep
@Serializable
data object Calculator

@Keep
@Serializable
data object History

@Composable
fun AppNavigation() {
    val controller = rememberNavController()

    ComposedCalcTheme {
        NavHost(
            navController = controller,
            startDestination = Calculator,
            enterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(150)
                )
            },
            exitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Left,
                    tween(150)
                )
            },
            popEnterTransition = {
                slideIntoContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    tween(150)
                )
            },
            popExitTransition = {
                slideOutOfContainer(
                    AnimatedContentTransitionScope.SlideDirection.Right,
                    tween(150)
                )
            }
        ) {
            composable<Calculator> {
                CalculatorScreen {
                    controller.navigate(History)
                }

            }

            composable<History> {
                HistoryScreen {
                    controller.popBackStack()
                }
            }
        }
    }
}

