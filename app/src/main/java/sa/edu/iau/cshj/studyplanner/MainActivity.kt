package sa.edu.iau.cshj.studyplanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import sa.edu.iau.cshj.studyplanner.navigation.StudyPlannerApp
import sa.edu.iau.cshj.studyplanner.ui.theme.StudyPlannerTheme
import sa.edu.iau.cshj.studyplanner.ui.createReminderChannel
import sa.edu.iau.cshj.studyplanner.ui.scheduleDailyReminder

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        createReminderChannel(this)
        scheduleDailyReminder(this)

        enableEdgeToEdge()

        setContent {
            StudyPlannerTheme {
                StudyPlannerApp()
            }
        }
    }
}