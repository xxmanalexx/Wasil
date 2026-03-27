package com.waseloman.repository

import com.waseloman.model.DeliveryRequest
import com.waseloman.model.DriverJob
import kotlinx.coroutines.flow.StateFlow

interface DeliveryRepository {
    fun observeJobs(): StateFlow<List<DriverJob>>
    suspend fun addRequest(request: DeliveryRequest)
    suspend fun getJobById(jobId: String): DriverJob?
    suspend fun acceptJob(jobId: String): Boolean
}
