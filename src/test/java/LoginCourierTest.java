import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import model.CourierLoginModel;
import model.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.apache.http.HttpStatus.*;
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
    @DisplayName("Проверка авторизации курьера") // имя теста
    @Description("Проверка, что при авторизации курьер получает код 200 ОК, тело ответа не пустое") // описание теста
    public void testLoginCourier200() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(SC_CREATED);
        CourierLoginModel courierLogin = new CourierLoginModel(login, password);
        courierId = loginCourier(courierLogin)
                .then()
                .statusCode(SC_OK)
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
                    .statusCode(SC_OK);
        }
    }

            @Test
            @DisplayName("Проверка ошибки при авторизации курьера с неверным паролем")
            @Description("Проверка, что при авторизации с неверным паролем получаем ошибку 404 и сообщение \"Учетная запись не найдена\"")
            public void testLoginCourier404UncorrectPassword() {
                CourierModel courier = new CourierModel(login, password, FIRSTNAME);
                createCourier(courier)
                        .then()
                        .statusCode(SC_CREATED);
                courierId = getCourierId(login, password);
                CourierLoginModel courierLogin = new CourierLoginModel(login, "lol");
                loginCourier(courierLogin)
                        .then()
                        .statusCode(SC_NOT_FOUND)
                        .body("message", equalTo("Учетная запись не найдена"));
            }

    @Test
    @DisplayName("Проверка ошибки при авторизации курьера с пустым логином")
    @Description("Проверка, что при авторизации с пустым логином получаем ошибку 400 и сообщение \"Недостаточно данных для входа\"")
    public void testLoginCourier400Login() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(SC_CREATED);
        courierId = getCourierId(login, password);
        CourierLoginModel courierLogin = new CourierLoginModel(null, password);
        loginCourier(courierLogin)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Проверка ошибки при авторизации курьера с пустым паролем")
    @Description("Проверка, что при авторизации с пустым паролем получаем ошибку 400 и сообщение \"Недостаточно данных для входа\"")
    public void testLoginCourier400Password() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(SC_CREATED);
        courierId = getCourierId(login, password);
        Map<String, String> courierLogin = new HashMap<>();
        courierLogin.put("login", login);
        loginCourier(courierLogin)
                .then()
                .statusCode(SC_BAD_REQUEST)//тест падает с ошибкой 504, отправляется только логин, всё должно работать, тест без логина выше проходит, пробовал с null вместо пароля - 504 ошибка.
                .body("message", equalTo("Недостаточно данных для входа"));//проверил через постман, там тоже 504
    }
    @Test
    @DisplayName("Проверка авторизации с несуществующими данными курьера")
    @Description("Проверка, что при вводе неверного логина и пароля при авторизации получаем ошибку 404 и сообщение \"Учетная запись не найдена\"")
    public void testLoginCourier404UserNotFound() {
        CourierLoginModel courierLogin =
                new CourierLoginModel("ляляляляяляля", "lol000");

        loginCourier(courierLogin)
                .then()
                .statusCode(SC_NOT_FOUND)
                .body("message", equalTo("Учетная запись не найдена"));
    }
    }

