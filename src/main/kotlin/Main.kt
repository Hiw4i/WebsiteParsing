package org.example

import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import org.jsoup.nodes.Element
import org.jsoup.select.Elements

fun main() {
    // не рабает
    val doc: Document = Jsoup.connect("https://mybook.ru/author/duglas-adams/avtostopom-po-galaktike-restoran-u-konca-vselennoj/citations/").get()
    val quotes: Elements = doc.select("div.sc-2aegk7-2 bzpNIu")

    // рабочий, но другой сайт
//    val doc: Document = Jsoup.connect("https://quotes.toscrape.com/").get()
//    val quotes: Elements = doc.select("span.text")

    for (quote: Element in quotes) {
        println(quote.text())
        println()
    }
}