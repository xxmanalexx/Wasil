package com.waseloman.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.waseloman.model.DriverJob
import com.waseloman.repository.DeliveryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DriverJobsState(
    val jobs: List<DriverJob> = emptyList(),
    val selectedJob: DriverJob? = null,
    val loading: Boolean = false,
    val successMessage: String? = null
)

class DriverJobsViewModel(private val repository: DeliveryRepository) : ViewModel() {
    private val _state = MutableStateFlow(DriverJobsState())
    val state: StateFlow<DriverJobsState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeJobs().collect { jobs ->
                _state.update { it.copy(jobs = jobs, loading = false) }
            }
        }
    }

    fun loadJob(jobId: String) {
        viewModelScope.launch {
            _state.update { it.copy(loading = true) }
            val job = repository.getJobById(jobId)
            _state.update { it.copy(selectedJob = job, loading = false) }
        }
    }

    fun acceptSelectedJob(onAccepted: () -> Unit) {
        val id = _state.value.selectedJob?.id ?: return
        viewModelScope.launch {
            val accepted = repository.acceptJob(id)
            if (accepted) {
                _state.update {
                    it.copy(
                        selectedJob = null,
                        successMessage = "Delivery accepted successfully."
                    )
                }
                onAccepted()
            }
        }
    }

    fun clearSuccess() {
        _state.update { it.copy(successMessage = null) }
    }

    class Factory(private val repository: DeliveryRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return DriverJobsViewModel(repository) as T
        }
    }
}
