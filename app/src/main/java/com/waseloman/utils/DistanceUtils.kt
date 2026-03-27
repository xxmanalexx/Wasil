package com.waseloman.utils

import android.location.Location
import com.waseloman.model.LocationPoint
import kotlin.math.round

object DistanceUtils {
    fun distanceInKm(from: LocationPoint, to: LocationPoint): Double {
        val result = FloatArray(1)
        Location.distanceBetween(
            from.latitude,
            from.longitude,
            to.latitude,
            to.longitude,
            result
        )
        val km = result.first() / 1000.0
        return round(km * 100.0) / 100.0
    }
}
