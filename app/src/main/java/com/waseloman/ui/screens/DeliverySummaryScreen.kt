package com.waseloman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.waseloman.model.DeliveryRequest
import com.waseloman.ui.components.KeyValueRow
import com.waseloman.ui.components.WaselPrimaryButton

@Composable
fun DeliverySummaryScreen(
    request: DeliveryRequest,
    onBackHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Delivery Summary", style = MaterialTheme.typography.headlineSmall)
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                KeyValueRow("Pickup", request.pickup.address)
                KeyValueRow("Drop-off", request.dropOff.address)
                KeyValueRow("Distance", "${request.distanceKm} km")
                KeyValueRow("Price", String.format("%.3f OMR", request.priceOmr))
                KeyValueRow("Item", request.itemDescription)
                if (request.notes.isNotBlank()) KeyValueRow("Notes", request.notes)
            }
        }

        Text(
            "Your delivery request has been created successfully.",
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )
        WaselPrimaryButton(text = "Back to Home", onClick = onBackHome)
    }
}
