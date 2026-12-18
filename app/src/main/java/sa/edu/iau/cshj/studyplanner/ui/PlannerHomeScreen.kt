package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.listSaver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme

data class PlannerUiState(
    val greeting: String = "",
    val tasks: List<StudyTask> = emptyList()
)

private val TaskListSaver = listSaver<List<StudyTask>, Any>(
    save = { tasks ->
        tasks.flatMap { task ->
            listOf(task.id, task.title, task.course, task.isDone)
        }
    },
    restore = { values ->
        values.chunked(4).map { item ->
            StudyTask(
                id = item[0] as Int,
                title = item[1] as String,
                course = item[2] as String,
                isDone = item[3] as Boolean
            )
        }
    }
)

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onTaskClick: (Int) -> Unit,
    onDoneChange: (Int, Boolean) -> Unit,
    onPlanTasksClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            "${uiState.tasks.count { it.isDone }} of ${uiState.tasks.size} done"
        )

        LazyColumn(
            modifier = Modifier.weight(1f).fillMaxWidth()
        ) {
            items(uiState.tasks, key = { it.id }) { task ->
                TaskItem(
                    task = task,
                    onTaskClick = onTaskClick,
                    onDoneChange = onDoneChange
                )
            }
        }

        Button(onClick = onPlanTasksClick) {
            Text("Add study tasks")
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun PlannerHomeFiveTasksPreview() {
    StudyPlannerTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(
                greeting = "Good morning, Student",
                tasks = sampleStudyTasks()
            ),
            onTaskClick = {},
            onDoneChange = { _, _ -> },
            onPlanTasksClick = {}
        )
    }
}

@Composable
fun PlannerHomeRoute(
    onTaskClick: (Int) -> Unit,
    onPlanTasksClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var tasks by rememberSaveable(stateSaver = TaskListSaver) {
        mutableStateOf(sampleStudyTasks())
    }

    PlannerHomeScreen(
        uiState = PlannerUiState(
            greeting = "Good morning, Student",
            tasks = tasks
        ),
        onTaskClick = onTaskClick,
        onDoneChange = { id, done ->
            tasks = tasks.map { task ->
                if (task.id == id) {
                    task.copy(isDone = done)
                } else {
                    task
                }
            }
        },
        onPlanTasksClick = onPlanTasksClick,
        modifier = modifier
    )
}