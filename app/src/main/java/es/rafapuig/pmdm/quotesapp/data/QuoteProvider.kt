package es.rafapuig.pmdm.quotesapp.data

import es.rafapuig.pmdm.quotesapp.domain.model.Quote

object QuoteProvider {

    val programmingQuotes = listOf(
        Quote(
            id = 1,
            text = "Hablar es barato. Muéstrame el código.",
            author = "Linus Torvals"
        ),
        Quote(
            2,
            "Los programas deben escribirse para que los" +
                    " lean las personas," +
                    " y solo incidentalmente para que los ejecuten" +
                    " las máquinas",
            "Harold Abelson"
        ),
        Quote(
            3,
            "Cualquier tonto puede escribir código" +
                    " que entienda una computadora." +
                    " Los buenos programadores escriben código" +
                    " que entienden los humanos",
            "Martin Fowler"
        )
    )
}