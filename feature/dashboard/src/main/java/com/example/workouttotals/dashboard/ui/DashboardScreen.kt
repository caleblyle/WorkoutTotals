package com.example.workouttotals.dashboard.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.workouttotals.dashboard.viewmodel.DashboardViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.workouttotals.dashboard.data.DashboardModel

@Composable
fun DashboardScreen(
    modifier: Modifier = Modifier,
    viewModel: DashboardViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsState()
    DashboardContent(
        state = state,
        modifier = modifier
    )

}

@Composable
fun DashboardContent(state: DashboardModel, modifier: Modifier = Modifier) {
    Box(modifier = modifier) {
        when {
            state.isLoading -> LoadingScreen()
            state.errorMessage != null -> ErrorScreen(text = state.errorMessage)
            else -> DashboardScreenContent(state)
        }
    }
}

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorScreen(text: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text)
    }
}

@Composable
fun DashboardScreenContent(
    state: DashboardModel,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier) {
        DashboardValue(
            title = "Total Activities",
            value = state.totalActivities.toString(),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        DashboardValue(
            title = "Total Runs",
            value = state.totalRuns.toString(),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        DashboardValue(
            title = "Total Run Distance",
            value = "${String.format("%.2f", state.totalRunDistanceInMiles)} miles",
            modifier = Modifier.padding(bottom = 16.dp)
        )

        DashboardValue(
            title = "Longest Run Distance",
            value = "${String.format("%.2f", state.longestRunDistanceInMiles)} miles",
            modifier = Modifier.padding(bottom = 16.dp)
        )
    }
}

@Composable
fun DashboardValue(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = title,
        style = MaterialTheme.typography.headlineSmall,
        color = Color.White
    )

    Text(
        text = value,
        style = MaterialTheme.typography.bodyMedium,
        color = Color.White
    )
}

@Preview
@Composable
private fun DashboardLoadingPreview() {
    DashboardContent(
        state = DashboardModel(isLoading = true)
    )
}

@Preview
@Composable
private fun DashboardErrorPreview() {
    DashboardContent(
        state = DashboardModel(errorMessage = "There was an unknown error")
    )
}

@Preview
@Composable
private fun DashboardPreview() {
    DashboardContent(
        state = DashboardModel(
            totalActivities = 471,
            totalRuns = 107,
            totalRunDistanceInMiles = 101.0,
            longestRunDistanceInMiles = 6.2,
            isLoading = false,
        )
    )
}