package api.learn.retrofit.without_calladapter;

import api.learn.dto.CreateUserResultDto;
import api.learn.dto.UserViewDto;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface AccountClient {

    @POST("/Account/v1/User")
    @Headers({"Content-Type: application/json"})
    Call<CreateUserResultDto> postAccountUser(@Body UserViewDto userView);

    @POST("/Account/v1/Authorized")
    @Headers({"Content-Type: application/json"})
    Call<String> postAccountAuthorized(@Body UserViewDto userView);
}
