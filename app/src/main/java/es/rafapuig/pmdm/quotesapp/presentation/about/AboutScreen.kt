package es.rafapuig.pmdm.quotesapp.presentation.about

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.presentation.components.TopAppBarWithBackNavigationButton
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun AboutScreen(
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {}
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = stringResource(R.string.about),
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically),
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            Image(
                painter = painterResource(R.drawable.googlelogo_color_272x92dp),
                contentDescription = null
            )
            Text(stringResource(R.string.about_app))
            Text(stringResource(R.string.app_version, "1.0"))
            Text(stringResource(R.string.developed_by, "Rafa Puig"))
        }
    }
}


@Preview(showSystemUi = true, locale = "es")
@Composable
private fun AboutScreenPreview() {
    QuotesAppTheme(darkTheme = true) {
        AboutScreen()
    }
}