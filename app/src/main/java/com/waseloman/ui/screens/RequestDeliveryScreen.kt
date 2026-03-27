package com.waseloman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.waseloman.ui.components.InfoCard
import com.waseloman.ui.components.WaselPrimaryButton
import com.waseloman.viewmodel.RequestDeliveryViewModel

@Composable
fun RequestDeliveryScreen(
    viewModel: RequestDeliveryViewModel,
    onPickPickup: () -> Unit,
    onPickDropOff: () -> Unit,
    onSubmitSuccess: () -> Unit
) {
    val state by viewModel.state.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Request Delivery", style = MaterialTheme.typography.headlineSmall)

        InfoCard(
            title = "Pickup",
            value = state.pickup?.address ?: "Select pickup location",
            modifier = Modifier.fillMaxWidth()
        )
        WaselPrimaryButton(text = "Pick Pickup on Map", onClick = onPickPickup)
        state.errors["pickup"]?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        InfoCard(
            title = "Drop-off",
            value = state.dropOff?.address ?: "Select drop-off location",
            modifier = Modifier.fillMaxWidth()
        )
        WaselPrimaryButton(text = "Pick Drop-off on Map", onClick = onPickDropOff)
        state.errors["dropOff"]?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
            InfoCard(
                title = "Distance",
                value = "${state.distanceKm} km",
                modifier = Modifier.weight(1f)
            )
            InfoCard(
                title = "Price",
                value = String.format("%.3f OMR", state.priceOmr),
                modifier = Modifier.weight(1f)
            )
        }

        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Icon(Icons.Default.LocationOn, contentDescription = null)
            Text("Map-based location selection")
            Icon(Icons.Default.Payments, contentDescription = null)
        }

        OutlinedTextField(
            value = state.senderName,
            onValueChange = viewModel::updateSenderName,
            label = { Text("Sender name (optional)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.receiverName,
            onValueChange = viewModel::updateReceiverName,
            label = { Text("Receiver name (optional)") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.phoneNumber,
            onValueChange = viewModel::updatePhoneNumber,
            label = { Text("Phone number") },
            modifier = Modifier.fillMaxWidth()
        )
        state.errors["phone"]?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        OutlinedTextField(
            value = state.itemDescription,
            onValueChange = viewModel::updateItemDescription,
            label = { Text("Item description") },
            modifier = Modifier.fillMaxWidth()
        )
        state.errors["item"]?.let { Text(it, color = MaterialTheme.colorScheme.error) }

        OutlinedTextField(
            value = state.notes,
            onValueChange = viewModel::updateNotes,
            label = { Text("Notes (optional)") },
            modifier = Modifier.fillMaxWidth()
        )

        WaselPrimaryButton(text = "Confirm Delivery Request") {
            viewModel.submit(onSuccess = onSubmitSuccess)
        }
        if (state.isSubmitting) {
            CircularProgressIndicator()
        }
        Spacer(modifier = Modifier.height(24.dp))
    }
}
