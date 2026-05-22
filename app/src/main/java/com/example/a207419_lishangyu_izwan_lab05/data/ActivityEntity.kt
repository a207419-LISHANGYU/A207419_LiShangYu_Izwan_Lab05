package com.example.a207419_lishangyu_izwan_lab05.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "activity_table")
data class ActivityEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val activityName: String,
    val steps: Int
)