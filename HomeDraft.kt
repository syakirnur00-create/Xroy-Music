package com.xroymusic.android.ui.draft

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class XroyDraftTrack(
    val title: String,
    val artist: String
)

@Composable
fun XroyHomeDraft(
    onOpenProfile: () -> Unit,
    onPlayTrack: (XroyDraftTrack) -> Unit
) {
    val sections = listOf(
        "Featured Tracks" to listOf(
            XroyDraftTrack("Midnight Signal", "Xroy Studio"),
            XroyDraftTrack("Glass Horizon", "Kuro Wave")
        ),
        "Playlists" to listOf(
            XroyDraftTrack("Monochrome Night", "Curated Mix"),
            XroyDraftTrack("Quiet Slate", "Focus Set")
        ),
        "Popular Songs" to listOf(
            XroyDraftTrack("Silver Echo", "Nora Lin"),
            XroyDraftTrack("Zero Gravity", "Ash & Co")
        ),
        "Trending Songs" to listOf(
            XroyDraftTrack("Neon Shadow", "Vex"),
            XroyDraftTrack("Static Pulse", "Rift")
        ),
        "Recommended Music" to listOf(
            XroyDraftTrack("Afterhours Drift", "Mina"),
            XroyDraftTrack("Cobalt Mist", "Sol")
        ),
        "Recently Played" to listOf(
            XroyDraftTrack("Late Drive", "Xroy Studio"),
            XroyDraftTrack("Soft Grain", "Kuro Wave")
        )
    )

    LazyColumn(
        contentPadding = PaddingValues(top = 16.dp, bottom = 140.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
    ) {
        item {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "X",
                        color = Color(0xFFFFFFFF),
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "XROY MUSIC",
                        color = Color(0xFFFFFFFF),
                        fontSize = 16.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Surface(
                    shape = CircleShape,
                    color = Color(0xFF141414),
                    border = BorderStroke(1.dp, Color(0xFF808080)),
                    modifier = Modifier
                        .size(38.dp)
                        .clickable { onOpenProfile() }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = "Profile",
                            tint = Color(0xFFFFFFFF),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        items(sections) { (sectionTitle, tracks) ->
            Column(modifier = Modifier.padding(bottom = 24.dp)) {
                Text(
                    text = sectionTitle,
                    color = Color(0xFFFFFFFF),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(tracks) { track ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color(0xFF121212),
                            border = BorderStroke(1.dp, Color(0x26FFFFFF)),
                            modifier = Modifier
                                .width(156.dp)
                                .clickable { onPlayTrack(track) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(132.dp)
                                        .background(Color(0xFF222222), RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.BottomEnd
                                ) {
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .padding(8.dp)
                                            .size(32.dp)
                                            .background(Color(0xFFFFFFFF), CircleShape)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PlayArrow,
                                            contentDescription = "Play",
                                            tint = Color(0xFF000000),
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = track.title,
                                    color = Color(0xFFFFFFFF),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = track.artist,
                                    color = Color(0xFF808080),
                                    fontSize = 12.sp,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
