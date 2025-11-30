package api.learn.retrofit.with_calladapter;

import api.learn.dto.*;
import api.learn.retrofit.converters.SpecificEndpointsConverterFactory;
import api.learn.retrofit.converters.TestCallAdapterFactory;
import api.learn.retrofit.converters.TestDtoConverterFactory;
import api.learn.utils.SocketHelper;
import okhttp3.OkHttpClient;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.*;
import retrofit2.Retrofit;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class RetrofitTests {

    private static AccountClient accountClient;
    private static BookStoreClient bookClient;

    @BeforeAll
    public static void beforeAll() {

        OkHttpClient.Builder okHttp = new OkHttpClient.Builder()
                .connectTimeout(Duration.ofSeconds(30))
                .readTimeout(Duration.ofSeconds(30))
                .sslSocketFactory(SocketHelper.getTrustAllCrtSocketFactory(),
                        SocketHelper.getTrustAllCrtManager());

        Retrofit retrofit = new Retrofit.Builder()
                .client(okHttp.build())
                .addCallAdapterFactory(TestCallAdapterFactory.create())
                .addConverterFactory(SpecificEndpointsConverterFactory.create())
                .addConverterFactory(TestDtoConverterFactory.create())
                .baseUrl("https://demoqa.com/")
                .build();

        accountClient = retrofit.create(AccountClient.class);
        bookClient = retrofit.create(BookStoreClient.class);
    }

    private static String strongPassword() {
        return "Aa1!" + RandomStringUtils.randomAlphanumeric(8);
    }

    private static UserViewDto generateUser() {
        return new UserViewDto()
                .setUserName(RandomStringUtils.randomAlphanumeric(8))
                .setPassword(strongPassword());
    }

    @Test
    public void registrationTest() {
        UserViewDto user = generateUser();

        var resp = accountClient.postAccountUser(user);

        assertEquals(201, resp.getCode());
        assertEquals(user.getUserName(), resp.body().getUserName());
    }

    @Test
    public void registrationNegativeTest() {
        UserViewDto user = generateUser().setPassword("1");

        var resp = accountClient.postAccountUser(user);

        assertEquals(400, resp.getCode());
        assertNotNull(resp.error().getMessage());
    }

    @Test
    public void isAuthorizedTest() {
        UserViewDto user = generateUser();
        accountClient.postAccountUser(user);

        var resp = accountClient.postAccountAuthorized(user);

        assertEquals("false", resp.body());
    }

    @Test
    public void generateToken_success() {
        UserViewDto user = generateUser();
        accountClient.postAccountUser(user);

        var tokenResp = accountClient.postGenerateToken(user);

        assertEquals(200, tokenResp.getCode());
        assertNotNull(tokenResp.body().getToken());
    }

    @Test
    public void getBooks_success() {
        var resp = bookClient.getBooks();

        assertEquals(200, resp.getCode());
        assertNotNull(resp.body());
        Assertions.assertFalse(resp.body().getBooks().isEmpty());
    }

    @Test
    public void createUser_success() {
        UserViewDto user = new UserViewDto()
                .setUserName(RandomStringUtils.randomAlphanumeric(8))
                .setPassword("Aa1!" + RandomStringUtils.randomAlphanumeric(8));

        TestResponse<CreateUserResultDto, MessageDto> resp =
                accountClient.postAccountUser(user);

        assertEquals(201, resp.getCode(), "Должен быть 201 Created");

        var body = resp.body();
        assertNotNull(body, "Body не должно быть null");
        assertNotNull(body.getUserId(), "UserID должен быть заполнен");
        assertEquals(user.getUserName(), body.getUserName(), "username должен совпадать");

        System.out.println("Created userId = " + body.getUserId());
    }

}
