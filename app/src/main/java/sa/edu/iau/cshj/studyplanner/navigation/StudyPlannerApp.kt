package sa.edu.iau.cshj.studyplanner.navigation

import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import sa.edu.iau.cshj.studyplanner.ui.TodayRoute
import sa.edu.iau.cshj.studyplanner.ui.TodayViewModel
import sa.edu.iau.cshj.studyplanner.ui.TaskDetailRoute

@Composable
fun StudyPlannerApp(modifier: Modifier = Modifier) {

    val navController = rememberNavController()

    val todayViewModel: TodayViewModel = viewModel()

    val uiState by todayViewModel.uiState.collectAsStateWithLifecycle()

    NavHost(
        navController = navController,
        startDestination = PlannerHome,
        modifier = modifier
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {

        composable<PlannerHome> {
            TodayRoute(
                onTaskClick = { id ->
                    navController.navigate(TaskDetail(id))
                },
                viewModel = todayViewModel
            )
        }

        composable<TaskDetail> { backStackEntry ->

            val detail: TaskDetail = backStackEntry.toRoute()

            val task = uiState.tasks.firstOrNull {
                it.id == detail.id
            }

            TaskDetailRoute(
                title = task?.title ?: "Task not found",
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }
    }
}