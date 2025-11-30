package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class TokenDto {

    private String token;

    private String status;

    private String result;

    @JsonProperty("expires")
    private String expires;
}
