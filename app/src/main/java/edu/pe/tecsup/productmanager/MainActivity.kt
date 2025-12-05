package edu.pe.tecsup.productmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import edu.pe.tecsup.productmanager.data.repository.AuthRepository
import edu.pe.tecsup.productmanager.navigation.NavGraph
import edu.pe.tecsup.productmanager.navigation.Screen
import edu.pe.tecsup.productmanager.ui.theme.BozaexamenTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val authRepository = AuthRepository()
        val startDestination = if (authRepository.isUserLoggedIn()) {
            Screen.ProductList.route
        } else {
            Screen.Login.route
        }
        
        setContent {
            BozaexamenTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavGraph(
                        navController = navController,
                        startDestination = startDestination
                    )
                }
            }
        }
    }
}

