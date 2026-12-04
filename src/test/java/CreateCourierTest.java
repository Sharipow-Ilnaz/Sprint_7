import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import model.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.apache.http.HttpStatus.*;
import static data.CourierData.*;
import static org.hamcrest.Matchers.equalTo;
import static steps.CourierSteps.*;

public class CreateCourierTest extends BaseApiTest {
    private String login;
    private String password;
    private Integer courierId;
    @Step("Подготовка данных курьера")
    @Before
    public void setUp() {
        login = getLogin();
        password = getPassword();
    }
    @Test
    @DisplayName("Проверка успешного создания курьера")
    @Description("Проверка, что при создании курьера получаем код 201 ОК")
    public void testCreateCourierSuccess() {

        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(SC_CREATED)
                .body("ok", equalTo(true));
        courierId=getCourierId(login,password);
    }
    @Step("Удаление курьера")
    @After
    public void cleanUp() {
        if (courierId != null) {
            deleteCourier(courierId)
                    .then()
                    .statusCode(SC_OK);
        }
    }
    @Test
    @DisplayName("Проверка ошибки при создании курьера с одинаковым логином")
    @Description("Проверка, что при создании дубликата курьера с похожим логином получаем код 409 и сообщение \"Этот логин уже используется\"")
    public void testCreateCourierDublLogin() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(SC_CREATED);
        courierId = getCourierId(login, password);
        createCourier(courier)
                .then()
                .statusCode(SC_CONFLICT)
                .body("message", equalTo("Этот логин уже используется"));//ожидаемый не соотвутсвует реальному, баг, не стал исправлять тест
    }
    @Test
    @DisplayName("Проверка ошибки при создании курьера без логина")
    @Description("Проверка, что при создании курьера без логина получаем код 400 и сообщение \"Недостаточно данных для создания учетной записи\"")
    public void testCreateCourier400Login() {
        CourierModel courier = new CourierModel(null, password, FIRSTNAME);

        createCourier(courier)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo( "Недостаточно данных для создания учетной записи"));
    }
    @Test
    @DisplayName("Проверка ошибки при создании курьера без пароля")
    @Description("Проверка, что при создании курьера без пароля получаем код 400 и сообщение \"Недостаточно данных для создания учетной записи\"")
    public void testCreateCourier400Password() {
        CourierModel courier = new CourierModel(login, null, FIRSTNAME);

        createCourier(courier)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("message", equalTo( "Недостаточно данных для создания учетной записи"));
    }
}