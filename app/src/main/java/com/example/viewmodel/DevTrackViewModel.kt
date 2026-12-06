package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CourseRepository
import com.example.model.CourseModule
import com.example.model.CourseVideo
import com.example.model.DashboardStats
import com.example.model.DevTrackUiState
import com.example.model.FilterOption
import com.example.model.MilestoneFilter
import com.example.model.Priority
import com.example.model.SortOption
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class DevTrackViewModel(
    private val repository: CourseRepository
) : ViewModel() {

    private val selectedFilter = MutableStateFlow(FilterOption.ALL)
    private val selectedSort = MutableStateFlow(SortOption.MILESTONE)
    private val selectedMilestone = MutableStateFlow(MilestoneFilter.ALL)
    private val searchQuery = MutableStateFlow("")
    private val expandedModuleIds = MutableStateFlow<Set<String>?>(null)
    private val highlightedVideoId = MutableStateFlow<String?>(null)
    private val activeNoteVideoId = MutableStateFlow<String?>(null)

    private data class FilterOptionsState(
        val filter: FilterOption,
        val sort: SortOption,
        val milestone: MilestoneFilter,
        val query: String
    )

    private val filterOptionsState = combine(
        selectedFilter,
        selectedSort,
        selectedMilestone,
        searchQuery
    ) { filter, sort, milestone, query ->
        FilterOptionsState(
            filter = filter,
            sort = sort,
            milestone = milestone,
            query = query
        )
    }

    private data class FilterSearchState(
        val options: FilterOptionsState,
        val expandedIds: Set<String>?,
        val highlightedId: String?,
        val activeNoteId: String?
    )

    private val interactionState = combine(
        filterOptionsState,
        expandedModuleIds,
        highlightedVideoId,
        activeNoteVideoId
    ) { options, expanded, highlighted, noteId ->
        FilterSearchState(
            options = options,
            expandedIds = expanded,
            highlightedId = highlighted,
            activeNoteId = noteId
        )
    }

    val uiState: StateFlow<DevTrackUiState> = combine(
        repository.modulesFlow,
        interactionState
    ) { modules, interaction ->
        val stats = computeDashboardStats(modules)
        val filteredModules = filterAndSortModules(
            modules = modules,
            filter = interaction.options.filter,
            sort = interaction.options.sort,
            milestone = interaction.options.milestone,
            query = interaction.options.query
        )

        val defaultExpanded = stats.nextPriority1Video?.moduleId?.let { setOf(it) }
            ?: modules.firstOrNull()?.id?.let { setOf(it) }
            ?: emptySet()

        val effectiveExpanded = when {
            interaction.options.query.isNotBlank() -> filteredModules.map { it.id }.toSet()
            interaction.expandedIds != null -> interaction.expandedIds
            else -> defaultExpanded
        }

        val activeNoteVideo = interaction.activeNoteId?.let { targetId ->
            modules.asSequence()
                .flatMap { it.videos.asSequence() }
                .firstOrNull { it.id == targetId }
        }

        DevTrackUiState(
            modules = modules,
            filteredModules = filteredModules,
            dashboardStats = stats,
            selectedFilter = interaction.options.filter,
            selectedSort = interaction.options.sort,
            selectedMilestone = interaction.options.milestone,
            searchQuery = interaction.options.query,
            expandedModuleIds = effectiveExpanded,
            highlightedVideoId = interaction.highlightedId,
            activeNoteVideo = activeNoteVideo,
            isLoaded = true
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DevTrackUiState()
    )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }

    fun clearSearch() {
        searchQuery.value = ""
    }

    fun onFilterSelected(filter: FilterOption) {
        selectedFilter.value = filter
    }

    fun onSortToggle() {
        selectedSort.update { current ->
            if (current == SortOption.MILESTONE) SortOption.PRIORITY else SortOption.MILESTONE
        }
    }

    fun onSortSelected(sort: SortOption) {
        selectedSort.value = sort
    }

    fun onMilestoneSelected(milestone: MilestoneFilter) {
        selectedMilestone.value = milestone
    }

    fun resetFilters() {
        selectedFilter.value = FilterOption.ALL
        selectedMilestone.value = MilestoneFilter.ALL
        searchQuery.value = ""
    }

    fun toggleModuleExpanded(moduleId: String) {
        val current = expandedModuleIds.value ?: uiState.value.expandedModuleIds
        expandedModuleIds.value = if (current.contains(moduleId)) {
            current - moduleId
        } else {
            current + moduleId
        }
    }

    fun expandOrCollapseAll() {
        val visibleIds = uiState.value.filteredModules.map { it.id }.toSet()
        val currentExpanded = uiState.value.expandedModuleIds
        val allVisibleExpanded = visibleIds.isNotEmpty() && visibleIds.all { currentExpanded.contains(it) }
        expandedModuleIds.value = if (allVisibleExpanded) {
            emptySet()
        } else {
            visibleIds
        }
    }

    fun toggleVideoCompleted(videoId: String) {
        viewModelScope.launch {
            repository.toggleVideoCompleted(videoId)
        }
    }

    fun toggleModuleCompleteAll(moduleId: String) {
        val module = uiState.value.modules.firstOrNull { it.id == moduleId } ?: return
        val markComplete = !module.isAllCompleted
        viewModelScope.launch {
            repository.setModuleCompleted(moduleId, markComplete)
        }
    }

    fun openNoteDialog(video: CourseVideo) {
        activeNoteVideoId.value = video.id
    }

    fun dismissNoteDialog() {
        activeNoteVideoId.value = null
    }

    fun saveNote(videoId: String, note: String) {
        viewModelScope.launch {
            repository.saveVideoNote(videoId, note)
            activeNoteVideoId.value = null
        }
    }

    fun prepareJumpToNextPriority1(): Int? {
        val nextVideo = uiState.value.dashboardStats.nextPriority1Video ?: return null

        // Ensure the next Priority 1 video isn't hidden by an active filter/search/milestone
        if (selectedFilter.value != FilterOption.ALL &&
            selectedFilter.value != FilterOption.PRIORITY_1 &&
            selectedFilter.value != FilterOption.PENDING
        ) {
            selectedFilter.value = FilterOption.ALL
        }
        if (selectedMilestone.value != MilestoneFilter.ALL) {
            selectedMilestone.value = MilestoneFilter.ALL
        }
        if (searchQuery.value.isNotBlank()) {
            searchQuery.value = ""
        }

        val currentExpanded = expandedModuleIds.value ?: uiState.value.expandedModuleIds
        expandedModuleIds.value = currentExpanded + nextVideo.moduleId

        viewModelScope.launch {
            highlightedVideoId.value = nextVideo.id
            delay(1_800)
            if (highlightedVideoId.value == nextVideo.id) {
                highlightedVideoId.value = null
            }
        }

        val updatedFiltered = filterAndSortModules(
            modules = uiState.value.modules,
            filter = selectedFilter.value,
            sort = selectedSort.value,
            milestone = selectedMilestone.value,
            query = searchQuery.value
        )
        return updatedFiltered.indexOfFirst { it.id == nextVideo.moduleId }.takeIf { it >= 0 }
    }

    private fun computeDashboardStats(modules: List<CourseModule>): DashboardStats {
        val allVideos = modules.flatMap { it.videos }
        val totalVideos = allVideos.size
        val completedVideos = allVideos.count { it.isCompleted }
        val overallPercent = if (totalVideos == 0) 0 else ((completedVideos * 100f) / totalVideos).toInt()

        val p1Videos = allVideos.filter { it.priority == Priority.PRIORITY_1 }
        val p1Total = p1Videos.size
        val p1Completed = p1Videos.count { it.isCompleted }
        val p1Percent = if (p1Total == 0) 0 else ((p1Completed * 100f) / p1Total).toInt()

        val nextP1 = p1Videos.firstOrNull { !it.isCompleted }

        return DashboardStats(
            totalVideos = totalVideos,
            completedVideos = completedVideos,
            overallPercent = overallPercent,
            priority1Total = p1Total,
            priority1Completed = p1Completed,
            priority1Percent = p1Percent,
            nextPriority1Video = nextP1
        )
    }

    private fun filterAndSortModules(
        modules: List<CourseModule>,
        filter: FilterOption,
        sort: SortOption,
        milestone: MilestoneFilter,
        query: String
    ): List<CourseModule> {
        val normalizedQuery = query.trim().lowercase()

        val filtered = modules.mapNotNull { module ->
            val priorityMatches = when (filter) {
                FilterOption.ALL, FilterOption.PENDING, FilterOption.COMPLETED -> true
                FilterOption.PRIORITY_1 -> module.priority == Priority.PRIORITY_1
                FilterOption.PRIORITY_2 -> module.priority == Priority.PRIORITY_2
                FilterOption.PRIORITY_3 -> module.priority == Priority.PRIORITY_3
                FilterOption.PRIORITY_4 -> module.priority == Priority.PRIORITY_4
                FilterOption.PRIORITY_5 -> module.priority == Priority.PRIORITY_5
            }

            if (!priorityMatches) return@mapNotNull null

            val milestoneMatches = when (milestone) {
                MilestoneFilter.ALL -> true
                else -> module.milestoneNumber == milestone.milestoneNumber
            }

            if (!milestoneMatches) return@mapNotNull null

            val matchingVideos = module.videos.filter { video ->
                val statusMatches = when (filter) {
                    FilterOption.PENDING -> !video.isCompleted
                    FilterOption.COMPLETED -> video.isCompleted
                    else -> true
                }

                val queryMatches = if (normalizedQuery.isEmpty()) {
                    true
                } else {
                    video.code.lowercase().contains(normalizedQuery) ||
                        video.title.lowercase().contains(normalizedQuery) ||
                        video.note.lowercase().contains(normalizedQuery) ||
                        module.title.lowercase().contains(normalizedQuery) ||
                        module.moduleNumberLabel.lowercase().contains(normalizedQuery) ||
                        module.milestoneLabel.lowercase().contains(normalizedQuery)
                }

                statusMatches && queryMatches
            }

            if (matchingVideos.isEmpty()) {
                null
            } else {
                module.copy(videos = matchingVideos)
            }
        }

        return when (sort) {
            SortOption.MILESTONE -> filtered.sortedWith(
                compareBy<CourseModule> { it.milestoneNumber }
                    .thenBy { it.moduleNumber }
            )
            SortOption.PRIORITY -> filtered.sortedWith(
                compareBy<CourseModule> { it.priority.level }
                    .thenBy { it.milestoneNumber }
                    .thenBy { it.moduleNumber }
            )
        }
    }

    class Factory(private val repository: CourseRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(DevTrackViewModel::class.java)) {
                return DevTrackViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}
