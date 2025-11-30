package api.learn.feign;

import api.learn.dto.AllBooksDto;
import api.learn.dto.BookDto;
import api.learn.utils.SocketHelper;
import feign.Client;
import feign.Feign;
import feign.Request;
import feign.form.FormEncoder;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.concurrent.TimeUnit;

public class FeignTests {
    private static BooksClient booksClient;

    @BeforeAll
    public static void beforeAll() {
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("usrproxysol.imb.ru", 8082));

//        Создание HTTP клиента
        Client client = new Client.Proxied(SocketHelper.getTrustAllCrtSocketFactory(), (hostname, session) -> true, proxy);
//        Конфигурация таймаутов
        var feignOptions = new Request.Options(30, TimeUnit.SECONDS, 30, TimeUnit.SECONDS, true);
//        Создание билдера клиентов
        var clientBuilder = new Feign.Builder()
                .client(client)
                .options(feignOptions)
//                Добавление обработчика тела запроса
                .encoder(new FormEncoder(new JacksonEncoder()))
//                Добавление обработчика тела ответа
                .decoder(new JacksonDecoder());
//        Создание Feign клиента
        booksClient = clientBuilder.target(BooksClient.class, "https://demoqa.com/");
    }

    @Test
    public void booksTest() {
        AllBooksDto allBooks = booksClient.getAllBooks();
        Assertions.assertTrue(allBooks.getBooks().size() > 0);
    }

    @Test
    public void bookTest() {
        AllBooksDto allBooks = booksClient.getAllBooks();
        String isbn = allBooks.getBooks().get(0).getIsbn();
        BookDto book = booksClient.getBook(isbn);
        Assertions.assertEquals(isbn, book.getIsbn());
    }

    @Test
    public void invalidBookTest() {
        Assertions.assertThrows(Throwable.class, () -> booksClient.getBook("invald"));
    }
}
