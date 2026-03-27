package com.waseloman.model

import androidx.annotation.Keep

@Keep
data class DriverJob(
    val id: String,
    val pickup: LocationPoint,
    val dropOff: LocationPoint,
    val distanceKm: Double,
    val priceOmr: Double,
    val itemDescription: String,
    val phoneNumber: String
)
