package com.example.a207419_lishangyu_izwan_lab05

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.a207419_lishangyu_izwan_lab05.data.ActivityDatabase
import com.example.a207419_lishangyu_izwan_lab05.data.ActivityEntity
import com.example.a207419_lishangyu_izwan_lab05.data.ActivityRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ActivityViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = ActivityDatabase.getDatabase(application).activityDao()
    private val repository = ActivityRepository(dao)

    val allActivities = repository.allActivities.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun addActivity(activityName: String, steps: Int) {
        viewModelScope.launch {
            repository.insertActivity(
                ActivityEntity(
                    activityName = activityName,
                    steps = steps
                )
            )
        }
    }

    fun updateActivity(activity: ActivityEntity) {
        viewModelScope.launch {
            repository.updateActivity(activity)
        }
    }
}