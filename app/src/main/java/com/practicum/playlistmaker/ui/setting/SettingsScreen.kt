package com.practicum.playlistmaker.ui.setting

import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.practicum.playlistmaker.R
import com.practicum.playlistmaker.ui.search.ScreenToolbar

@Composable
fun SettingsScreen(
    onBackClick: () -> Unit,
    onShareClick: (message: String, chooserTitle: String) -> Unit,
    onSupportClick: (email: String, subject: String, body: String) -> Unit,
    onAgreementClick: (url: String) -> Unit
) {
    val shareMessage = stringResource(R.string.share_app_message)
    val shareTitle = stringResource(R.string.share_app_chooser_title)
    val recipientEmail = stringResource(R.string.student_email)
    val emailSubject = stringResource(R.string.support_email_subject)
    val emailBody = stringResource(R.string.support_email_body)
    val agreementUrl = stringResource(R.string.user_agreement_url)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(modifier = Modifier.statusBarsPadding()) {
            ScreenToolbar(
                title = stringResource(R.string.title_settings),
                onBackClick = onBackClick
            )

            ThemeSettingRow()
            SettingsActionRow(
                text = stringResource(R.string.settings_share_app),
                trailingIconId = R.drawable.ic_share,
                onClick = { onShareClick(shareMessage, shareTitle) }
            )
            SettingsActionRow(
                text = stringResource(R.string.settings_contact_support),
                trailingIconId = R.drawable.ic_support,
                onClick = { onSupportClick(recipientEmail, emailSubject, emailBody) }
            )
            SettingsActionRow(
                text = stringResource(R.string.settings_user_agreement),
                trailingIconId = R.drawable.ic_chevron_right,
                onClick = { onAgreementClick(agreementUrl) }
            )
        }
    }
}

@Composable
private fun ThemeSettingRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(start = 16.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.settings_theme),
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )
        Switch(
            checked = isSystemInDarkTheme(),
            onCheckedChange = {}
        )
    }
}

@Composable
private fun SettingsActionRow(
    text: String,
    onClick: () -> Unit,
    trailingIconId: Int? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onBackground,
            fontSize = 16.sp,
            modifier = Modifier.weight(1f)
        )

        if (trailingIconId != null) {
            Icon(
                painter = painterResource(trailingIconId),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}
