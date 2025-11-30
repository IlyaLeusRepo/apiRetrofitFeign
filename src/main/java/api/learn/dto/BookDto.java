package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class BookDto {

    @JsonProperty("isbn")
    private String isbn;
}
