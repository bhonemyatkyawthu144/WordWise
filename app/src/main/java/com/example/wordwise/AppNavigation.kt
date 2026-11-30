package com.example.wordwise

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import com.example.wordwise.ui.theme.WordWiseTheme
import androidx.compose.runtime.LaunchedEffect
import org.koin.androidx.compose.koinViewModel
import com.example.wordwise.viewmodel.WordViewModel
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.LaunchedEffect


private const val HOME_ROUTE = "home"
private const val ACTIVITY_ROUTE = "activity"
private const val STATISTICS_ROUTE = "statistics"
private const val SETTINGS_ROUTE = "settings"

@Composable
fun WordWiseNavigation() {

    val navController = rememberNavController()

    var selectedQuestionCount by remember { mutableStateOf(10) }
    var selectedDifficulty by remember { mutableStateOf("Medium") }
    var soundEnabled by remember { mutableStateOf(true) }
    var darkModeEnabled by remember { mutableStateOf(false) }
    val viewModel: WordViewModel = koinViewModel()
    LaunchedEffect(Unit) {
        viewModel.loadQuestionCount { savedCount ->
            selectedQuestionCount = savedCount
        }
    }

    WordWiseTheme(
        darkTheme = darkModeEnabled
    ) {
        Scaffold(
            bottomBar = {
                WordWiseBottomNavigation(navController)
            }
        ) { innerPadding ->

            NavHost(
                navController = navController,
                startDestination = HOME_ROUTE,
                modifier = Modifier.padding(innerPadding)
            ) {

                composable(HOME_ROUTE) {
                    WordWiseHomeScreen(
                        onStartQuiz = {
                            navController.navigate(ACTIVITY_ROUTE)
                        }
                    )
                }

                composable(ACTIVITY_ROUTE) {
                    ActivityScreen(
                        questionCount = selectedQuestionCount,
                        difficulty = selectedDifficulty,
                        soundEnabled = soundEnabled
                    )
                }

                composable(STATISTICS_ROUTE) {
                    StatisticsScreen()
                }

                composable(SETTINGS_ROUTE) {
                    SettingsScreen(
                        selectedQuestionCount = selectedQuestionCount,
                        onQuestionCountChange = {
                            selectedQuestionCount = it
                            viewModel.saveQuestionCount(it)
                        },
                        selectedDifficulty = selectedDifficulty,
                        onDifficultyChange = {
                            selectedDifficulty = it
                        },
                        darkModeEnabled = darkModeEnabled,
                        onDarkModeChange = {
                            darkModeEnabled = it
                        },
                        soundEnabled = soundEnabled,
                        onSoundChange = {
                            soundEnabled = it
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun WordWiseBottomNavigation(
    navController: NavHostController
) {
    val currentRoute =
        navController.currentBackStackEntry?.destination?.route

    NavigationBar {

        NavigationBarItem(
            selected = currentRoute == HOME_ROUTE,
            onClick = {
                navController.navigate(HOME_ROUTE) {
                    popUpTo(HOME_ROUTE) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Home,
                    contentDescription = "Home"
                )
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = currentRoute == ACTIVITY_ROUTE,
            onClick = {
                navController.navigate(ACTIVITY_ROUTE) {
                    popUpTo(HOME_ROUTE) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.MenuBook,
                    contentDescription = "Learn"
                )
            },
            label = {
                Text("Learn")
            }
        )

        NavigationBarItem(
            selected = currentRoute == STATISTICS_ROUTE,
            onClick = {
                navController.navigate(STATISTICS_ROUTE) {
                    popUpTo(HOME_ROUTE) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Star,
                    contentDescription = "Progress"
                )
            },
            label = {
                Text("Progress")
            }
        )

        NavigationBarItem(
            selected = currentRoute == SETTINGS_ROUTE,
            onClick = {
                navController.navigate(SETTINGS_ROUTE) {
                    popUpTo(HOME_ROUTE) {
                        saveState = true
                    }
                    launchSingleTop = true
                    restoreState = true
                }
            },
            icon = {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings"
                )
            },
            label = {
                Text("Settings")
            }
        )
    }
}
