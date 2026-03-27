package com.waseloman.utils

import android.content.Context
import android.location.Geocoder
import java.util.Locale

object GeocodingUtils {
    fun reverseGeocode(context: Context, latitude: Double, longitude: Double): String {
        return runCatching {
            val geocoder = Geocoder(context, Locale.getDefault())
            @Suppress("DEPRECATION")
            val address = geocoder.getFromLocation(latitude, longitude, 1)?.firstOrNull()
            address?.getAddressLine(0) ?: "Pinned location"
        }.getOrDefault("Pinned location")
    }
}
