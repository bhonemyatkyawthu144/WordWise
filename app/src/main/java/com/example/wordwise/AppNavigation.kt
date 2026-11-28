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

private const val HOME_ROUTE = "home"
private const val ACTIVITY_ROUTE = "activity"
private const val STATISTICS_ROUTE = "statistics"
private const val SETTINGS_ROUTE = "settings"

@Composable
fun WordWiseNavigation() {

    val navController = rememberNavController()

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
                WordWiseHomeScreen()
            }

            composable(ACTIVITY_ROUTE) {
                ActivityScreen()
            }

            composable(STATISTICS_ROUTE) {
                StatisticsScreen()
            }

            composable(SETTINGS_ROUTE) {
                SettingsScreen()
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