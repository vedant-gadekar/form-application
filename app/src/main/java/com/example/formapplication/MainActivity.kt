package com.example.formapplication

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.formapplication.presentation.components.Form
import com.example.formapplication.presentation.components.ResultScreen
import com.example.formapplication.ui.theme.FormApplicationTheme
import com.example.formapplication.util.Args
import com.example.formapplication.util.Routes


class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FormApplicationTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = Routes.FORM_SCREEN) {
                    composable(Routes.FORM_SCREEN) {
                        Form(navController)
                    }
                    composable(Routes.ROUTE_RESULT) {
                        val args = it.arguments!!
                        ResultScreen(
                            navController = navController,
                            name = args.getString(Args.NAME).orEmpty(),
                            email = args.getString(Args.EMAIL).orEmpty(),
                            age = args.getString(Args.AGE)?.toIntOrNull() ?: 0,
                            gender = args.getString(Args.GENDER).orEmpty(),
                            dob = args.getString(Args.DOB).orEmpty()
                        )
                    }
                }
            }

        }
    }
}


