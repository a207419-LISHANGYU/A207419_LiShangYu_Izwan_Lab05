package com.example.a207419_lishangyu_izwan_lab05.data

import kotlinx.coroutines.flow.Flow

class ActivityRepository(private val activityDao: ActivityDao) {

    val allActivities: Flow<List<ActivityEntity>> =
        activityDao.getAllActivities()

    suspend fun insertActivity(activity: ActivityEntity) {
        activityDao.insertActivity(activity)
    }

    suspend fun updateActivity(activity: ActivityEntity) {
        activityDao.updateActivity(activity)
    }
}