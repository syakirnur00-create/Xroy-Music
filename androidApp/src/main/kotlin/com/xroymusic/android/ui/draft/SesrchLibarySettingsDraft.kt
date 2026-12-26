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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DownloadDone
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Palette
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun XroySearchDraft(
    onPlayTrack: (XroyDraftTrack) -> Unit
) {
    var query by remember { mutableStateOf("") }
    val sampleResults = listOf(
        XroyDraftTrack("Monochrome Echo", "Xroy Studio"),
        XroyDraftTrack("Slate Horizon", "Kuro Wave"),
        XroyDraftTrack("Night Glass", "Nora Lin")
    ).filter {
        query.isBlank() ||
            it.title.contains(query, ignoreCase = true) ||
            it.artist.contains(query, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Search",
            color = Color(0xFFFFFFFF),
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(12.dp))
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = {
                Text(
                    text = "Songs, artists, albums, playlists",
                    color = Color(0xFF808080),
                    fontSize = 14.sp
                )
            },
            leadingIcon = {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = "Search",
                    tint = Color(0xFFFFFFFF)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color(0xFFFFFFFF),
                unfocusedTextColor = Color(0xFFFFFFFF),
                focusedBorderColor = Color(0xFFFFFFFF),
                unfocusedBorderColor = Color(0xFF808080),
                cursorColor = Color(0xFFFFFFFF)
            ),
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyColumn(
            contentPadding = PaddingValues(bottom = 140.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(sampleResults) { track ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color(0xFF121212),
                    border = BorderStroke(1.dp, Color(0x26FFFFFF)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onPlayTrack(track) }
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .background(Color(0xFF242424), RoundedCornerShape(10.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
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
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Play",
                            tint = Color(0xFFFFFFFF),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun XroyLibraryDraft() {
    val sections = listOf(
        Triple("Downloaded Songs", "Offline audio files", Icons.Outlined.DownloadDone),
        Triple("Liked Songs", "Saved favorite tracks", Icons.Outlined.FavoriteBorder),
        Triple("Recent Songs", "Recently played history", Icons.Outlined.History)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Library",
            color = Color(0xFFFFFFFF),
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            sections.forEach { (title, subtitle, icon) ->
                DraftMenuRow(
                    title = title,
                    subtitle = subtitle,
                    icon = icon,
                    onClick = {}
                )
            }
        }
    }
}

@Composable
fun XroySettingsDraft(
    accountModeLabel: String,
    versionLabel: String
) {
    val settingsItems = listOf(
        Triple("Account", accountModeLabel, Icons.Outlined.Person),
        Triple("Appearance", "Monochrome & Liquid Glass", Icons.Outlined.Palette),
        Triple("Playback & Audio", "Streaming & quality options", Icons.Outlined.Tune),
        Triple("About XROY MUSIC", "Version $versionLabel", Icons.Outlined.Info),
        Triple("Sign Out", "Reset current session", Icons.Outlined.Logout)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF000000))
            .padding(horizontal = 16.dp, vertical = 16.dp)
    ) {
        Text(
            text = "Settings",
            color = Color(0xFFFFFFFF),
            fontSize = 22.sp,
            fontWeight = FontWeight.SemiBold
        )
        Spacer(modifier = Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            settingsItems.forEach { (title, subtitle, icon) ->
                DraftMenuRow(
                    title = title,
                    subtitle = subtitle,
                    icon = icon,
                    onClick = {}
                )
            }
        }
    }
}

@Composable
private fun DraftMenuRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = Color(0xFF121212),
        border = BorderStroke(1.dp, Color(0x26FFFFFF)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(14.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = Color(0xFFFFFFFF),
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(14.dp))
            Column {
                Text(
                    text = title,
                    color = Color(0xFFFFFFFF),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = subtitle,
                    color = Color(0xFF808080),
                    fontSize = 12.sp
                )
            }
        }
    }
}
