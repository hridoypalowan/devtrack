package com.example.model

enum class Priority(
    val level: Int,
    val shortLabel: String,
    val fullTitle: String
) {
    PRIORITY_1(
        level = 1,
        shortLabel = "P1 • CORE",
        fullTitle = "Priority 1: Self-Sufficient Core Syllabus (Hands-On)"
    ),
    PRIORITY_2(
        level = 2,
        shortLabel = "P2 • BONUS",
        fullTitle = "Priority 2: Optional Bonus Concepts (2x Speed Watch)"
    ),
    PRIORITY_3(
        level = 3,
        shortLabel = "P3 • RECAP",
        fullTitle = "Priority 3: Basic Recap (Completely Optional)"
    ),
    PRIORITY_4(
        level = 4,
        shortLabel = "P4 • EXTRA",
        fullTitle = "Priority 4: Skipped / Extra Modules"
    ),
    PRIORITY_5(
        level = 5,
        shortLabel = "P5 • TASK",
        fullTitle = "Priority 5: Assignments & Tasks"
    )
}

enum class FilterOption(val label: String) {
    ALL("All"),
    PRIORITY_1("Priority 1 (Must Do)"),
    PRIORITY_2("Priority 2 (Optional)"),
    PRIORITY_3("Priority 3 (Recap)"),
    PRIORITY_4("Priority 4 (Skipped)"),
    PRIORITY_5("Priority 5 (Assignments)"),
    PENDING("Pending"),
    COMPLETED("Completed")
}

enum class SortOption(val label: String) {
    MILESTONE("Sort: Milestone (-1 → 11)"),
    PRIORITY("Sort: Priority (1 → 5)")
}

enum class MilestoneFilter(val label: String, val milestoneNumber: Int?) {
    ALL("Milestone: All", null),
    M_MINUS_1("M-1", -1),
    M0("M0", 0),
    M1("M1", 1),
    M2("M2", 2),
    M3("M3", 3),
    M4("M4", 4),
    M5("M5", 5),
    M6("M6", 6),
    M7("M7", 7),
    M8("M8", 8),
    M9("M9", 9),
    M10("M10", 10),
    M11("M11", 11)
}

data class CourseVideo(
    val id: String,
    val code: String,
    val title: String,
    val moduleId: String,
    val milestoneLabel: String,
    val moduleTitle: String,
    val priority: Priority,
    val isCompleted: Boolean = false,
    val note: String = ""
)

data class CourseModule(
    val id: String,
    val orderNumber: Int,
    val milestoneNumber: Int,
    val moduleNumber: Double,
    val milestoneLabel: String,
    val moduleNumberLabel: String,
    val title: String,
    val priority: Priority,
    val videos: List<CourseVideo>
) {
    val completedCount: Int get() = videos.count { it.isCompleted }
    val totalCount: Int get() = videos.size
    val isAllCompleted: Boolean get() = videos.isNotEmpty() && completedCount == totalCount
    val progressFraction: Float get() = if (totalCount == 0) 0f else completedCount.toFloat() / totalCount
}

data class PersistedProgress(
    val completedVideoIds: Set<String> = emptySet(),
    val notesByVideoId: Map<String, String> = emptyMap()
)

data class DashboardStats(
    val totalVideos: Int = 0,
    val completedVideos: Int = 0,
    val overallPercent: Int = 0,
    val priority1Total: Int = 0,
    val priority1Completed: Int = 0,
    val priority1Percent: Int = 0,
    val nextPriority1Video: CourseVideo? = null
)

data class DevTrackUiState(
    val modules: List<CourseModule> = emptyList(),
    val filteredModules: List<CourseModule> = emptyList(),
    val dashboardStats: DashboardStats = DashboardStats(),
    val selectedFilter: FilterOption = FilterOption.ALL,
    val selectedSort: SortOption = SortOption.MILESTONE,
    val selectedMilestone: MilestoneFilter = MilestoneFilter.ALL,
    val searchQuery: String = "",
    val expandedModuleIds: Set<String> = emptySet(),
    val highlightedVideoId: String? = null,
    val activeNoteVideo: CourseVideo? = null,
    val isLoaded: Boolean = false
)
