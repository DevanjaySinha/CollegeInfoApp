package com.example.collegeinfoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.collegeinfoapp.navigation.AppNavigation
import com.example.collegeinfoapp.ui.theme.CollegeInfoAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CollegeInfoAppTheme {
                AppNavigation()
            }
        }
    }
}