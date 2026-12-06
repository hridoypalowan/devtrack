package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.toArgb
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.CourseRepository
import com.example.data.ProgressDataStore
import com.example.ui.screens.DevTrackScreen
import com.example.ui.theme.DevTrackTheme
import com.example.ui.theme.ObsidianBackground
import com.example.viewmodel.DevTrackViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val darkScrim = ObsidianBackground.toArgb()
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(darkScrim),
            navigationBarStyle = SystemBarStyle.dark(darkScrim)
        )

        val repository = CourseRepository(
            progressDataStore = ProgressDataStore(applicationContext)
        )

        setContent {
            DevTrackTheme {
                val viewModel: DevTrackViewModel = viewModel(
                    factory = DevTrackViewModel.Factory(repository)
                )
                val uiState by viewModel.uiState.collectAsStateWithLifecycle()

                DevTrackScreen(
                    uiState = uiState,
                    onSearchQueryChange = viewModel::onSearchQueryChange,
                    onClearSearch = viewModel::clearSearch,
                    onFilterSelected = viewModel::onFilterSelected,
                    onSortToggle = viewModel::onSortToggle,
                    onMilestoneSelected = viewModel::onMilestoneSelected,
                    onResetFilters = viewModel::resetFilters,
                    onToggleModuleExpanded = viewModel::toggleModuleExpanded,
                    onExpandOrCollapseAll = viewModel::expandOrCollapseAll,
                    onToggleVideoCompleted = viewModel::toggleVideoCompleted,
                    onToggleModuleCompleteAll = viewModel::toggleModuleCompleteAll,
                    onOpenNoteDialog = viewModel::openNoteDialog,
                    onDismissNoteDialog = viewModel::dismissNoteDialog,
                    onSaveNote = viewModel::saveNote,
                    onJumpToNextPriority1 = viewModel::prepareJumpToNextPriority1
                )
            }
        }
    }
}
