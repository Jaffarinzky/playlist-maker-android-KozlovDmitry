package com.practicum.playlistmaker

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.ui.theme.Blue
import com.practicum.playlistmaker.ui.theme.PlaylistMakerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PlaylistMakerTheme {
                MainScreen(
                    onSearchClick = { showButtonToast(R.string.button_search) },
                    onPlaylistsClick = { showButtonToast(R.string.button_playlists) },
                    onFavoritesClick = { showButtonToast(R.string.button_favorites) },
                    onSettingsClick = { showButtonToast(R.string.button_settings) }
                )
            }
        }
    }

    private fun showButtonToast(buttonNameRes: Int) {
        val buttonName = getString(buttonNameRes)
        Toast.makeText(
            this,
            getString(R.string.button_pressed, buttonName),
            Toast.LENGTH_SHORT
        ).show()
    }
}

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onPlaylistsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = androidx.compose.material3.MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp),
                color = Blue
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.CenterStart
                ) {
                    Text(
                        text = stringResource(R.string.main_title),
                        color = Color.White,
                        fontSize = 18.sp,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                }
            }

            Column(modifier = Modifier.padding(top = 4.dp)) {
                MainMenuItem(
                    text = stringResource(R.string.button_search),
                    iconId = R.drawable.ic_search,
                    onClick = onSearchClick
                )
                MainMenuItem(
                    text = stringResource(R.string.button_playlists),
                    iconId = R.drawable.ic_playlists,
                    onClick = onPlaylistsClick
                )
                MainMenuItem(
                    text = stringResource(R.string.button_favorites),
                    iconId = R.drawable.ic_favorites,
                    onClick = onFavoritesClick
                )
                MainMenuItem(
                    text = stringResource(R.string.button_settings),
                    iconId = R.drawable.ic_settings,
                    onClick = onSettingsClick
                )
            }
        }
    }
}

@Composable
private fun MainMenuItem(
    text: String,
    iconId: Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(44.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconId),
            contentDescription = null,
            tint = androidx.compose.material3.MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            color = androidx.compose.material3.MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp)
        )
        Icon(
            painter = painterResource(R.drawable.ic_chevron_right),
            contentDescription = null,
            tint = Color(0xFFB3B3B8),
            modifier = Modifier.size(24.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    PlaylistMakerTheme {
        MainScreen(
            onSearchClick = {},
            onPlaylistsClick = {},
            onFavoritesClick = {},
            onSettingsClick = {}
        )
    }
}
