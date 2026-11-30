package es.rafapuig.pmdm.quotesapp.presentation.components

import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import es.rafapuig.pmdm.quotesapp.R
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun BackButtonIcon(
    modifier: Modifier = Modifier,
    onClick : () -> Unit = {}
) {
    IconButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            painter = painterResource(R.drawable.arrow_back_24),
            contentDescription = null
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun BackButtonIconPreview() {
    QuotesAppTheme(darkTheme = false) {
        Surface {
            BackButtonIcon()
        }
    }
}