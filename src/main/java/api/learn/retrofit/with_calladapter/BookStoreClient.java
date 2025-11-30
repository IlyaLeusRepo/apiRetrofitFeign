package api.learn.retrofit.with_calladapter;

import api.learn.dto.AllBooksDto;
import api.learn.dto.MessageDto;
import retrofit2.http.*;

public interface BookStoreClient {

    @GET("BookStore/v1/Books")
    TestResponse<AllBooksDto, MessageDto> getBooks();

}
