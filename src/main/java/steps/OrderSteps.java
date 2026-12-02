package steps;
import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.OrderModel;
import static data.CourierData.CREATE_ORDER_API;
import static io.restassured.RestAssured.given;

public class OrderSteps {
    @Step("Создание заказа")
    public static Response orderCreate(OrderModel order) {
        return given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(order)
                .when()
                .post(CREATE_ORDER_API)
                .then()
                .extract().response();
    }

    @Step("Получение списка заказов")
    public static Response getOrderList() {
        return given()
                .when()
                .get(CREATE_ORDER_API)//одна ручка, не стал создавать отдельно
                .then()
                .extract().response();
    }
}
