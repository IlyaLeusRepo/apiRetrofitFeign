package api.learn.retrofit.without_calladapter;

import api.learn.dto.MessageDto;
import api.learn.dto.UserViewDto;
import api.learn.retrofit.converters.SpecificEndpointsConverterFactory;
import api.learn.utils.Jackson;
import api.learn.utils.SocketHelper;
import lombok.SneakyThrows;
import okhttp3.OkHttpClient;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.time.Duration;

public class RetrofitTests {
    private static final String EXPECTED_ERROR_MESSAGE = "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.";
    private static AccountClient accountClient;

    @BeforeAll
    public static void beforeAll() {
        Proxy proxy = new Proxy(Proxy.Type.HTTP, new InetSocketAddress("usrproxysol.imb.ru", 8082));

        OkHttpClient.Builder okHttpClientBuilder = new OkHttpClient
                .Builder()
                .proxy(proxy)
//                Установка таймаутов
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofSeconds(30))
//                Заставляет клиент доверять всем SSL сертификатам
                .sslSocketFactory(SocketHelper.getTrustAllCrtSocketFactory(), SocketHelper.getTrustAllCrtManager());
        Retrofit.Builder retrofitClientBuilder =  new Retrofit.Builder()
                .client(okHttpClientBuilder.build())
                .addConverterFactory(SpecificEndpointsConverterFactory.create())
//                Добавляет конвертер, десериализующий тело ответа используя Jackson библиотеку
                .addConverterFactory(JacksonConverterFactory.create(Jackson.getJsonMapper()))
                .baseUrl("https://demoqa.com/");

        accountClient = retrofitClientBuilder
                .build()
                .create(AccountClient.class);
    }

    @Test
    @SneakyThrows
    public void registrationTest() {
        UserViewDto userViewDto = generateUser();
        var testResponse = accountClient.postAccountUser(userViewDto).execute();
        Assertions.assertEquals(201, testResponse.code());
        Assertions.assertEquals(userViewDto.getUserName(), testResponse.body().getUsername());
    }

    @Test
    @SneakyThrows
    public void registrationNegativeTest() {
        UserViewDto userViewDto = generateUser().setPassword("1");
        var testResponse = accountClient.postAccountUser(userViewDto).execute();
        Assertions.assertEquals(400, testResponse.code());
        MessageDto errorMessage = Jackson.readJson(testResponse.errorBody().string(), MessageDto.class);
        Assertions.assertEquals(EXPECTED_ERROR_MESSAGE, errorMessage.getMessage());
    }

    @Test
    @SneakyThrows
    public void isAuthorizedTest() {
        UserViewDto userViewDto = generateUser();
        var registrationResponse = accountClient.postAccountUser(userViewDto).execute();

        var testResponse = accountClient.postAccountAuthorized(userViewDto).execute();
        Assertions.assertEquals("false", testResponse.body());
    }

    private static UserViewDto generateUser() {
        return new UserViewDto()
                .setUserName(RandomStringUtils.randomAlphanumeric(6))
                .setPassword(RandomStringUtils.randomAlphanumeric(10) + "aA!");

    }
}
