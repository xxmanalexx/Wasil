package com.waseloman.model

import androidx.annotation.Keep

@Keep
data class LocationPoint(
    val latitude: Double,
    val longitude: Double,
    val address: String = "Unknown location"
)
