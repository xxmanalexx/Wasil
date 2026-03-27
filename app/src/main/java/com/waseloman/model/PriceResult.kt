package com.waseloman.model

import androidx.annotation.Keep

@Keep
data class PriceResult(
    val distanceKm: Double,
    val priceOmr: Double
)
