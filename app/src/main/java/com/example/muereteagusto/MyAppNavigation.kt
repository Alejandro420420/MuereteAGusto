package com.example.muereteagusto

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.muereteagusto.vistas.Login
import com.example.muereteagusto.vistas.Register
import com.example.muereteagusto.vistas.Home

@Composable
fun MyAppNavigation(modifier: Modifier = Modifier,authView: AuthView) {
    val navController = rememberNavController()

    NavHost(navController= navController, startDestination = "login", builder = {
        composable ("login"){
            Login(modifier,navController,authView)
        }
        composable ("register"){
            Register(modifier,navController,authView)
        }
        composable ("home"){
            Home(modifier,navController,authView)
        }
    })
}