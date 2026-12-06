package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.PersistedProgress
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

interface ProgressStorage {
    val progressFlow: Flow<PersistedProgress>
    suspend fun toggleVideoCompleted(videoId: String)
    suspend fun setVideosCompleted(videoIds: List<String>, completed: Boolean)
    suspend fun saveNote(videoId: String, note: String)
}

private val Context.devTrackDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "devtrack_offline_progress"
)

class ProgressDataStore(private val context: Context) : ProgressStorage {

    private val gson = Gson()
    private val setType = object : TypeToken<Set<String>>() {}.type
    private val mapType = object : TypeToken<Map<String, String>>() {}.type

    companion object {
        private val KEY_COMPLETED_IDS = stringPreferencesKey("completed_video_ids_json")
        private val KEY_NOTES_MAP = stringPreferencesKey("video_notes_json")
    }

    override val progressFlow: Flow<PersistedProgress> = context.devTrackDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val completedIds = decodeCompleted(prefs[KEY_COMPLETED_IDS])
            val notesMap = decodeNotes(prefs[KEY_NOTES_MAP])

            PersistedProgress(
                completedVideoIds = completedIds,
                notesByVideoId = notesMap
            )
        }

    override suspend fun toggleVideoCompleted(videoId: String) {
        context.devTrackDataStore.edit { prefs ->
            val current = decodeCompleted(prefs[KEY_COMPLETED_IDS]).toMutableSet()
            if (current.contains(videoId)) {
                current.remove(videoId)
            } else {
                current.add(videoId)
            }
            prefs[KEY_COMPLETED_IDS] = gson.toJson(current)
        }
    }

    override suspend fun setVideosCompleted(videoIds: List<String>, completed: Boolean) {
        context.devTrackDataStore.edit { prefs ->
            val current = decodeCompleted(prefs[KEY_COMPLETED_IDS]).toMutableSet()
            if (completed) {
                current.addAll(videoIds)
            } else {
                current.removeAll(videoIds.toSet())
            }
            prefs[KEY_COMPLETED_IDS] = gson.toJson(current)
        }
    }

    override suspend fun saveNote(videoId: String, note: String) {
        context.devTrackDataStore.edit { prefs ->
            val current = decodeNotes(prefs[KEY_NOTES_MAP]).toMutableMap()
            val trimmed = note.trim()
            if (trimmed.isEmpty()) {
                current.remove(videoId)
            } else {
                current[videoId] = trimmed
            }
            prefs[KEY_NOTES_MAP] = gson.toJson(current)
        }
    }

    private fun decodeCompleted(json: String?): Set<String> {
        return runCatching {
            if (json.isNullOrBlank()) emptySet()
            else gson.fromJson<Set<String>>(json, setType) ?: emptySet()
        }.getOrDefault(emptySet())
    }

    private fun decodeNotes(json: String?): Map<String, String> {
        return runCatching {
            if (json.isNullOrBlank()) emptyMap()
            else gson.fromJson<Map<String, String>>(json, mapType) ?: emptyMap()
        }.getOrDefault(emptyMap())
    }
}
