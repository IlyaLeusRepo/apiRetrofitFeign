package api.learn.restassured;

import api.learn.dto.CreateUserResultDto;
import api.learn.dto.UserViewDto;
import api.learn.utils.Jackson;
import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import org.apache.commons.lang3.RandomStringUtils;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

public class RestAssuredTests {

//    @BeforeAll
//    public static void configure() {
//        RestAssured.useRelaxedHTTPSValidation();
//        RestAssured.proxy("usrproxysol.imb.ru", 8082);
//    }

    /**
     * Получение книг пользователя (негативный тест)
     */
    @Test
    public void getUserBooksTest() {
        RestAssured
//                Установка параметров
                .given()
                    .baseUri("https://demoqa.com/")
                    .pathParam("UUID", "someUUID")
                .when()
//                Выполнение GET запроса
                    .get("/Account/v1/User/{UUID}")
                .then()
//                Выполнение проверок
                    .statusCode(401)
                    .body("code", equalTo("1200"))
                    .body("message", equalTo("User not authorized!"));
    }

    /**
     * Создание пользователя
     */
    @Test
    public void registrationTest() {
        UserViewDto userViewDto = generateUser();
        String serializedUser = Jackson.writeJson(userViewDto);

        Response response = RestAssured
                .given()
                .baseUri("https://demoqa.com/")
                .body(serializedUser)
//                Rest Assured не проставляет автоматически заголовки, их нужно указывать вручную
                .header(new Header("Content-Type", "application/json"))
                .when()
                .post("/Account/v1/User");
//        Сериализованное тело ответа
        String responseBody = response.print();
        CreateUserResultDto createUserResultDto = Jackson.readJson(responseBody, CreateUserResultDto.class);
        response
                .then()
                .statusCode(201)
                .body("username", equalTo(userViewDto.getUserName()));
    }

    private UserViewDto generateUser() {
        return new UserViewDto()
                .setUserName(RandomStringUtils.randomAlphanumeric(6))
                .setPassword(RandomStringUtils.randomAlphanumeric(10) + "aA!");

    }
}
