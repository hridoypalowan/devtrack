package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.StickyNote2
import androidx.compose.material.icons.outlined.StickyNote2
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CourseModule
import com.example.model.CourseVideo
import com.example.model.Priority
import com.example.ui.theme.EmeraldBright
import com.example.ui.theme.EmeraldDim
import com.example.ui.theme.EmeraldPrimary
import com.example.ui.theme.EmeraldSurface
import com.example.ui.theme.NoteAccent
import com.example.ui.theme.NoteContainer
import com.example.ui.theme.ObsidianBackground
import com.example.ui.theme.Priority1Accent
import com.example.ui.theme.Priority1Container
import com.example.ui.theme.Priority2Accent
import com.example.ui.theme.Priority2Container
import com.example.ui.theme.Priority3Accent
import com.example.ui.theme.Priority3Container
import com.example.ui.theme.Priority4Accent
import com.example.ui.theme.Priority4Container
import com.example.ui.theme.Priority5Accent
import com.example.ui.theme.Priority5Container
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.ZincBorder
import com.example.ui.theme.ZincBorderSubtle
import com.example.ui.theme.ZincSurface
import com.example.ui.theme.ZincSurfaceElevated

@Composable
fun ModuleCard(
    module: CourseModule,
    isExpanded: Boolean,
    highlightedVideoId: String?,
    onToggleExpand: () -> Unit,
    onToggleCompleteAll: () -> Unit,
    onToggleVideo: (String) -> Unit,
    onOpenNote: (CourseVideo) -> Unit,
    modifier: Modifier = Modifier
) {
    val borderColor by animateColorAsState(
        targetValue = if (module.isAllCompleted) EmeraldPrimary.copy(alpha = 0.45f) else ZincBorder,
        animationSpec = tween(220),
        label = "moduleBorderColor"
    )
    val chevronRotation by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "moduleChevronRotation"
    )
    val moduleProgress by animateFloatAsState(
        targetValue = module.progressFraction,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "moduleProgress"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("module_card_${module.id}"),
        shape = MaterialTheme.shapes.medium,
        color = ZincSurface,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Module Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(onClick = onToggleExpand)
                    .padding(start = 16.dp, top = 14.dp, bottom = 14.dp, end = 8.dp)
                    .testTag("module_header_${module.id}"),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Badges row: Milestone + Priority + Count
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        BadgePill(
                            text = module.milestoneLabel,
                            containerColor = ZincSurfaceElevated,
                            contentColor = TextSecondary,
                            borderColor = ZincBorder
                        )

                        val (pTextColor, pBgColor) = priorityColors(module.priority)
                        BadgePill(
                            text = module.priority.shortLabel,
                            containerColor = pBgColor,
                            contentColor = pTextColor,
                            borderColor = pTextColor.copy(alpha = 0.35f)
                        )

                        Text(
                            text = "${module.completedCount}/${module.totalCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (module.isAllCompleted) EmeraldBright else TextMuted,
                            modifier = Modifier.padding(start = 2.dp)
                        )
                    }

                    // Module Title
                    Text(
                        text = "${module.moduleNumberLabel}: ${module.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (module.isAllCompleted) EmeraldBright else TextPrimary
                    )

                    // Compact module progress line
                    MinimalProgressBar(
                        progress = moduleProgress,
                        trackColor = ZincSurfaceElevated,
                        fillBrush = Brush.horizontalGradient(
                            colors = listOf(EmeraldPrimary, EmeraldBright)
                        ),
                        height = 4.dp
                    )
                }

                Spacer(modifier = Modifier.width(6.dp))

                // Complete All button
                IconButton(
                    onClick = onToggleCompleteAll,
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("complete_all_${module.id}")
                ) {
                    Icon(
                        imageVector = if (module.isAllCompleted) {
                            Icons.Rounded.CheckCircle
                        } else {
                            Icons.Rounded.DoneAll
                        },
                        contentDescription = if (module.isAllCompleted) {
                            stringResource(R.string.uncomplete_all_module)
                        } else {
                            stringResource(R.string.complete_all_module)
                        },
                        tint = if (module.isAllCompleted) EmeraldPrimary else TextSecondary,
                        modifier = Modifier.size(22.dp)
                    )
                }

                // Expand / Collapse indicator
                Icon(
                    imageVector = Icons.Rounded.ExpandMore,
                    contentDescription = if (isExpanded) {
                        stringResource(R.string.collapse_module)
                    } else {
                        stringResource(R.string.expand_module)
                    },
                    tint = TextSecondary,
                    modifier = Modifier
                        .padding(end = 6.dp)
                        .size(22.dp)
                        .rotate(chevronRotation)
                )
            }

            // Expandable Video List
            AnimatedVisibility(
                visible = isExpanded,
                enter = expandVertically(animationSpec = tween(220)) + fadeIn(tween(180)),
                exit = shrinkVertically(animationSpec = tween(200)) + fadeOut(tween(150))
            ) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    HorizontalDivider(color = ZincBorderSubtle, thickness = 1.dp)
                    module.videos.forEachIndexed { index, video ->
                        VideoRow(
                            video = video,
                            isHighlighted = video.id == highlightedVideoId,
                            onToggle = { onToggleVideo(video.id) },
                            onOpenNote = { onOpenNote(video) }
                        )
                        if (index < module.videos.lastIndex) {
                            HorizontalDivider(
                                color = ZincBorderSubtle,
                                thickness = 1.dp,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun VideoRow(
    video: CourseVideo,
    isHighlighted: Boolean,
    onToggle: () -> Unit,
    onOpenNote: () -> Unit
) {
    val rowBackground by animateColorAsState(
        targetValue = when {
            isHighlighted -> EmeraldPrimary.copy(alpha = 0.14f)
            video.isCompleted -> EmeraldSurface.copy(alpha = 0.25f)
            else -> Color.Transparent
        },
        animationSpec = tween(240),
        label = "videoRowBg"
    )

    val hasNote = video.note.isNotBlank()

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(rowBackground)
            .clickable(onClick = onToggle)
            .padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 6.dp)
            .testTag("video_row_${video.id}"),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Custom Emerald Checkbox with 48dp interactive target
        Box(
            modifier = Modifier
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(10.dp))
                .clickable(onClick = onToggle)
                .padding(10.dp)
                .testTag("video_checkbox_${video.id}"),
            contentAlignment = Alignment.Center
        ) {
            val boxColor by animateColorAsState(
                targetValue = if (video.isCompleted) EmeraldPrimary else Color.Transparent,
                animationSpec = tween(160),
                label = "checkboxFill"
            )
            val boxBorder by animateColorAsState(
                targetValue = if (video.isCompleted) EmeraldPrimary else TextMuted,
                animationSpec = tween(160),
                label = "checkboxBorder"
            )

            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(boxColor)
                    .border(1.5.dp, boxBorder, RoundedCornerShape(6.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (video.isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = null,
                        tint = ObsidianBackground,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.width(4.dp))

        // Code badge + Title + Optional Note preview
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (video.isCompleted) EmeraldSurface else ZincSurfaceElevated,
                    border = BorderStroke(
                        width = 1.dp,
                        color = if (video.isCompleted) EmeraldDim else ZincBorder
                    ),
                    modifier = Modifier.padding(top = 1.dp)
                ) {
                    Text(
                        text = video.code,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (video.isCompleted) EmeraldBright else TextSecondary,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }

                Text(
                    text = video.title,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        textDecoration = if (video.isCompleted) TextDecoration.LineThrough else TextDecoration.None
                    ),
                    color = if (video.isCompleted) TextMuted else TextPrimary,
                    modifier = Modifier.weight(1f)
                )
            }

            if (hasNote) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = NoteContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, NoteAccent.copy(alpha = 0.35f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenNote)
                ) {
                    Text(
                        text = video.note,
                        style = MaterialTheme.typography.bodySmall,
                        color = NoteAccent,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                    )
                }
            }
        }

        // Add / Edit Note Button
        IconButton(
            onClick = onOpenNote,
            modifier = Modifier
                .size(48.dp)
                .testTag("video_note_button_${video.id}")
        ) {
            Icon(
                imageVector = if (hasNote) Icons.Filled.StickyNote2 else Icons.Outlined.StickyNote2,
                contentDescription = if (hasNote) {
                    stringResource(R.string.edit_note)
                } else {
                    stringResource(R.string.add_note)
                },
                tint = if (hasNote) NoteAccent else TextMuted,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}

@Composable
private fun BadgePill(
    text: String,
    containerColor: Color,
    contentColor: Color,
    borderColor: Color
) {
    Surface(
        shape = RoundedCornerShape(6.dp),
        color = containerColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.labelSmall,
            color = contentColor,
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

private fun priorityColors(priority: Priority): Pair<Color, Color> {
    return when (priority) {
        Priority.PRIORITY_1 -> Priority1Accent to Priority1Container
        Priority.PRIORITY_2 -> Priority2Accent to Priority2Container
        Priority.PRIORITY_3 -> Priority3Accent to Priority3Container
        Priority.PRIORITY_4 -> Priority4Accent to Priority4Container
        Priority.PRIORITY_5 -> Priority5Accent to Priority5Container
    }
}
