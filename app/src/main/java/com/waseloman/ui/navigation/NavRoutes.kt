package com.waseloman.ui.navigation

object NavRoutes {
    const val SPLASH = "splash"
    const val HOME = "home"
    const val REQUEST = "request"
    const val MAP_PICKUP = "map_pickup"
    const val MAP_DROPOFF = "map_dropoff"
    const val SUMMARY = "summary"
    const val DRIVER_JOBS = "driver_jobs"
    const val JOB_DETAILS = "job_details/{jobId}"

    fun jobDetails(jobId: String): String = "job_details/$jobId"
}
