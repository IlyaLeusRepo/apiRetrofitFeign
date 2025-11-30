package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class AllBooksDto {

    @JsonProperty("books")
    private List<BookDto> books;
}
