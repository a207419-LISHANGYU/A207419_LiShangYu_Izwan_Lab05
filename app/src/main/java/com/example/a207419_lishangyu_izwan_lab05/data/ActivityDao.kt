package com.example.a207419_lishangyu_izwan_lab05.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ActivityDao {

    @Insert
    suspend fun insertActivity(activity: ActivityEntity)

    @Update
    suspend fun updateActivity(activity: ActivityEntity)

    @Query("SELECT * FROM activity_table ORDER BY id DESC")
    fun getAllActivities(): Flow<List<ActivityEntity>>
}