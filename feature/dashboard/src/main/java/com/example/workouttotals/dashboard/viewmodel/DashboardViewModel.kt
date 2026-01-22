package com.example.workouttotals.dashboard.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.workouttotals.dashboard.HealthConnectManager
import com.example.workouttotals.dashboard.data.DashboardModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val healthConnectManager: HealthConnectManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardModel())
    val uiState: StateFlow<DashboardModel> = _uiState.asStateFlow()


    init {
        viewModelScope.launch {
            readActivities()
        }
    }

    suspend fun readActivities() {
        if (!healthConnectManager.hasPermissions()) {
            healthConnectManager.requestPermissionsActivityContract()
            _uiState.update { it.copy(
                isLoading = false,
                errorMessage = "Please grant permissions to Health Connect"
            ) }
            return
        }

        healthConnectManager.getActivities()?.let { newData ->
            Log.i("updating activities", newData.toString())
            _uiState.update { newData }
        }

    }

}