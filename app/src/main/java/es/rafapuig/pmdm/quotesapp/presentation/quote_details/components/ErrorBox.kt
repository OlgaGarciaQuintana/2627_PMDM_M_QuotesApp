package es.rafapuig.pmdm.quotesapp.presentation.quote_details.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun ErrorBox(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Error, no se ha encontrado la cita",
            fontSize = MaterialTheme.typography.headlineSmall.fontSize,
            color = MaterialTheme.colorScheme.error
        )
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 200)
@Composable
private fun ErrorBoxPreviewLight() {
    QuotesAppTheme(darkTheme = false) {
        Surface {
            ErrorBox(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 400, heightDp = 200)
@Composable
private fun ErrorBoxPreviewDark() {
    QuotesAppTheme(darkTheme = true) {
        Surface {
            ErrorBox(
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}