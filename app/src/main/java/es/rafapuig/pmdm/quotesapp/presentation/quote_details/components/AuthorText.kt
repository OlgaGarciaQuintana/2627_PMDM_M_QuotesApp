package es.rafapuig.pmdm.quotesapp.presentation.quote_details.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewLightDark
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun AuthorText(
    authorText: String,
    modifier: Modifier = Modifier
) {
    Text(
        modifier = modifier.wrapContentSize(
            align = Alignment.CenterEnd
        ),
        text = authorText,
        style = MaterialTheme.typography.headlineMedium,
        color = MaterialTheme.colorScheme.primary
    )

}

@PreviewLightDark
@Preview
@Composable
private fun AuthorTextPreview() {
    QuotesAppTheme(dynamicColor = false) {
        Surface {
            AuthorText("Rafa Puig", modifier = Modifier.fillMaxWidth())
        }
    }
}