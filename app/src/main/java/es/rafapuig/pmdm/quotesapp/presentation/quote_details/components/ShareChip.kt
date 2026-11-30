package es.rafapuig.pmdm.quotesapp.presentation.quote_details.components

import androidx.compose.material3.Icon
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun ShareChip(
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {}
    ) {
    val labelText = stringResource(R.string.share)
    SuggestionChip(
        modifier = modifier,
        onClick = onClick,
        label = { Text(labelText) },
        icon = {
            Icon(
                painter = painterResource(R.drawable.share_24),
                contentDescription =labelText
            )
        }
    )

}

@PreviewLightDark
@Preview(locale = "es")
@Composable
private fun ShareChipPreview() {
    QuotesAppTheme {
        Surface {
            ShareChip {  }
        }
    }
}