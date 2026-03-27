package com.waseloman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.waseloman.model.DriverJob
import com.waseloman.ui.components.WaselPrimaryButton
import com.waseloman.viewmodel.DriverJobsViewModel

@Composable
fun DriverJobsScreen(
    viewModel: DriverJobsViewModel,
    onOpenJob: (String) -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Available Jobs", style = MaterialTheme.typography.headlineSmall)

        if (state.jobs.isEmpty()) {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Icon(Icons.Default.Inbox, contentDescription = null)
                Text("No jobs available right now.")
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(state.jobs) { job ->
                    JobCard(job = job, onOpenJob = onOpenJob)
                }
            }
        }
    }
}

@Composable
private fun JobCard(job: DriverJob, onOpenJob: (String) -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text("Pickup: ${job.pickup.address}")
            Text("Drop-off: ${job.dropOff.address}")
            Text("Distance: ${job.distanceKm} km")
            Text(String.format("Price: %.3f OMR", job.priceOmr))
            Text("Item: ${job.itemDescription}")
            WaselPrimaryButton(text = "View Details") { onOpenJob(job.id) }
        }
    }
}
