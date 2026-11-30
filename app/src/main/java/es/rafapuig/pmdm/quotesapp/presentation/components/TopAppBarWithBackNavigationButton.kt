package es.rafapuig.pmdm.quotesapp.presentation.components

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarWithBackNavigationButton(
    title: String,
    modifier: Modifier = Modifier,
    onBack: () -> Unit = {}
) {
    TopAppBar(
        modifier = modifier,
        navigationIcon = { BackButtonIcon(onClick = onBack) },
        title = { Text(title) }
    )

}

@Preview(showBackground = true)
@Composable
private fun TopAppBarWithBackNavigationButtonPreview() {
    QuotesAppTheme(darkTheme = true) {
        TopAppBarWithBackNavigationButton(
            title = stringResource(R.string.about)
        )
    }
}

