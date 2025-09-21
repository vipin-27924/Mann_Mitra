package com.example.mannmitra.ui.navigation

import WelcomeScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mannmitra.ui.theme.src.Screens.SplashScreenPreview

@Composable
fun Nav(){
    val navcontroller = rememberNavController()
    NavHost(navController = navcontroller, startDestination = Screen.Splash.route){
        composable(Screen.Splash.route){
            SplashScreenPreview()
        }
    }

}