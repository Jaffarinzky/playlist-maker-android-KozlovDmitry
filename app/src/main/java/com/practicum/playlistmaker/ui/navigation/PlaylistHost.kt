package com.practicum.playlistmaker.ui.navigation

import android.content.Intent
import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.ui.main.MainScreen
import com.practicum.playlistmaker.ui.search.SearchViewModel
import com.practicum.playlistmaker.ui.search.TrackDetailsScreen
import com.practicum.playlistmaker.ui.search.SearchScreen
import com.practicum.playlistmaker.ui.setting.SettingsScreen
import com.practicum.playlistmaker.ui.library.LibraryPlaceholderScreen

enum class PlaylistScreen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings"),
    PLAYLISTS("playlists"),
    FAVORITES("favorites")
}

@Composable
fun PlaylistHost(navController: NavHostController, searchViewModel: SearchViewModel) {
    val context = LocalContext.current

    fun navigateTo(screen: PlaylistScreen) {
        navController.navigate(screen.route)
    }

    fun navigateBack() {
        navController.popBackStack()
    }

    NavHost(
        navController = navController,
        startDestination = PlaylistScreen.MAIN.route
    ) {
        composable(PlaylistScreen.MAIN.route) {
            MainScreen(
                onSearchClick = { navigateTo(PlaylistScreen.SEARCH) },
                onPlaylistsClick = { navigateTo(PlaylistScreen.PLAYLISTS) },
                onFavoritesClick = { navigateTo(PlaylistScreen.FAVORITES) },
                onSettingsClick = { navigateTo(PlaylistScreen.SETTINGS) }
            )
        }

        composable(PlaylistScreen.SEARCH.route) {
            SearchScreen(
                searchViewModel = searchViewModel,
                navigateToDetailScreen = { navController.navigate("track_details") },
                navigateBack = ::navigateBack
            )
        }

        composable("track_details") {
            TrackDetailsScreen(
                track = searchViewModel.selectedTrack,
                onBackClick = ::navigateBack
            )
        }

        composable(PlaylistScreen.PLAYLISTS.route) {
            LibraryPlaceholderScreen(
                title = stringResource(R.string.button_playlists),
                onBackClick = ::navigateBack
            )
        }

        composable(PlaylistScreen.FAVORITES.route) {
            LibraryPlaceholderScreen(
                title = stringResource(R.string.button_favorites),
                onBackClick = ::navigateBack
            )
        }

        composable(PlaylistScreen.SETTINGS.route) {
            SettingsScreen(
                onBackClick = ::navigateBack,
                onShareClick = { message, chooserTitle ->
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_TEXT, message)
                    }
                    context.startActivity(Intent.createChooser(shareIntent, chooserTitle))
                },
                onSupportClick = { email, subject, body ->
                    val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
                        data = Uri.fromParts("mailto", email, null)
                        putExtra(Intent.EXTRA_SUBJECT, subject)
                        putExtra(Intent.EXTRA_TEXT, body)
                    }
                    context.startActivity(emailIntent)
                },
                onAgreementClick = { url ->
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            )
        }
    }
}
