import model.PaginationResponse;
import model.RegisterUserBody;
import model.RegisterUserResponse;
import model.UserResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static specs.Specification.*;

public class ReqresInTests extends BaseTest {

    @Test
    @Tag("ApiTest")
    @DisplayName("GET-запрос - Проверка на вывод всего списка пользователей")
    void getListUsers() {
        PaginationResponse response = step("Отправить запрос", () ->
                given(getListUsersRequestSpec)
                        .when()
                        .get()
                        .then()
                        .spec(getStatus200)
                        .extract().as(PaginationResponse.class));
        step("Проверить данные в ответе", () ->
                assertEquals(2, response.getPage()));
    }

    @Test
    @Tag("ApiTest")
    @DisplayName("GET-запрос - Проверка запроса юзера по конкретному id")
    void getInfoUserById() {
        UserResponse response = step("Отправить запрос", () ->
                given(getUserByIdRequestSpec)
                        .when()
                        .get()
                        .then()
                        .spec(getStatus200)
                        .extract().as(UserResponse.class));
        step("Проверить данные в ответе", () -> {
            assertEquals("1", response.getData().getId());
            assertEquals("george.bluth@reqres.in", response.getData().getEmail());
        });

    }


    @Test
    @Tag("ApiTest")
    @DisplayName("POST-запрос - Регистрация нового пользователя")
    void registerNewUser() {
        RegisterUserBody testData = new RegisterUserBody();
        testData.setName("Anker");
        testData.setJob("worker");

        RegisterUserResponse response = step("Отправить запрос", () ->
                given(registerUserRequestSpec)
                        .body(testData)
                        .when()
                        .post()
                        .then()
                        .spec(getStatus201)
                        .extract().as(RegisterUserResponse.class));
        step("Проверить данные в ответе", () -> {
            assertEquals("Anker", response.getName());
            assertEquals("worker", response.getJob());
        });

    }

    @Test
    @Tag("ApiTest")
    @DisplayName("PUT-запрос - Изменение данных у юзера")
    void changeInfoUser() {
        RegisterUserBody testData = new RegisterUserBody();
        testData.setName("Anker Wood");
        testData.setJob("IT-worker");

        RegisterUserResponse response = step("Отправить запрос", () ->
                given(getUserByIdRequestSpec)
                        .body(testData)
                        .when()
                        .put()
                        .then()
                        .spec(getStatus200)
                        .extract().as(RegisterUserResponse.class));
        step("Проверить данные в ответе", () -> {
            assertEquals("Anker Wood", response.getName());
            assertEquals("IT-worker", response.getJob());
        });
    }

    @Test
    @Tag("ApiTest")
    @DisplayName("DELETE-запрос - Удаление юзера по id")
    void deleteUser() {
        step("Отправить запрос", () ->
                given(getUserByIdRequestSpec)
                        .delete()
                        .then()
                        .spec(getStatus204));


    }


}
