package com.example.findemy.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.findemy.ui.about.AboutScreen
import com.example.findemy.ui.auth.forgot.ForgotPasswordScreen
import com.example.findemy.ui.auth.forgot.ResetPasswordScreen
import com.example.findemy.ui.auth.forgot.VerifyCodeScreen
import com.example.findemy.ui.splash.SplashScreen
import com.example.findemy.ui.onboarding.OnboardingScreen
import com.example.findemy.ui.auth.login.LoginScreen
import com.example.findemy.ui.auth.register.RegisterScreen
import com.example.findemy.ui.base.BaseScreen
import com.example.findemy.ui.privacy.PrivacyScreen
import com.example.findemy.ui.rekening.RekeningPage
import com.example.findemy.ui.term.TermScreen

@Composable
fun MainNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") { SplashScreen(navController) }
        composable("onboarding") { OnboardingScreen(navController) }
        composable("login") { LoginScreen(navController) }
        composable("register") { RegisterScreen(navController) }
        composable("about") { AboutScreen(navController) }
        composable("privacy") { PrivacyScreen(navController) }
        composable("term") { TermScreen(navController) }
        composable("forgot_password") {
            ForgotPasswordScreen(navController)
        }
        composable(
            route = "verify_code/{email}",
            arguments = listOf(navArgument("email") { type = NavType.StringType })
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            VerifyCodeScreen(navController, email)
        }
        composable(
            route = "reset_password/{email}/{code}",
            arguments = listOf(
                navArgument("email") { type = NavType.StringType },
                navArgument("code") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val email = backStackEntry.arguments?.getString("email") ?: ""
            val code = backStackEntry.arguments?.getString("code") ?: ""
            ResetPasswordScreen(navController, email, code)
        }
        composable("base") { BaseScreen(navController) }
        composable("rekening") { RekeningPage(navController) }
    }
}
