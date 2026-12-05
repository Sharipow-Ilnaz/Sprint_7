package steps;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import model.CourierLoginModel;
import model.CourierModel;
import static data.CourierData.*;
import static io.restassured.RestAssured.given;
import io.qameta.allure.Step;
import java.util.Map;
import static org.apache.http.HttpStatus.SC_OK;

public class CourierSteps {
    @Step("Создание курьера")
    public static Response createCourier (CourierModel courier){
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_CREATION_API)
                .then()
                .extract().response();
    }
    @Step("Авторизация курьера")
    public static Response loginCourier(CourierLoginModel courier) {
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_LOGIN_API)
                .then()
                .extract().response();
    }

    @Step("Удаление курьера")
    public static Response deleteCourier(int courierId) {
        return given()
                .when()
                .delete("/api/v1/courier/" + courierId)
                .then()
                .extract().response();
    }

    @Step("Авторизация курьера без поля пароля")//написал, тк думал что сервер не принимает null в пароле, из-за чего 504 ошибка
    public static Response loginCourier(Map<String, String> courier) {
        return given()
                .contentType(ContentType.JSON)
                .body(courier)
                .when()
                .post(COURIER_LOGIN_API)
                .then()
                .extract().response();
    }
    @Step("Получение ID курьера")
    public static int getCourierId(String login, String password) {
        return loginCourier(new CourierLoginModel(login, password))
                .then()
                .statusCode(SC_OK)
                .extract()
                .path("id");
    }
}
