package com.anothernop.mikasatweak

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.anothernop.mikasatweak.ui.components.BottomNavigationBar
import com.anothernop.mikasatweak.ui.components.TopAppBar
import com.anothernop.mikasatweak.ui.screens.*
import com.anothernop.mikasatweak.ui.theme.MikasaTweakTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MikasaTweakTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                currentRoute = currentRoute,
                onNavigationClick = { /* Handle drawer open */ }
            )
        },
        bottomBar = {
            BottomNavigationBar(
                navController = navController,
                currentRoute = currentRoute
            )
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "network_monitor",
            modifier = Modifier.padding(paddingValues),
            enterTransition = { fadeIn(animationSpec = tween(300)) },
            exitTransition = { fadeOut(animationSpec = tween(300)) }
        ) {
            composable("network_monitor") {
                NetworkMonitorScreen()
            }
            composable("dns_changer") {
                DNSChangerScreen()
            }
            composable("gpu_governor") {
                GPUGovernorScreen()
            }
            composable("cpu_governor") {
                CPUGovernorScreen()
            }
            composable("kernel_flasher") {
                KernelFlasherScreen()
            }
            composable("script_runner") {
                ScriptRunnerScreen()
            }
            composable("network_tweak") {
                NetworkTweakScreen()
            }
            composable("tcp_changer") {
                TCPChangerScreen()
            }
            composable("about") {
                AboutScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MikasaTweakTheme {
        MainScreen()
    }
}