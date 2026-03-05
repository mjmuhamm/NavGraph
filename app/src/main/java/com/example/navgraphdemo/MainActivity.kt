package com.example.navgraphdemo

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.navgraphdemo.composable.DetailScreen
import com.example.navgraphdemo.composable.HomeScreen
import com.example.navgraphdemo.composable.Routes
import com.example.navgraphdemo.ui.theme.NavGraphDemoTheme

class MainActivity : ComponentActivity() {
    @SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavGraphDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) {
                    MyApp()
                }
            }
        }
    }

    @Composable
    fun MyApp() {
        val navHostController = rememberNavController() // .navigate
        AppNavHost(
            navHostController=navHostController
        )
    }

    @Composable
    fun AppNavHost(navHostController: NavHostController) {
        NavHost(
            navController = navHostController,
            startDestination = Routes.HOME

        ) {
            //Guest 1
            composable(Routes.HOME) {
                HomeScreen(
                    onNavigateToDetail = {
                        navHostController.navigate("detail/John")
                    }
                )
            }

            //Guest 2
            composable(
                Routes.DETAIL,
                listOf(
                    navArgument("userId"){
                        type = NavType.StringType
                    }
                )
                ) { backStackEntry ->
                // extract argument
                val userId = backStackEntry.arguments?.getString("userId") ?: "Unknown"
                DetailScreen(
                    userId = userId,
                    onBack = {
                        navHostController.popBackStack()
                    }
                )
            }
        }
    }
}


