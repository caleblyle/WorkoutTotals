package com.example.workouttotals.dashboard

import android.content.Context
import android.util.Log
import androidx.activity.result.contract.ActivityResultContract
import androidx.health.connect.client.HealthConnectClient
import androidx.health.connect.client.PermissionController
import androidx.health.connect.client.permission.HealthPermission
import androidx.health.connect.client.records.DistanceRecord
import androidx.health.connect.client.records.ExerciseSessionRecord
import androidx.health.connect.client.request.AggregateRequest
import androidx.health.connect.client.request.ReadRecordsRequest
import androidx.health.connect.client.time.TimeRangeFilter
import com.example.workouttotals.dashboard.data.DashboardModel
import java.time.Instant

class HealthConnectManager(private val context: Context) {

    private val healthConnectClient by lazy { HealthConnectClient.getOrCreate(context) }

    val permissions = setOf(
        HealthPermission.getReadPermission(ExerciseSessionRecord::class)
    )

    suspend fun hasPermissions(): Boolean {
        return healthConnectClient
            .permissionController
            .getGrantedPermissions()
            .containsAll(permissions)
    }

    fun requestPermissionsActivityContract(): ActivityResultContract<Set<String>, Set<String>> {
        return PermissionController.createRequestPermissionResultContract()
    }

    suspend fun getActivities(): DashboardModel {
        try {
            val startDate = Instant.parse("2025-01-01T00:00:00.00Z")
            val endDate = Instant.parse("2025-12-31T23:59:59.00Z")
            val response = healthConnectClient.readRecords(
                ReadRecordsRequest(
                    recordType = ExerciseSessionRecord::class,
                    timeRangeFilter = TimeRangeFilter.between(startDate, endDate)
                )
            )
            val runs = response.records
                .filter { it.exerciseType == ExerciseSessionRecord.EXERCISE_TYPE_RUNNING }
            var totalDistance = 0.0
            var maxDistance = 0.0

            for (run in runs) {
                val distance = healthConnectClient.aggregate(
                    AggregateRequest(
                        metrics = setOf(
                            DistanceRecord.DISTANCE_TOTAL,
                        ),
                        timeRangeFilter = TimeRangeFilter.between(run.startTime, run.endTime)
                    )
                )
                val runDistance = distance[DistanceRecord.DISTANCE_TOTAL]?.inMiles ?: 0.0
                totalDistance += runDistance
                maxDistance = maxOf(maxDistance, runDistance)
            }
            val recs = response.records
            Log.i("readActivities", "Found ${recs.size} records, ${runs.size} runs totaling $totalDistance miles with a max run of $maxDistance miles")
            return DashboardModel(
                totalActivities = recs.size,
                totalRuns = runs.size,
                totalRunDistanceInMiles = totalDistance,
                longestRunDistanceInMiles = maxDistance,
                isLoading = false
            )
        }
        catch (ex: Exception) {
            Log.i("readActivities", ex.message ?: "Unknown error")
            return DashboardModel(
                isLoading = false,
                errorMessage = ex.message ?: "Unknown error"
            )
        }
    }

}