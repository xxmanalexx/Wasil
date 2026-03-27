package com.waseloman.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.waseloman.model.DeliveryRequest
import com.waseloman.model.LocationPoint
import com.waseloman.repository.DeliveryRepository
import com.waseloman.utils.DistanceUtils
import com.waseloman.utils.PriceCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RequestFormState(
    val pickup: LocationPoint? = null,
    val dropOff: LocationPoint? = null,
    val senderName: String = "",
    val receiverName: String = "",
    val phoneNumber: String = "",
    val itemDescription: String = "",
    val notes: String = "",
    val distanceKm: Double = 0.0,
    val priceOmr: Double = 0.0,
    val errors: Map<String, String> = emptyMap(),
    val latestRequest: DeliveryRequest? = null,
    val isSubmitting: Boolean = false
)

class RequestDeliveryViewModel(
    private val repository: DeliveryRepository
) : ViewModel() {

    private val _state = MutableStateFlow(RequestFormState())
    val state: StateFlow<RequestFormState> = _state.asStateFlow()

    fun setPickup(point: LocationPoint) {
        _state.update { it.copy(pickup = point) }
        recalculate()
    }

    fun setDropOff(point: LocationPoint) {
        _state.update { it.copy(dropOff = point) }
        recalculate()
    }

    fun updateSenderName(value: String) = _state.update { it.copy(senderName = value) }
    fun updateReceiverName(value: String) = _state.update { it.copy(receiverName = value) }
    fun updatePhoneNumber(value: String) = _state.update { it.copy(phoneNumber = value) }
    fun updateItemDescription(value: String) = _state.update { it.copy(itemDescription = value) }
    fun updateNotes(value: String) = _state.update { it.copy(notes = value) }

    private fun recalculate() {
        val s = _state.value
        val pickup = s.pickup
        val dropOff = s.dropOff
        if (pickup != null && dropOff != null) {
            val distance = DistanceUtils.distanceInKm(pickup, dropOff)
            val price = PriceCalculator.calculate(distance).priceOmr
            _state.update { it.copy(distanceKm = distance, priceOmr = price) }
        }
    }

    fun submit(onSuccess: () -> Unit) {
        val current = _state.value
        val errors = mutableMapOf<String, String>()
        if (current.pickup == null) errors["pickup"] = "Pickup location is required"
        if (current.dropOff == null) errors["dropOff"] = "Drop-off location is required"
        if (current.phoneNumber.isBlank()) errors["phone"] = "Phone number is required"
        if (current.itemDescription.isBlank()) errors["item"] = "Item description is required"

        if (errors.isNotEmpty()) {
            _state.update { it.copy(errors = errors) }
            return
        }

        val request = DeliveryRequest(
            pickup = current.pickup!!,
            dropOff = current.dropOff!!,
            distanceKm = current.distanceKm,
            priceOmr = current.priceOmr,
            senderName = current.senderName,
            receiverName = current.receiverName,
            phoneNumber = current.phoneNumber,
            itemDescription = current.itemDescription,
            notes = current.notes
        )

        viewModelScope.launch {
            _state.update { it.copy(isSubmitting = true, errors = emptyMap()) }
            repository.addRequest(request)
            _state.update { it.copy(isSubmitting = false, latestRequest = request) }
            onSuccess()
        }
    }

    fun clearLatestRequest() {
        _state.update { it.copy(latestRequest = null) }
    }

    class Factory(private val repository: DeliveryRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return RequestDeliveryViewModel(repository) as T
        }
    }
}
