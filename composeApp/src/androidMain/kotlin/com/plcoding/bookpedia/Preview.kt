package com.plcoding.bookpedia

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.plcoding.bookpedia.book.domain.Book
import com.plcoding.bookpedia.book.presentation.book_list.BookListScreen
import com.plcoding.bookpedia.book.presentation.book_list.BookListState
import com.plcoding.bookpedia.book.presentation.book_list.components.BookSearchBar

@Preview(
    showBackground = true
)
@Composable
fun BookSearchBarPreview(modifier: Modifier = Modifier) {
    MaterialTheme {
        BookSearchBar(
            searchQuery = "",
            onSearchQueryChange = {},
            onImeAction = {},
            modifier = Modifier
                .fillMaxWidth()
        )
    }
}


private val books = (1..100).map {
    Book(
        id = it.toString(),
        title = "Book $it",
        imageUrl = "https://testsd.com",
        authors = listOf("Ney Thu Aung"),
        description = "This is a book",
        languages = listOf("English"),
        firstPublishYear = "2020",
        averageRating = 4.5,
        ratingCount = 5,
        numPages = 100,
        numEditions = 10
    )
}

@Preview(
    showBackground = true
)
@Composable
private fun BookListScreenPreview() {
    BookListScreen(
        state = BookListState(
            searchResults = books
        ),
        onAction = {}
    )
}