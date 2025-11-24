package com.example.dbp_app_tf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.dbp_app_tf.ui.navigation.AppNavigation
import com.example.dbp_app_tf.ui.theme.DBP_APP_TFTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { DBP_APP_TFTheme { AppNavigation() } }
    }
}