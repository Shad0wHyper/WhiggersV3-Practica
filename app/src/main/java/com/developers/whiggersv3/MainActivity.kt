package com.developers.whiggersv3

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.developers.whiggersv3.Navigation.NavGraph
import com.developers.whiggersv3.ui.theme.WhiggersV3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // Instala la Splash Screen antes de llamar a super.onCreate
        installSplashScreen()

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WhiggersV3Theme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val context = LocalContext.current
    // Usamos rememberSaveable para que el estado sobreviva a la rotación de pantalla
    var isMenuExpanded by rememberSaveable { mutableStateOf(false) }
    
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    
    val shareText = stringResource(R.string.share_text)
    val shareChooserTitle = stringResource(R.string.share_chooser_title)

    // Dynamic background color based on screen
    val containerColor = when (currentRoute) {
        "home" -> Color(0xFFE3F2FD)      // pastel blue
        "favorites" -> Color(0xFFFCE4EC) // pastel pink
        "email" -> Color(0xFFE8F5E9)     // pastel green
        "profile" -> Color(0xFFFFF3E0)   // pastel orange
        "location" -> Color(0xFFF3E5F5)  // pastel purple
        else -> Color(0xFFF7F0F8)        // default
    }
    
    Scaffold(
        containerColor = containerColor,
        bottomBar = {
            if (currentRoute != "location") {
                NavigationBar {
                    // Item Home
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Home, contentDescription = null) },
                        label = { Text(stringResource(R.string.Home_Screen)) },
                        selected = currentDestination?.hierarchy?.any { it.route == "home" } == true,
                        onClick = {
                            navController.navigate("home") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    
                    // Item Favorites
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Favorite, contentDescription = null) },
                        label = { Text(stringResource(R.string.Favorites_Screen)) },
                        selected = currentDestination?.hierarchy?.any { it.route == "favorites" } == true,
                        onClick = {
                            navController.navigate("favorites") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    
                    // Item Email
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Email, contentDescription = null) },
                        label = { Text(stringResource(R.string.Email_Screen)) },
                        selected = currentDestination?.hierarchy?.any { it.route == "email" } == true,
                        onClick = {
                            navController.navigate("email") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    
                    // Item Profile
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        label = { Text(stringResource(R.string.Profile_Screen)) },
                        selected = currentDestination?.hierarchy?.any { it.route == "profile" } == true,
                        onClick = {
                            navController.navigate("profile") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                    
                    // Item Location
                    NavigationBarItem(
                        icon = { Icon(Icons.Filled.LocationOn, contentDescription = null) },
                        label = { Text(stringResource(R.string.Location_Screen)) },
                        selected = currentDestination?.hierarchy?.any { it.route == "location" } == true,
                        onClick = {
                            navController.navigate("location") {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        },
        floatingActionButton = {
            if (currentRoute != "location") {
                Column(horizontalAlignment = Alignment.End) {
                    AnimatedVisibility(
                        visible = isMenuExpanded,
                        enter = fadeIn() + expandVertically(),
                        exit = fadeOut() + shrinkVertically()
                    ) {
                        Column(horizontalAlignment = Alignment.End) {
                            FloatingActionButton(
                                onClick = {
                                    val sendIntent: Intent = Intent().apply {
                                        action = Intent.ACTION_SEND
                                        putExtra(Intent.EXTRA_TEXT, shareText)
                                        type = "text/plain"
                                    }
                                    val shareIntent = Intent.createChooser(sendIntent, shareChooserTitle)
                                    context.startActivity(shareIntent)
                                    isMenuExpanded = false
                                },
                                modifier = Modifier.padding(bottom = 8.dp),
                                containerColor = Color.White
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = stringResource(R.string.fab_share_desc))
                            }

                            FloatingActionButton(
                                onClick = {
                                    val intent = Intent(Settings.ACTION_LOCALE_SETTINGS)
                                    context.startActivity(intent)
                                    isMenuExpanded = false
                                },
                                modifier = Modifier.padding(bottom = 8.dp),
                                containerColor = Color.White
                            ) {
                                Icon(Icons.Filled.Settings, contentDescription = stringResource(R.string.fab_language_desc))
                            }
                        }
                    }

                    FloatingActionButton(onClick = { isMenuExpanded = !isMenuExpanded }) {
                        Icon(Icons.Filled.Add, contentDescription = stringResource(R.string.fab_menu_desc))
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavGraph(navController = navController)
        }
    }
}
