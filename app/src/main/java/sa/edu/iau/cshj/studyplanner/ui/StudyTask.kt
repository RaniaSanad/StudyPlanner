package sa.edu.iau.cshj.studyplanner.ui

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_tasks")
data class StudyTask(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val course: String,
    @ColumnInfo(name = "is_done")
    val isDone: Boolean = false
)

fun sampleStudyTasks(): List<StudyTask> = listOf(
    StudyTask(1, "Lab 5 report", "CSC 402", true),
    StudyTask(2, "Review Compose state", "CSC 402"),
    StudyTask(3, "Read Chapter 4", "CSC 402"),
    StudyTask(4, "Practice Kotlin", "CSC 402"),
    StudyTask(5, "Review lecture notes", "CSC 402")
)