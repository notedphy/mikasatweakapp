package com.anothernop.mikasatweak.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.anothernop.mikasatweak.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBar(
    currentRoute: String?,
    onNavigationClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val title = when (currentRoute) {
        "network_monitor" -> stringResource(R.string.nav_network_monitor)
        "dns_changer" -> stringResource(R.string.nav_dns_changer)
        "gpu_governor" -> stringResource(R.string.nav_gpu_governor)
        "cpu_governor" -> stringResource(R.string.nav_cpu_governor)
        "kernel_flasher" -> stringResource(R.string.nav_kernel_flasher)
        "script_runner" -> stringResource(R.string.nav_script_runner)
        "network_tweak" -> stringResource(R.string.nav_network_tweak)
        "tcp_changer" -> stringResource(R.string.nav_tcp_changer)
        "about" -> stringResource(R.string.nav_about)
        else -> stringResource(R.string.app_name)
    }

    TopAppBar(
        title = {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
        },
        navigationIcon = {
            IconButton(onClick = onNavigationClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menu",
                    tint = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary,
            titleContentColor = MaterialTheme.colorScheme.onPrimary,
            navigationIconContentColor = MaterialTheme.colorScheme.onPrimary
        ),
        modifier = modifier
    )
}