package com.example.bmicalc.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bmicalc.viewmodel.BmiViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BmiScreen(bmiViewModel: BmiViewModel = viewModel()) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Bmi calculator") }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = bmiViewModel.height.value,
                onValueChange = { bmiViewModel.height.value = it },
                label = { Text("Height") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = bmiViewModel.weight.value,
                onValueChange = { bmiViewModel.weight.value = it },
                label = { Text("Weight") },
                modifier = Modifier.fillMaxWidth()
            )

            if (bmiViewModel.bmi.isNotEmpty()) {
                Text(text = "Your bmi is ${bmiViewModel.bmi}")
            }
        }
    }
}
