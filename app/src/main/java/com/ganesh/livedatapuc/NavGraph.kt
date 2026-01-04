package com.ganesh.livedatapuc

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Screen(val route: String){
    object Login : Screen("login")
    object Success : Screen("success")
}

@Composable
fun AppNavHost(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Login.route){
        composable(Screen.Login.route){
            val vm : LoginViewModel = viewModel()
            LoginScreen(navController = navController,viewModel = vm)
        }

        composable(Screen.Success.route){
            SuccessScreen(navController = navController)
        }
    }
}