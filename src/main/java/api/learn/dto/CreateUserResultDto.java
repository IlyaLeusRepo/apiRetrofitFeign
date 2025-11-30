package api.learn.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class CreateUserResultDto {

    @JsonProperty("userID")
    private String userId;

    @JsonProperty("username")
    private String userName;
}



