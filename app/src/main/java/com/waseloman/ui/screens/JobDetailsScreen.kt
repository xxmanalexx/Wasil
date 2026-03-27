package com.waseloman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.waseloman.ui.components.WaselPrimaryButton
import com.waseloman.viewmodel.DriverJobsViewModel

@Composable
fun JobDetailsScreen(
    viewModel: DriverJobsViewModel,
    onBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val showDialog = remember { mutableStateOf(false) }
    val job = state.selectedJob

    if (job == null) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            Text("Job not found")
            WaselPrimaryButton(text = "Back", onClick = onBack)
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Job Details", style = MaterialTheme.typography.headlineSmall)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Pickup: ${job.pickup.address}")
                Text("Drop-off: ${job.dropOff.address}")
                Text("Distance: ${job.distanceKm} km")
                Text(String.format("Price: %.3f OMR", job.priceOmr))
                Text("Item: ${job.itemDescription}")
                Text("Phone: ${job.phoneNumber}")
            }
        }

        WaselPrimaryButton(text = "Accept Delivery") {
            viewModel.acceptSelectedJob {
                showDialog.value = true
            }
        }
        WaselPrimaryButton(text = "Back", onClick = onBack)

        if (showDialog.value) {
            AlertDialog(
                onDismissRequest = {
                    showDialog.value = false
                    onBack()
                },
                confirmButton = {
                    TextButton(onClick = {
                        showDialog.value = false
                        onBack()
                    }) {
                        Text("OK")
                    }
                },
                title = { Text("Success") },
                text = { Text("Delivery accepted successfully.") }
            )
        }
    }
}
