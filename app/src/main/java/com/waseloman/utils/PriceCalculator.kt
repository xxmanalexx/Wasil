package com.waseloman.utils

import com.waseloman.model.PriceResult
import kotlin.math.round

object PriceCalculator {
    private const val BASE_DISTANCE_KM = 20.0
    private const val BASE_PRICE_OMR = 2.0
    private const val EXTRA_PRICE_PER_KM = 0.050

    fun calculate(distanceKm: Double): PriceResult {
        val rawPrice = if (distanceKm <= BASE_DISTANCE_KM) {
            BASE_PRICE_OMR
        } else {
            BASE_PRICE_OMR + ((distanceKm - BASE_DISTANCE_KM) * EXTRA_PRICE_PER_KM)
        }
        val roundedPrice = round(rawPrice * 1000.0) / 1000.0
        return PriceResult(distanceKm = distanceKm, priceOmr = roundedPrice)
    }
}
