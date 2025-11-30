package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class MessageDto {

    @JsonProperty("code")
    private Integer code;
    @JsonProperty("message")
    private String message;
}
