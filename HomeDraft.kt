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

data class XroyDraftItem(
    val title: String,
    val artistOrSubtitle: String
)

@Composable
fun XroyHomeDraft(
    onOpenProfile: () -> Unit,
    onPlayItem: (XroyDraftItem) -> Unit
) {
    val sections = listOf(
        "Featured Tracks" to listOf(
            XroyDraftItem("Midnight Signal", "Xroy Studio"),
            XroyDraftItem("Glass Horizon", "Kuro Wave")
        ),
        "Playlists" to listOf(
            XroyDraftItem("Monochrome Night", "Curated Mix"),
            XroyDraftItem("Quiet Slate", "Focus Set")
        ),
        "Popular Songs" to listOf(
            XroyDraftItem("Silver Echo", "Nora Lin"),
            XroyDraftItem("Zero Gravity", "Ash & Co")
        ),
        "Trending Songs" to listOf(
            XroyDraftItem("Neon Shadow", "Vex"),
            XroyDraftItem("Static Pulse", "Rift")
        ),
        "Recommended Music" to listOf(
            XroyDraftItem("Afterhours Drift", "Mina"),
            XroyDraftItem("Cobalt Mist", "Sol")
        ),
        "Recently Played" to listOf(
            XroyDraftItem("Late Drive", "Xroy Studio"),
            XroyDraftItem("Soft Grain", "Kuro Wave")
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
                        Text(
                            text = "P",
                            color = Color(0xFFFFFFFF),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        items(sections) { (sectionTitle, itemsList) ->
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
                    items(itemsList) { item ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = Color(0xFF121212),
                            border = BorderStroke(1.dp, Color(0x26FFFFFF)),
                            modifier = Modifier
                                .width(156.dp)
                                .clickable { onPlayItem(item) }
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
                                        Text(
                                            text = "▶",
                                            color = Color(0xFF000000),
                                            fontSize = 11.sp
                                        )
                                    }
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = item.title,
                                    color = Color(0xFFFFFFFF),
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = item.artistOrSubtitle,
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
