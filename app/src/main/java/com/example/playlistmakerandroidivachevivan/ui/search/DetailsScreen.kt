package com.example.playlistmakerandroidivachevivan.ui.search

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.playlistmakerandroidivachevivan.R
import com.example.playlistmakerandroidivachevivan.domain.model.Track

@Composable
fun DetailsScreen(track: Track, onBackClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().safeDrawingPadding()
            .padding(horizontal = dimensionResource(R.dimen.search_content_padding)),
        verticalAlignment = Alignment.Top,
    ) {
        IconButton(onClick = onBackClick) {
            Icon(painterResource(R.drawable.ic_arrow_back), stringResource(R.string.go_back))
        }
        Text(track.trackName, modifier = Modifier.align(Alignment.CenterVertically))
    }
}
