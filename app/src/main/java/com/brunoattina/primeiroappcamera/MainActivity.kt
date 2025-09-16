package com.brunoattina.primeiroappcamera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.brunoattina.primeiroappcamera.ui.theme.PrimeiroAppCameraTheme
import com.brunoattina.primeiroappcamera.view.Camera
import com.brunoattina.primeiroappcamera.view.Galeria

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PrimeiroAppCameraTheme {

                var navController = rememberNavController()

                NavHost(navController, startDestination = "Camera") {
                    composable(route = "Camera") {
                        Camera(navController)
                    }
                    composable(route = "Galeria") {
                        Galeria(navController)
                    }
                }

            }
        }
    }
}