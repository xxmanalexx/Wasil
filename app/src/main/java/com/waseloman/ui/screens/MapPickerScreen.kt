package com.waseloman.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import com.waseloman.model.LocationPoint
import com.waseloman.ui.components.WaselPrimaryButton
import com.waseloman.utils.GeocodingUtils

@Composable
fun MapPickerScreen(
    title: String,
    onLocationPicked: (LocationPoint) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val selected = remember { mutableStateOf<LatLng?>(null) }
    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(23.5880, 58.3829), 9f)
    }

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.padding(16.dp)
            )
            GoogleMap(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxSize(),
                cameraPositionState = cameraPositionState,
                properties = MapProperties(isMyLocationEnabled = false),
                onMapClick = { selected.value = it }
            ) {
                selected.value?.let {
                    Marker(state = MarkerState(position = it), title = "Selected location")
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (selected.value == null) "Tap on map to select location" else "Location selected",
                    style = MaterialTheme.typography.bodyMedium
                )
                WaselPrimaryButton(text = "Confirm Location") {
                    selected.value?.let {
                        val address = GeocodingUtils.reverseGeocode(context, it.latitude, it.longitude)
                        onLocationPicked(LocationPoint(it.latitude, it.longitude, address))
                    }
                }
                WaselPrimaryButton(text = "Back", onClick = onBack)
            }
        }
    }
}
