package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class CreateUserResultDto {

    @JsonProperty("userID")
    private String userId;
    @JsonProperty("username")
    private String username;
}
