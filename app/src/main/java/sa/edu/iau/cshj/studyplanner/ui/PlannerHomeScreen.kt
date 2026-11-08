package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "",
    val totalTasks: Int = 0,
    val doneTasks: Int = 0,
    val tasks: List<String> = emptyList()
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onMarkOneDone: () -> Unit,
    onTaskClick: (String) -> Unit,
    onPlanTasksClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )
        Text("${uiState.doneTasks} of ${uiState.totalTasks} done")
        Button(
            onClick = onMarkOneDone,
            enabled = uiState.doneTasks < uiState.totalTasks
        ) {
            Text("Mark one task done")
        }
        uiState.tasks.forEach { title ->
            OutlinedButton(onClick = { onTaskClick(title) }) { Text(title) }
        }
        Button(onClick = onPlanTasksClick) { Text("Add study tasks") }
    }
}

@Preview(showBackground = true, name = "Nothing done yet")
@Composable
private fun PlannerHomeNothingDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                "Good morning, Student", 3, 0,
                listOf("Lab 5 report", "Review Compose state", "Read Chapter 4")
            ),
            onMarkOneDone = {},
            onTaskClick = {},
            onPlanTasksClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Everything done")
@Composable
private fun PlannerHomeAllDonePreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                "Good morning, Student", 3, 3,
                listOf("Lab 5 report", "Review Compose state", "Read Chapter 4")
            ),
            onMarkOneDone = {},
            onTaskClick = {},
            onPlanTasksClick = {}
        )
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (String) -> Unit,
    onPlanTasksClick: () -> Unit
) {
    var uiState by remember {
        mutableStateOf(
            PlannerUiState(
                greeting = "Good morning, Student",
                totalTasks = 3,
                doneTasks = 1,
                tasks = listOf("Lab 5 report", "Review Compose state", "Read Chapter 4")
            )
        )
    }

    PlannerHomeScreen(
        uiState = uiState,
        onMarkOneDone = {
            uiState = uiState.copy(doneTasks = uiState.doneTasks + 1)
        },
        onTaskClick = onTaskClick,
        onPlanTasksClick = onPlanTasksClick
    )
}