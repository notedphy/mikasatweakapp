package com.anothernop.mikasatweak.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.anothernop.mikasatweak.R

data class CPUFrequency(val value: String, val label: String)

@Composable
fun CPUGovernorScreen() {
    var currentGovernor by remember { mutableStateOf("interactive") }
    var currentMinFreq by remember { mutableStateOf("800 MHz") }
    var currentMaxFreq by remember { mutableStateOf("2800 MHz") }
    var selectedGovernor by remember { mutableStateOf(currentGovernor) }
    var selectedMinFreq by remember { mutableStateOf(currentMinFreq) }
    var selectedMaxFreq by remember { mutableStateOf(currentMaxFreq) }
    
    val governors = listOf("performance", "powersave", "ondemand", "interactive", "userspace", "conservative")
    val frequencies = listOf(
        CPUFrequency("800000", "800 MHz"),
        CPUFrequency("1000000", "1.0 GHz"),
        CPUFrequency("1200000", "1.2 GHz"),
        CPUFrequency("1400000", "1.4 GHz"),
        CPUFrequency("1600000", "1.6 GHz"),
        CPUFrequency("1800000", "1.8 GHz"),
        CPUFrequency("2000000", "2.0 GHz"),
        CPUFrequency("2200000", "2.2 GHz"),
        CPUFrequency("2400000", "2.4 GHz"),
        CPUFrequency("2600000", "2.6 GHz"),
        CPUFrequency("2800000", "2.8 GHz")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceVariant
                    )
                )
            ),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Current Settings Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.DeveloperBoard,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(32.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "CPU Settings",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Governor: $currentGovernor",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "Range: $currentMinFreq - $currentMaxFreq",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }

        // Settings List
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            )
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text(
                        text = stringResource(R.string.available_governors),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                items(governors) { governor ->
                    GovernorItem(
                        governor = governor,
                        isSelected = selectedGovernor == governor,
                        onSelect = { selectedGovernor = it }
                    )
                }
                
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = stringResource(R.string.cpu_frequencies),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                item {
                    FrequencySelector(
                        label = stringResource(R.string.min_frequency),
                        frequencies = frequencies,
                        selected = selectedMinFreq,
                        onSelect = { selectedMinFreq = it }
                    )
                }
                
                item {
                    FrequencySelector(
                        label = stringResource(R.string.max_frequency),
                        frequencies = frequencies,
                        selected = selectedMaxFreq,
                        onSelect = { selectedMaxFreq = it }
                    )
                }
            }
        }

        // Apply Button
        Button(
            onClick = { 
                currentGovernor = selectedGovernor
                currentMinFreq = selectedMinFreq
                currentMaxFreq = selectedMaxFreq
                // Apply settings logic here
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = RoundedCornerShape(28.dp)
        ) {
            Icon(
                imageVector = Icons.Default.Settings,
                contentDescription = null
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.apply_governor),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun GovernorItem(
    governor: String,
    isSelected: Boolean,
    onSelect: (String) -> Unit
) {
    Card(
        onClick = { onSelect(governor) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) 
                MaterialTheme.colorScheme.primaryContainer 
            else 
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            RadioButton(
                selected = isSelected,
                onClick = { onSelect(governor) },
                colors = RadioButtonDefaults.colors(
                    selectedColor = MaterialTheme.colorScheme.primary
                )
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = governor,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Medium,
                color = if (isSelected) 
                    MaterialTheme.colorScheme.onPrimaryContainer 
                else 
                    MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FrequencySelector(
    label: String,
    frequencies: List<CPUFrequency>,
    selected: String,
    onSelect: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected,
            onValueChange = { },
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            shape = RoundedCornerShape(12.dp)
        )
        
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            frequencies.forEach { frequency ->
                DropdownMenuItem(
                    text = { Text(frequency.label) },
                    onClick = {
                        onSelect(frequency.label)
                        expanded = false
                    }
                )
            }
        }
    }
}