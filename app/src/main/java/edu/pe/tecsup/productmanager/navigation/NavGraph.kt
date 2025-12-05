package edu.pe.tecsup.productmanager.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import edu.pe.tecsup.productmanager.data.repository.AuthRepository
import edu.pe.tecsup.productmanager.ui.screens.LoginScreen
import edu.pe.tecsup.productmanager.ui.screens.ProductFormScreen
import edu.pe.tecsup.productmanager.ui.screens.ProductListScreen
import edu.pe.tecsup.productmanager.ui.screens.ProfileScreen
import edu.pe.tecsup.productmanager.ui.screens.RegisterScreen
import edu.pe.tecsup.productmanager.ui.viewmodel.ProductViewModel
import edu.pe.tecsup.productmanager.ui.viewmodel.ProductViewModelFactory

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
    object ProductList : Screen("product_list")
    object AddProduct : Screen("add_product")
    object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: String) = "edit_product/$productId"
    }
    object Profile : Screen("profile")
}

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Login.route
) {
    val authRepository = AuthRepository()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToRegister = {
                    navController.navigate(Screen.Register.route)
                },
                onLoginSuccess = {
                    navController.navigate(Screen.ProductList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.Register.route) {
            RegisterScreen(
                onNavigateToLogin = {
                    navController.popBackStack()
                },
                onRegisterSuccess = {
                    navController.navigate(Screen.ProductList.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.ProductList.route) {
            ProductListScreen(
                onNavigateToAddProduct = {
                    navController.navigate(Screen.AddProduct.route)
                },
                onNavigateToEditProduct = { product ->
                    navController.navigate(Screen.EditProduct.createRoute(product.id))
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onSignOut = {
                    authRepository.signOut()
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.ProductList.route) { inclusive = true }
                    }
                }
            )
        }

        composable(Screen.AddProduct.route) {
            ProductFormScreen(
                product = null,
                onSaveSuccess = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.EditProduct.route) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId")
            val viewModel: ProductViewModel = androidx.lifecycle.viewmodel.compose.viewModel(
                factory = ProductViewModelFactory()
            )
            val product = viewModel.uiState.value.products.find { it.id == productId }
            
            ProductFormScreen(
                product = product,
                onSaveSuccess = {
                    navController.popBackStack()
                },
                onCancel = {
                    navController.popBackStack()
                }
            )
        }
    }
}

