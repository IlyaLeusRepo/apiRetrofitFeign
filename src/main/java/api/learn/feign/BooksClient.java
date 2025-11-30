package api.learn.feign;

import api.learn.dto.AllBooksDto;
import api.learn.dto.BookDto;
import feign.*;

public interface BooksClient {

    @Headers({"Accept: application/json"})
    @RequestLine("GET /BookStore/v1/Books")
    AllBooksDto getAllBooks();

    @Headers({"Accept: application/json"})
    @RequestLine("GET /BookStore/v1/Book?ISBN={ISBN}")
    BookDto getBook(@Param("ISBN") String isbn);
}
