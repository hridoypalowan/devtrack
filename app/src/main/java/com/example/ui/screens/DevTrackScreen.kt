package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.FilterListOff
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.UnfoldLess
import androidx.compose.material.icons.rounded.UnfoldMore
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CourseVideo
import com.example.model.DevTrackUiState
import com.example.model.FilterOption
import com.example.model.MilestoneFilter
import com.example.model.SortOption
import com.example.ui.components.DashboardCard
import com.example.ui.components.FilterAndSearchSection
import com.example.ui.components.ModuleCard
import com.example.ui.components.NoteEditorDialog
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDim
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ZincBorder
import com.example.ui.theme.ZincSurface
import kotlinx.coroutines.launch

@Composable
fun DevTrackScreen(
    uiState: DevTrackUiState,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onFilterSelected: (FilterOption) -> Unit,
    onSortToggle: () -> Unit,
    onMilestoneSelected: (MilestoneFilter) -> Unit,
    onResetFilters: () -> Unit,
    onToggleModuleExpanded: (String) -> Unit,
    onExpandOrCollapseAll: () -> Unit,
    onToggleVideoCompleted: (String) -> Unit,
    onToggleModuleCompleteAll: (String) -> Unit,
    onOpenNoteDialog: (CourseVideo) -> Unit,
    onDismissNoteDialog: () -> Unit,
    onSaveNote: (String, String) -> Unit,
    onJumpToNextPriority1: () -> Int?
) {
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Clear search, milestone filter, or non-default priority filter on back press for seamless UX
    val hasActiveFilter = uiState.searchQuery.isNotBlank() ||
        uiState.selectedFilter != FilterOption.ALL ||
        uiState.selectedMilestone != MilestoneFilter.ALL

    BackHandler(enabled = hasActiveFilter) {
        if (uiState.searchQuery.isNotBlank()) {
            onClearSearch()
        } else {
            onResetFilters()
        }
    }

    val activeNoteVideo = uiState.activeNoteVideo
    if (activeNoteVideo != null) {
        NoteEditorDialog(
            video = activeNoteVideo,
            onDismiss = onDismissNoteDialog,
            onSave = { note -> onSaveNote(activeNoteVideo.id, note) }
        )
    }

    Scaffold(
        containerColor = ObsidianBackground,
        contentWindowInsets = WindowInsets.safeDrawing
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val isExpandedLayout = maxWidth >= 840.dp

            if (isExpandedLayout) {
                ExpandedDevTrackLayout(
                    uiState = uiState,
                    listState = listState,
                    onSearchQueryChange = onSearchQueryChange,
                    onClearSearch = onClearSearch,
                    onFilterSelected = onFilterSelected,
                    onSortToggle = onSortToggle,
                    onMilestoneSelected = onMilestoneSelected,
                    onResetFilters = onResetFilters,
                    onToggleModuleExpanded = onToggleModuleExpanded,
                    onExpandOrCollapseAll = onExpandOrCollapseAll,
                    onToggleVideoCompleted = onToggleVideoCompleted,
                    onToggleModuleCompleteAll = onToggleModuleCompleteAll,
                    onOpenNoteDialog = onOpenNoteDialog,
                    onContinueNextClick = {
                        val targetIndex = onJumpToNextPriority1()
                        if (targetIndex != null) {
                            coroutineScope.launch {
                                listState.animateScrollToItem(targetIndex)
                            }
                        }
                    }
                )
            } else {
                CompactDevTrackLayout(
                    uiState = uiState,
                    listState = listState,
                    onSearchQueryChange = onSearchQueryChange,
                    onClearSearch = onClearSearch,
                    onFilterSelected = onFilterSelected,
                    onSortToggle = onSortToggle,
                    onMilestoneSelected = onMilestoneSelected,
                    onResetFilters = onResetFilters,
                    onToggleModuleExpanded = onToggleModuleExpanded,
                    onExpandOrCollapseAll = onExpandOrCollapseAll,
                    onToggleVideoCompleted = onToggleVideoCompleted,
                    onToggleModuleCompleteAll = onToggleModuleCompleteAll,
                    onOpenNoteDialog = onOpenNoteDialog,
                    onContinueNextClick = {
                        val targetIndex = onJumpToNextPriority1()
                        if (targetIndex != null) {
                            coroutineScope.launch {
                                // Account for header items (TopBar, Dashboard, FilterSearch, SectionHeader = 4 items)
                                listState.animateScrollToItem(targetIndex + 4)
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun CompactDevTrackLayout(
    uiState: DevTrackUiState,
    listState: LazyListState,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onFilterSelected: (FilterOption) -> Unit,
    onSortToggle: () -> Unit,
    onMilestoneSelected: (MilestoneFilter) -> Unit,
    onResetFilters: () -> Unit,
    onToggleModuleExpanded: (String) -> Unit,
    onExpandOrCollapseAll: () -> Unit,
    onToggleVideoCompleted: (String) -> Unit,
    onToggleModuleCompleteAll: (String) -> Unit,
    onOpenNoteDialog: (CourseVideo) -> Unit,
    onContinueNextClick: () -> Unit
) {
    val visibleIds = uiState.filteredModules.map { it.id }
    val allExpanded = visibleIds.isNotEmpty() && visibleIds.all { uiState.expandedModuleIds.contains(it) }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 720.dp)
                .testTag("modules_lazy_column"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "header") {
                DevTrackTopBar()
            }

            item(key = "dashboard") {
                DashboardCard(
                    stats = uiState.dashboardStats,
                    onContinueNextClick = onContinueNextClick,
                    onQuickCompleteNextClick = onToggleVideoCompleted
                )
            }

            item(key = "search_filter") {
                FilterAndSearchSection(
                    searchQuery = uiState.searchQuery,
                    selectedFilter = uiState.selectedFilter,
                    onSearchQueryChange = onSearchQueryChange,
                    onClearSearch = onClearSearch,
                    onFilterSelected = onFilterSelected
                )
            }

            item(key = "list_controls") {
                SyllabusControlsRow(
                    moduleCount = uiState.filteredModules.size,
                    videoCount = uiState.filteredModules.sumOf { it.videos.size },
                    allExpanded = allExpanded,
                    selectedSort = uiState.selectedSort,
                    selectedMilestone = uiState.selectedMilestone,
                    onSortToggle = onSortToggle,
                    onMilestoneSelected = onMilestoneSelected,
                    onExpandOrCollapseAll = onExpandOrCollapseAll
                )
            }

            if (uiState.filteredModules.isEmpty() && uiState.isLoaded) {
                item(key = "empty_state") {
                    EmptyFilterState(onResetFilters = onResetFilters)
                }
            } else {
                items(
                    items = uiState.filteredModules,
                    key = { it.id }
                ) { module ->
                    ModuleCard(
                        module = module,
                        isExpanded = uiState.expandedModuleIds.contains(module.id),
                        highlightedVideoId = uiState.highlightedVideoId,
                        onToggleExpand = { onToggleModuleExpanded(module.id) },
                        onToggleCompleteAll = { onToggleModuleCompleteAll(module.id) },
                        onToggleVideo = onToggleVideoCompleted,
                        onOpenNote = onOpenNoteDialog
                    )
                }
            }

            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun ExpandedDevTrackLayout(
    uiState: DevTrackUiState,
    listState: LazyListState,
    onSearchQueryChange: (String) -> Unit,
    onClearSearch: () -> Unit,
    onFilterSelected: (FilterOption) -> Unit,
    onSortToggle: () -> Unit,
    onMilestoneSelected: (MilestoneFilter) -> Unit,
    onResetFilters: () -> Unit,
    onToggleModuleExpanded: (String) -> Unit,
    onExpandOrCollapseAll: () -> Unit,
    onToggleVideoCompleted: (String) -> Unit,
    onToggleModuleCompleteAll: (String) -> Unit,
    onOpenNoteDialog: (CourseVideo) -> Unit,
    onContinueNextClick: () -> Unit
) {
    val visibleIds = uiState.filteredModules.map { it.id }
    val allExpanded = visibleIds.isNotEmpty() && visibleIds.all { uiState.expandedModuleIds.contains(it) }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Left Sticky Overview Column
        Column(
            modifier = Modifier
                .width(380.dp)
                .fillMaxHeight()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            DevTrackTopBar()
            DashboardCard(
                stats = uiState.dashboardStats,
                onContinueNextClick = onContinueNextClick,
                onQuickCompleteNextClick = onToggleVideoCompleted
            )
            FilterAndSearchSection(
                searchQuery = uiState.searchQuery,
                selectedFilter = uiState.selectedFilter,
                onSearchQueryChange = onSearchQueryChange,
                onClearSearch = onClearSearch,
                onFilterSelected = onFilterSelected
            )
        }

        // Right Syllabus Modules Column
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SyllabusControlsRow(
                moduleCount = uiState.filteredModules.size,
                videoCount = uiState.filteredModules.sumOf { it.videos.size },
                allExpanded = allExpanded,
                selectedSort = uiState.selectedSort,
                selectedMilestone = uiState.selectedMilestone,
                onSortToggle = onSortToggle,
                onMilestoneSelected = onMilestoneSelected,
                onExpandOrCollapseAll = onExpandOrCollapseAll
            )

            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .testTag("modules_lazy_column"),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                if (uiState.filteredModules.isEmpty() && uiState.isLoaded) {
                    item(key = "empty_state") {
                        EmptyFilterState(onResetFilters = onResetFilters)
                    }
                } else {
                    items(
                        items = uiState.filteredModules,
                        key = { it.id }
                    ) { module ->
                        ModuleCard(
                            module = module,
                            isExpanded = uiState.expandedModuleIds.contains(module.id),
                            highlightedVideoId = uiState.highlightedVideoId,
                            onToggleExpand = { onToggleModuleExpanded(module.id) },
                            onToggleCompleteAll = { onToggleModuleCompleteAll(module.id) },
                            onToggleVideo = onToggleVideoCompleted,
                            onOpenNote = onOpenNoteDialog
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DevTrackTopBar() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(EmeraldSurface),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.Code,
                contentDescription = null,
                tint = EmeraldBright,
                modifier = Modifier.size(24.dp)
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineSmall,
                    color = TextPrimary
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = EmeraldSurface,
                    border = BorderStroke(1.dp, EmeraldDim)
                ) {
                    Text(
                        text = "OFFLINE",
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldBright,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
            Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun SyllabusControlsRow(
    moduleCount: Int,
    videoCount: Int,
    allExpanded: Boolean,
    selectedSort: SortOption,
    selectedMilestone: MilestoneFilter,
    onSortToggle: () -> Unit,
    onMilestoneSelected: (MilestoneFilter) -> Unit,
    onExpandOrCollapseAll: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // Line 1: Modules/Videos count + Expand/Collapse All
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "$moduleCount Modules • $videoCount Videos",
                style = MaterialTheme.typography.labelMedium,
                color = TextSecondary
            )

            if (moduleCount > 0) {
                TextButton(
                    onClick = onExpandOrCollapseAll,
                    modifier = Modifier.testTag("expand_collapse_all_button")
                ) {
                    Icon(
                        imageVector = if (allExpanded) Icons.Rounded.UnfoldLess else Icons.Rounded.UnfoldMore,
                        contentDescription = null,
                        tint = EmeraldBright,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(
                            if (allExpanded) R.string.collapse_all else R.string.expand_all
                        ),
                        style = MaterialTheme.typography.labelLarge,
                        color = EmeraldBright
                    )
                }
            }
        }

        // Line 2: Sort Toggle Button + Milestone Filter Pills
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Sort Toggle Button
            Surface(
                onClick = onSortToggle,
                modifier = Modifier.testTag("sort_toggle_button"),
                shape = RoundedCornerShape(10.dp),
                color = ZincSurface,
                border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SwapVert,
                        contentDescription = null,
                        tint = EmeraldBright,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = selectedSort.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = EmeraldBright
                    )
                }
            }

            // Milestone Filter Pills Row
            LazyRow(
                modifier = Modifier
                    .weight(1f)
                    .testTag("milestone_pills_row"),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                items(MilestoneFilter.entries, key = { it.name }) { milestone ->
                    val isSelected = milestone == selectedMilestone
                    FilterChip(
                        selected = isSelected,
                        onClick = { onMilestoneSelected(milestone) },
                        modifier = Modifier.testTag("milestone_chip_${milestone.name.lowercase()}"),
                        label = {
                            Text(
                                text = milestone.label,
                                style = MaterialTheme.typography.labelSmall
                            )
                        },
                        shape = RoundedCornerShape(8.dp),
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) EmeraldPrimary else ZincBorder
                        ),
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = ZincSurface,
                            labelColor = TextSecondary,
                            selectedContainerColor = EmeraldSurface,
                            selectedLabelColor = EmeraldBright
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyFilterState(onResetFilters: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("empty_state_card"),
        shape = MaterialTheme.shapes.medium,
        color = ZincSurface,
        border = BorderStroke(1.dp, ZincBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.FilterListOff,
                contentDescription = null,
                tint = TextMuted,
                modifier = Modifier.size(36.dp)
            )
            Text(
                text = stringResource(R.string.empty_title),
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
            Text(
                text = stringResource(R.string.empty_subtitle),
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Button(
                onClick = onResetFilters,
                colors = ButtonDefaults.buttonColors(
                    containerColor = EmeraldPrimary,
                    contentColor = ObsidianBackground
                ),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.testTag("reset_filters_button")
            ) {
                Text(
                    text = stringResource(R.string.reset_filters),
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}
