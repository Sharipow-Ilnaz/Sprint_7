import io.qameta.allure.Step;
import model.CourierLoginModel;
import model.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.HashMap;
import java.util.Map;

import static data.CourierData.*;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.CourierSteps.*;
import static org.hamcrest.CoreMatchers.equalTo;

public class LoginCourierTest extends BaseApiTest{;
    private String login;
    private String password;
    private Integer courierId;
    @Step("Подготовка курьера")
    @Before
    public void setUpCourierData() {
        login = getLogin();
        password = getPassword();
    }
    @Test
    public void testLoginCourier200() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(201);
        CourierLoginModel courierLogin = new CourierLoginModel(login, password);
        courierId = loginCourier(courierLogin)
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .extract()
                .path("id");
    }
    @Step("Удаление курьера")
    @After
        public void cleanUp() {
        if (courierId != null) {
            deleteCourier(courierId)
            .then()
                    .log().all()
                    .statusCode(200);
        }
    }

            @Test
            public void testLoginCourier404UncorrectPassword() {
                CourierModel courier = new CourierModel(login, password, FIRSTNAME);
                createCourier(courier)
                        .then()
                        .statusCode(201);
                courierId = getCourierId(login, password);
                CourierLoginModel courierLogin = new CourierLoginModel(login, "lol");
                loginCourier(courierLogin)
                        .then()
                        .statusCode(404)
                        .body("message", equalTo("Учетная запись не найдена"));
            }

    @Test
    public void testLoginCourier400Login() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(201);
        courierId = getCourierId(login, password);
        CourierLoginModel courierLogin = new CourierLoginModel(null, password);
        loginCourier(courierLogin)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    public void testLoginCourier400Password() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(201);
        courierId = getCourierId(login, password);
        Map<String, String> courierLogin = new HashMap<>();
        courierLogin.put("login", login);
        loginCourier(courierLogin)
                .then()
                .statusCode(400)//тест падает с ошибкой 504, отправляется только логин, всё должно работать, тест без логина выше проходит, пробовал с null вместо пароля - 504 ошибка.
                .body("message", equalTo("Недостаточно данных для входа"));//проверил через постман, там тоже 504
    }
    @Test
    public void testLoginCourier404UserNotFound() {
        CourierLoginModel courierLogin =
                new CourierLoginModel("ляляляляяляля", "lol000");

        loginCourier(courierLogin)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    }

