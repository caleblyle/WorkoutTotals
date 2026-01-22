package com.example.workouttotals.dashboard.data

data class DashboardModel(
    val totalActivities: Int = 0,
    val totalRuns: Int = 0,
    val totalRunDistanceInMiles: Double = 0.0,
    val longestRunDistanceInMiles: Double = 0.0,
    val isLoading: Boolean = true,
    val errorMessage: String? = null,
)