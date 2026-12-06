package com.example.ui.components

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.CourseVideo
import com.example.model.DashboardStats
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
import com.example.ui.theme.ZincSurfaceElevated

@Composable
fun DashboardCard(
    stats: DashboardStats,
    onContinueNextClick: () -> Unit,
    onQuickCompleteNextClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val overallTarget = if (stats.totalVideos == 0) 0f else stats.completedVideos.toFloat() / stats.totalVideos
    val overallProgress by animateFloatAsState(
        targetValue = overallTarget,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "overallProgress"
    )

    val p1Target = if (stats.priority1Total == 0) 0f else stats.priority1Completed.toFloat() / stats.priority1Total
    val p1Progress by animateFloatAsState(
        targetValue = p1Target,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "p1Progress"
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("dashboard_card"),
        shape = MaterialTheme.shapes.large,
        color = ZincSurface,
        border = BorderStroke(1.dp, ZincBorder)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                EmeraldPrimary.copy(alpha = 0.14f),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.9f, size.height * 0.1f),
                            radius = size.width * 0.65f
                        ),
                        center = Offset(size.width * 0.9f, size.height * 0.1f),
                        radius = size.width * 0.65f
                    )
                }
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Overall Progress Section
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = stringResource(R.string.dashboard_overall_title),
                        style = MaterialTheme.typography.titleSmall,
                        color = TextSecondary
                    )
                    Text(
                        text = "${stats.completedVideos} / ${stats.totalVideos} Videos Completed - ${stats.overallPercent}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (stats.overallPercent == 100) EmeraldBright else TextPrimary
                    )
                }

                MinimalProgressBar(
                    progress = overallProgress,
                    trackColor = ZincSurfaceElevated,
                    fillBrush = Brush.horizontalGradient(
                        colors = listOf(EmeraldPrimary, EmeraldBright)
                    ),
                    height = 8.dp
                )
            }

            // Priority 1 Core Engine Indicator
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = ObsidianBackground.copy(alpha = 0.72f),
                border = BorderStroke(
                    width = 1.dp,
                    color = if (stats.priority1Percent == 100) EmeraldPrimary.copy(alpha = 0.5f) else ZincBorder
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = if (stats.priority1Percent == 100) {
                                    Icons.Rounded.RocketLaunch
                                } else {
                                    Icons.Rounded.Bolt
                                },
                                contentDescription = null,
                                tint = EmeraldPrimary,
                                modifier = Modifier.size(18.dp)
                            )
                            Text(
                                text = stringResource(R.string.dashboard_priority1_title),
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = EmeraldSurface,
                            border = BorderStroke(1.dp, EmeraldDim)
                        ) {
                            Text(
                                text = "${stats.priority1Completed}/${stats.priority1Total} • ${stats.priority1Percent}%",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldBright,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    MinimalProgressBar(
                        progress = p1Progress,
                        trackColor = ZincSurfaceElevated,
                        fillBrush = Brush.horizontalGradient(
                            colors = listOf(EmeraldPrimary, EmeraldBright)
                        ),
                        height = 6.dp
                    )

                    Text(
                        text = if (stats.priority1Percent == 100) {
                            stringResource(R.string.dashboard_priority1_complete)
                        } else {
                            stringResource(R.string.dashboard_priority1_hint)
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (stats.priority1Percent == 100) EmeraldBright else TextSecondary
                    )
                }
            }

            // Continue Next Video Quick-Action Banner
            ContinueNextVideoBanner(
                nextVideo = stats.nextPriority1Video,
                onBannerClick = onContinueNextClick,
                onQuickCompleteClick = onQuickCompleteNextClick
            )
        }
    }
}

@Composable
private fun ContinueNextVideoBanner(
    nextVideo: CourseVideo?,
    onBannerClick: () -> Unit,
    onQuickCompleteClick: (String) -> Unit
) {
    if (nextVideo == null) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .testTag("continue_next_banner_complete"),
            shape = MaterialTheme.shapes.medium,
            color = EmeraldSurface,
            border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.45f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .clip(CircleShape)
                        .background(EmeraldPrimary.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RocketLaunch,
                        contentDescription = null,
                        tint = EmeraldBright,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = stringResource(R.string.all_p1_done_title),
                        style = MaterialTheme.typography.titleSmall,
                        color = EmeraldBright
                    )
                    Text(
                        text = stringResource(R.string.all_p1_done_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }
        }
        return
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .clickable(onClick = onBannerClick)
            .testTag("continue_next_banner"),
        shape = MaterialTheme.shapes.medium,
        color = EmeraldSurface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, EmeraldPrimary.copy(alpha = 0.4f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, top = 12.dp, bottom = 12.dp, end = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(EmeraldPrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    tint = ObsidianBackground,
                    modifier = Modifier.size(24.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = stringResource(R.string.continue_next_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = EmeraldBright
                    )
                    Text(
                        text = "•",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted
                    )
                    Text(
                        text = nextVideo.code,
                        style = MaterialTheme.typography.labelSmall,
                        color = EmeraldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = nextVideo.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${nextVideo.milestoneLabel} • ${nextVideo.moduleTitle}",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(4.dp))

            IconButton(
                onClick = { onQuickCompleteClick(nextVideo.id) },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = EmeraldPrimary.copy(alpha = 0.16f),
                    contentColor = EmeraldBright
                ),
                modifier = Modifier
                    .size(48.dp)
                    .testTag("continue_next_complete_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = stringResource(R.string.mark_done),
                    modifier = Modifier.size(20.dp)
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = EmeraldBright.copy(alpha = 0.8f),
                modifier = Modifier
                    .padding(end = 6.dp)
                    .size(18.dp)
            )
        }
    }
}

@Composable
fun MinimalProgressBar(
    progress: Float,
    trackColor: Color,
    fillBrush: Brush,
    height: androidx.compose.ui.unit.Dp,
    modifier: Modifier = Modifier
) {
    val clamped = progress.coerceIn(0f, 1f)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(percent = 50))
            .background(trackColor)
    ) {
        if (clamped > 0f) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(clamped)
                    .height(height)
                    .clip(RoundedCornerShape(percent = 50))
                    .background(fillBrush)
            )
        }
    }
}
