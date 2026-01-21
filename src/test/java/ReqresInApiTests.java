import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.*;

public class ReqresInApiTests extends AuthTest{

    @Test
    @DisplayName("GET-запрос - Проверка на вывод всего списка пользователей")
    void getListUsers() {
        given()
                .queryParam("page", "2")
                .when()
                .get("/users")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)
                .body("data", hasSize(greaterThan(0)));

    }

    @Test
    @DisplayName("GET-запрос - Проверка запроса юзера по конкретному id")
    void getInfoUserById() {
        get("/users/1")
                .then()
                .statusCode(200)
                .body("data.id", equalTo(1))
                .body("data.email", equalTo("george.bluth@reqres.in"));

    }


    @Test
    @DisplayName("POST-запрос - Регистрация нового пользователя")
    void registerNewUser() {
        String testData = "{\"name\": \"Anker\",\"job\": \"worker\"}";

        given()
                .body(testData)
                .contentType(JSON)
                .when()
                .post("/users")
                .then()
                .statusCode(201)
                .body("name", equalTo("Anker"))
                .body("job", equalTo("worker"));
    }

    @Test
    @DisplayName("PUT-запрос - Изменение данных у юзера")
    void changeInfoUser() {
        String testData = "{\"name\": \"Anker Wood\",\"job\": \"IT-worker\"}";

        given()
                .body(testData)
                .contentType(JSON)
                .when()
                .put("/users/333")
                .then()
                .statusCode(200)
                .body("name", equalTo("Anker Wood"))
                .body("job", equalTo("IT-worker"));
    }

    @Test
    @DisplayName("DELETE-запрос - Удаление юзера по id")
    void deleteUser() {
                delete("/users/2")
                .then()
                .statusCode(204);
    }







}
