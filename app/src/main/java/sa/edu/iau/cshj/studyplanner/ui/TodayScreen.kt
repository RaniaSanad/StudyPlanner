package sa.edu.iau.cshj.studyplanner.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

@Composable
fun TodayRoute(
    onTaskClick: (Int) -> Unit,
    viewModel: TodayViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isFocusMode = rememberAirplaneModeOn()

    AskNotificationPermission()

    TodayScreen(
        uiState = uiState,
        isFocusMode = isFocusMode,
        onTaskClick = onTaskClick,
        onAddTask = viewModel::onAddTask,
        onTaskCheckedChange = viewModel::onTaskCheckedChange,
        onDeleteTask = viewModel::onDeleteTask,
        onMessageShown = viewModel::onMessageShown,
        onRemindMe = viewModel::onRemindMe
    )
}

@Composable
fun TodayScreen(
    uiState: TodayUiState,
    isFocusMode: Boolean,
    onTaskClick: (Int) -> Unit,
    onAddTask: (String) -> Unit,
    onTaskCheckedChange: (StudyTask, Boolean) -> Unit,
    onDeleteTask: (StudyTask) -> Unit,
    onMessageShown: () -> Unit,
    onRemindMe: () -> Unit
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    LaunchedEffect(uiState.message) {
        val message = uiState.message

        if (message != null) {
            snackbarHostState.showSnackbar(message)
            onMessageShown()
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Today",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.headlineMedium
                )

                TextButton(onClick = onRemindMe) {
                    Text("Remind me")
                }

                TextButton(
                    onClick = {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "Tick a task when you finish it"
                            )
                        }
                    }
                ) {
                    Text("Help")
                }
            }

            if (isFocusMode) {
                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Focus mode: airplane mode is on. No distractions!",
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }

            TodayAddTaskRow(onAddTask)

            when {
                uiState.isLoading -> {
                    CircularProgressIndicator()
                }

                uiState.tasks.isEmpty() -> {
                    Text("No tasks yet. Add your first one above.")
                }

                else -> {

                    Text(
                        "${uiState.tasks.count { it.isDone }} of ${uiState.tasks.size} done"
                    )

                    LazyColumn(
                        modifier = Modifier.weight(1f)
                    ) {
                        items(uiState.tasks, key = { it.id }) { task ->

                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TaskItem(
                                    task = task,
                                    onTaskClick = onTaskClick,
                                    onDoneChange = { _, done ->
                                        onTaskCheckedChange(task, done)
                                    },
                                    modifier = Modifier.weight(1f)
                                )

                                TextButton(
                                    onClick = { onDeleteTask(task) }
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TodayAddTaskRow(onAddTask: (String) -> Unit) {

    var newTitle by rememberSaveable {
        mutableStateOf("")
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        OutlinedTextField(
            value = newTitle,
            onValueChange = { newTitle = it },
            label = { Text("New task") },
            singleLine = true,
            modifier = Modifier.weight(1f)
        )

        Button(
            enabled = newTitle.isNotBlank(),
            onClick = {
                onAddTask(newTitle)
                newTitle = ""
            }
        ) {
            Text("Add")
        }
    }
}