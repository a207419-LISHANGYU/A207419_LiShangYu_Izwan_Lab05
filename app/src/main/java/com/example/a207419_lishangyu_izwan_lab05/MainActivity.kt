package com.example.a207419_lishangyu_izwan_lab05

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.a207419_lishangyu_izwan_lab05.data.ActivityEntity
import com.example.a207419_lishangyu_izwan_lab05.ui.theme.A207419_LiShangYu_Izwan_Lab05Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            A207419_LiShangYu_Izwan_Lab05Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    StepBloomApp()
                }
            }
        }
    }
}

@Composable
fun StepBloomApp(
    activityViewModel: ActivityViewModel = viewModel()
) {
    var currentPage by remember { mutableStateOf("home") }
    val activities by activityViewModel.allActivities.collectAsState()

    when (currentPage) {
        "home" -> {
            HomeScreen(
                activities = activities,
                onGoToInsert = { currentPage = "insert" },
                onGoToSummary = { currentPage = "summary" }
            )
        }

        "insert" -> {
            InsertScreen(
                onAddActivity = { name, steps ->
                    activityViewModel.addActivity(name, steps)
                },
                onBack = { currentPage = "home" }
            )
        }

        "summary" -> {
            SummaryScreen(
                activities = activities,
                onBack = { currentPage = "home" }
            )
        }
    }
}

@Composable
fun HomeScreen(
    activities: List<ActivityEntity>,
    onGoToInsert: () -> Unit,
    onGoToSummary: () -> Unit
) {
    val totalActivities = activities.size
    val totalSteps = activities.sumOf { it.steps }
    val totalCalories = totalSteps * 0.04

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "StepBloom",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "SDG 3: Good Health and Well-being",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Overall Data",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(12.dp))

        HomeDataCard(
            title = "Total Activities",
            value = totalActivities.toString()
        )

        HomeDataCard(
            title = "Total Steps",
            value = totalSteps.toString()
        )

        HomeDataCard(
            title = "Total Calories",
            value = "%.1f kcal".format(totalCalories)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onGoToInsert,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Insert New Data")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onGoToSummary,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Summary")
        }
    }
}

@Composable
fun InsertScreen(
    onAddActivity: (String, Int) -> Unit,
    onBack: () -> Unit
) {
    var activityName by remember { mutableStateOf("") }
    var stepsText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Insert New Data",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Add your activity and steps.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = activityName,
            onValueChange = { activityName = it },
            label = { Text("Activity Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = stepsText,
            onValueChange = { stepsText = it },
            label = { Text("Steps") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val steps = stepsText.toIntOrNull()

                if (activityName.isNotBlank() && steps != null) {
                    onAddActivity(activityName, steps)
                    activityName = ""
                    stepsText = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save Activity")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }
    }
}

@Composable
fun SummaryScreen(
    activities: List<ActivityEntity>,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Activity Summary",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "All saved activities from Room Database.",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (activities.isEmpty()) {
            Text(
                text = "No activity saved yet.",
                style = MaterialTheme.typography.bodyMedium
            )
        } else {
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(activities) { activity ->
                    val calories = activity.steps * 0.04

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp)
                        ) {
                            Text(
                                text = activity.activityName,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "Steps: ${activity.steps}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Text(
                                text = "Calories: %.1f kcal".format(calories),
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }
    }
}

@Composable
fun HomeDataCard(
    title: String,
    value: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}