package com.example.data

import com.example.model.CourseModule
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CourseRepository(
    private val progressDataStore: ProgressStorage
) {
    private val baseModules: List<CourseModule> = CourseDataSource.syllabus

    val modulesFlow: Flow<List<CourseModule>> = progressDataStore.progressFlow.map { progress ->
        baseModules.map { module ->
            module.copy(
                videos = module.videos.map { video ->
                    video.copy(
                        isCompleted = progress.completedVideoIds.contains(video.id),
                        note = progress.notesByVideoId[video.id].orEmpty()
                    )
                }
            )
        }
    }

    suspend fun toggleVideoCompleted(videoId: String) {
        progressDataStore.toggleVideoCompleted(videoId)
    }

    suspend fun setModuleCompleted(moduleId: String, completed: Boolean) {
        val videoIds = baseModules
            .firstOrNull { it.id == moduleId }
            ?.videos
            ?.map { it.id }
            ?: return
        progressDataStore.setVideosCompleted(videoIds, completed)
    }

    suspend fun saveVideoNote(videoId: String, note: String) {
        progressDataStore.saveNote(videoId, note)
    }
}
