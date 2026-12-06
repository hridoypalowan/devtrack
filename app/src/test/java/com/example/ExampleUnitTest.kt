package com.example

import com.example.data.CourseDataSource
import com.example.data.CourseRepository
import com.example.data.ProgressStorage
import com.example.model.FilterOption
import com.example.model.MilestoneFilter
import com.example.model.PersistedProgress
import com.example.model.Priority
import com.example.model.SortOption
import com.example.viewmodel.DevTrackViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

private class InMemoryProgressStorage : ProgressStorage {
    private val state = MutableStateFlow(PersistedProgress())
    override val progressFlow: Flow<PersistedProgress> = state

    override suspend fun toggleVideoCompleted(videoId: String) {
        state.update { current ->
            val updated = current.completedVideoIds.toMutableSet()
            if (updated.contains(videoId)) updated.remove(videoId) else updated.add(videoId)
            current.copy(completedVideoIds = updated)
        }
    }

    override suspend fun setVideosCompleted(videoIds: List<String>, completed: Boolean) {
        state.update { current ->
            val updated = current.completedVideoIds.toMutableSet()
            if (completed) updated.addAll(videoIds) else updated.removeAll(videoIds.toSet())
            current.copy(completedVideoIds = updated)
        }
    }

    override suspend fun saveNote(videoId: String, note: String) {
        state.update { current ->
            val updated = current.notesByVideoId.toMutableMap()
            val trimmed = note.trim()
            if (trimmed.isEmpty()) updated.remove(videoId) else updated[videoId] = trimmed
            current.copy(notesByVideoId = updated)
        }
    }
}

@OptIn(ExperimentalCoroutinesApi::class)
class ExampleUnitTest {

    private val testDispatcher = UnconfinedTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `syllabus contains all 82 modules across Priority 1 to 5`() {
        val syllabus = CourseDataSource.syllabus
        assertEquals(82, syllabus.size)
        assertEquals(19, syllabus.count { it.priority == Priority.PRIORITY_1 })
        assertEquals(4, syllabus.count { it.priority == Priority.PRIORITY_2 })
        assertEquals(9, syllabus.count { it.priority == Priority.PRIORITY_3 })
        assertEquals(39, syllabus.count { it.priority == Priority.PRIORITY_4 })
        assertEquals(11, syllabus.count { it.priority == Priority.PRIORITY_5 })
        assertTrue(syllabus.sumOf { it.totalCount } > 300)
    }

    @Test
    fun `existing video IDs remain identical and preserved`() {
        val syllabus = CourseDataSource.syllabus
        val mod0 = syllabus.first { it.id == "mod_0" }
        assertEquals("mod_0_0-5", mod0.videos.first().id)

        val mod3 = syllabus.first { it.id == "mod_3" }
        assertEquals("mod_3_3-1", mod3.videos.first().id)

        val mod66 = syllabus.first { it.id == "mod_66" }
        assertEquals("mod_66_66-1", mod66.videos.first().id)

        val modMinus1 = syllabus.first { it.id == "m_minus1_mod0" }
        assertEquals("m_minus1_mod0_0-1", modMinus1.videos.first().id)
        assertEquals(-1, modMinus1.milestoneNumber)
    }

    @Test
    fun `viewModel filters by priority, milestone, and search, toggles sort and completes modules`() = runTest {
        val storage = InMemoryProgressStorage()
        val repository = CourseRepository(storage)
        val viewModel = DevTrackViewModel(repository)

        val collectJob = launch { viewModel.uiState.collect {} }
        advanceUntilIdle()

        val initialState = viewModel.uiState.value
        assertTrue(initialState.isLoaded)
        assertEquals("0-5", initialState.dashboardStats.nextPriority1Video?.code)

        // Test sorting toggle
        assertEquals(SortOption.MILESTONE, viewModel.uiState.value.selectedSort)
        val firstMilestoneSorted = viewModel.uiState.value.filteredModules.first()
        assertEquals("m_minus1_mod0", firstMilestoneSorted.id)

        viewModel.onSortToggle()
        advanceUntilIdle()
        assertEquals(SortOption.PRIORITY, viewModel.uiState.value.selectedSort)
        val firstPrioritySorted = viewModel.uiState.value.filteredModules.first()
        assertEquals("mod_0", firstPrioritySorted.id)

        viewModel.onSortToggle()
        advanceUntilIdle()
        assertEquals(SortOption.MILESTONE, viewModel.uiState.value.selectedSort)

        // Test milestone filtering
        viewModel.onMilestoneSelected(MilestoneFilter.M11)
        advanceUntilIdle()
        assertTrue(viewModel.uiState.value.filteredModules.all { it.milestoneNumber == 11 })
        assertEquals(6, viewModel.uiState.value.filteredModules.size) // 64, 65, 66, 67, 68, 69

        viewModel.onMilestoneSelected(MilestoneFilter.ALL)
        advanceUntilIdle()
        assertEquals(82, viewModel.uiState.value.filteredModules.size)

        // Test Priority 4 filtering
        viewModel.onFilterSelected(FilterOption.PRIORITY_4)
        advanceUntilIdle()
        assertEquals(39, viewModel.uiState.value.filteredModules.size)

        // Test Priority 5 filtering
        viewModel.onFilterSelected(FilterOption.PRIORITY_5)
        advanceUntilIdle()
        assertEquals(11, viewModel.uiState.value.filteredModules.size)

        // Reset filters
        viewModel.resetFilters()
        advanceUntilIdle()
        assertEquals(82, viewModel.uiState.value.filteredModules.size)

        // Search by video code "66-1"
        viewModel.onSearchQueryChange("66-1")
        advanceUntilIdle()
        assertEquals(1, viewModel.uiState.value.filteredModules.size)
        assertEquals("66-1", viewModel.uiState.value.filteredModules.first().videos.first().code)

        // Clear search
        viewModel.clearSearch()
        advanceUntilIdle()

        // Complete video and verify
        val firstVideoId = initialState.dashboardStats.nextPriority1Video!!.id
        viewModel.toggleVideoCompleted(firstVideoId)
        advanceUntilIdle()
        assertEquals(1, viewModel.uiState.value.dashboardStats.completedVideos)
        assertEquals("3-1", viewModel.uiState.value.dashboardStats.nextPriority1Video?.code)

        // Save note and verify
        viewModel.saveNote(firstVideoId, "Core tool installation completed")
        advanceUntilIdle()
        val savedVideo = repository.modulesFlow.first()
            .flatMap { it.videos }
            .first { it.id == firstVideoId }
        assertEquals("Core tool installation completed", savedVideo.note)

        collectJob.cancel()
    }
}
