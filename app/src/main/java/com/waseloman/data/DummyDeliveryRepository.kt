package com.waseloman.data

import com.waseloman.model.DeliveryRequest
import com.waseloman.model.DriverJob
import com.waseloman.model.LocationPoint
import com.waseloman.repository.DeliveryRepository
import com.waseloman.utils.PriceCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class DummyDeliveryRepository : DeliveryRepository {
    private val jobs = MutableStateFlow(
        listOf(
            DriverJob(
                id = "job_1",
                pickup = LocationPoint(23.5880, 58.3829, "Muscat"),
                dropOff = LocationPoint(23.6703, 58.1891, "Seeb"),
                distanceKm = 18.0,
                priceOmr = 2.000,
                itemDescription = "Small package",
                phoneNumber = "91234567"
            ),
            DriverJob(
                id = "job_2",
                pickup = LocationPoint(23.5880, 58.4080, "Al Khuwair"),
                dropOff = LocationPoint(23.7051, 57.8898, "Barka"),
                distanceKm = 35.0,
                priceOmr = PriceCalculator.calculate(35.0).priceOmr,
                itemDescription = "Documents",
                phoneNumber = "92345678"
            )
        )
    )

    override fun observeJobs(): StateFlow<List<DriverJob>> = jobs

    override suspend fun addRequest(request: DeliveryRequest) {
        val newJob = DriverJob(
            id = request.id,
            pickup = request.pickup,
            dropOff = request.dropOff,
            distanceKm = request.distanceKm,
            priceOmr = request.priceOmr,
            itemDescription = request.itemDescription,
            phoneNumber = request.phoneNumber
        )
        jobs.update { listOf(newJob) + it }
    }

    override suspend fun getJobById(jobId: String): DriverJob? = jobs.value.firstOrNull { it.id == jobId }

    override suspend fun acceptJob(jobId: String): Boolean {
        val exists = jobs.value.any { it.id == jobId }
        if (exists) {
            jobs.update { current -> current.filterNot { it.id == jobId } }
        }
        return exists
    }
}
