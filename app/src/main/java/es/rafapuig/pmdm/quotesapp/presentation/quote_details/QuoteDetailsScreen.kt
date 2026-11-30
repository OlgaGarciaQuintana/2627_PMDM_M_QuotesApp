package es.rafapuig.pmdm.quotesapp.presentation.quote_details

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import es.rafapuig.pmdm.quotesapp.domain.model.Quote
import es.rafapuig.pmdm.quotesapp.presentation.components.TopAppBarWithBackNavigationButton
import es.rafapuig.pmdm.quotesapp.presentation.preview.QuoteParameterProvider
import es.rafapuig.pmdm.quotesapp.presentation.quote_details.components.QuoteText
import es.rafapuig.pmdm.quotesapp.ui.theme.QuotesAppTheme

@Composable
fun QuoteDetailsScreen(
    quote: Quote?,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBarWithBackNavigationButton(
                title = "Cita de ${quote?.author}"
            )
        }
    ) { innerPadding ->
        QuoteText(
            quoteText = quote?.text ?: "",
            modifier = Modifier
            .padding(innerPadding)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun QuoteDetailsScreenPreview(
    @PreviewParameter(
        QuoteParameterProvider::class,
        3
    )
    quote: Quote
) {
    QuotesAppTheme(darkTheme = true) {
        QuoteDetailsScreen(quote = quote)
    }

}