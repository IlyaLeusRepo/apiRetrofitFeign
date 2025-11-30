package api.learn.retrofit.with_calladapter;

import api.learn.dto.CreateUserResultDto;
import api.learn.dto.MessageDto;
import api.learn.dto.UserViewDto;
import retrofit2.http.*;

public interface AccountClient {

    @POST("/Account/v1/User")
    @Headers({"Content-Type: application/json"})
    TestResponse<CreateUserResultDto, MessageDto> postAccountUser(@Body UserViewDto userView);

    @POST("/Account/v1/Authorized")
    @Headers({"Content-Type: application/json"})
    TestResponse<String, MessageDto> postAccountAuthorized(@Body UserViewDto userView);

    @POST("/Account/v1/GenerateToken")
    @Headers({"Content-Type: application/json"})
    TestResponse<api.learn.dto.TokenDto, MessageDto> postGenerateToken(@Body UserViewDto credentials);

}
