package com.waseloman.model

import androidx.annotation.Keep
import java.util.UUID

@Keep
data class DeliveryRequest(
    val id: String = UUID.randomUUID().toString(),
    val pickup: LocationPoint,
    val dropOff: LocationPoint,
    val distanceKm: Double,
    val priceOmr: Double,
    val senderName: String,
    val receiverName: String,
    val phoneNumber: String,
    val itemDescription: String,
    val notes: String,
    val status: DeliveryStatus = DeliveryStatus.OPEN
)

enum class DeliveryStatus {
    OPEN,
    ACCEPTED
}
