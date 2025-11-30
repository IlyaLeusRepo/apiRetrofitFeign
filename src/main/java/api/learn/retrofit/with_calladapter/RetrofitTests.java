package api.learn.retrofit.with_calladapter;

import api.learn.dto.UserViewDto;
import api.learn.retrofit.converters.SpecificEndpointsConverterFactory;
import api.learn.retrofit.converters.TestCallAdapterFactory;
import api.learn.retrofit.converters.TestDtoConverterFactory;
import api.learn.utils.SocketHelper;
import okhttp3.OkHttpClient;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import retrofit2.Retrofit;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.time.Duration;

import static io.restassured.RestAssured.proxy;

public class RetrofitTests {
    private static final String EXPECTED_ERROR_MESSAGE = "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.";
    private static AccountClient accountClient;

    @BeforeAll
    public static void beforeAll() {
//        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("usrproxysol.imb.ru", 8082));

        OkHttpClient.Builder okHttpClientBuilder = new OkHttpClient
                .Builder()
//                .proxy(proxy)
//                Установка таймаутов
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofSeconds(30))
//                Заставляет клиент доверять всем SSL сертификатам
                .sslSocketFactory(SocketHelper.getTrustAllCrtSocketFactory(), SocketHelper.getTrustAllCrtManager());
        Retrofit.Builder retrofitClientBuilder =  new Retrofit.Builder()
                .client(okHttpClientBuilder.build())
//                Меняет возвращаемый тип в создаваемых Retrofit клиентах на TestResponse<R, E>
                .addCallAdapterFactory(TestCallAdapterFactory.create())
                .addConverterFactory(SpecificEndpointsConverterFactory.create())
                .addConverterFactory(TestDtoConverterFactory.create())
                .baseUrl("https://demoqa.com/");

        accountClient = retrofitClientBuilder
                .build()
                .create(AccountClient.class);
    }

    @Test
    public void registrationTest() {
        UserViewDto userViewDto = generateUser();
        var testResponse = accountClient.postAccountUser(userViewDto);
        Assertions.assertEquals(201, testResponse.getCode());
        Assertions.assertEquals(userViewDto.getUserName(), testResponse.body().getUsername());
    }

    @Test
    public void registrationNegativeTest() {
        UserViewDto userViewDto = generateUser().setPassword("1");
        var testResponse = accountClient.postAccountUser(userViewDto);
        Assertions.assertEquals(400, testResponse.getCode());
        Assertions.assertEquals(EXPECTED_ERROR_MESSAGE, testResponse.error().getMessage());
    }

    @Test
    public void isAuthorizedTest() {
        UserViewDto userViewDto = generateUser();
        accountClient.postAccountUser(userViewDto);

        var testResponse = accountClient.postAccountAuthorized(userViewDto);
        Assertions.assertEquals("false", testResponse.body());
    }

    private static UserViewDto generateUser() {
        return new UserViewDto()
                .setUserName(RandomStringUtils.randomAlphanumeric(7))
                .setPassword(RandomStringUtils.randomAlphanumeric(10) + "AaA!");

    }
}
