import io.qameta.allure.Step;
import model.CourierModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static data.CourierData.*;
import static org.hamcrest.CoreMatchers.notNullValue;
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
    public void testCreateCourierSuccess() {

        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .log().all()
                .statusCode(201)
                .body("ok", equalTo(true));
        courierId=getCourierId(login,password);
    }
    @Step("Удаление курьера")
    @After
    public void cleanUp() {
        if (courierId != null) {
            deleteCourier(courierId)
                    .then()
                    .statusCode(200);
        }
    }
    @Test
    public void testCreateCourierDublLogin() {
        CourierModel courier = new CourierModel(login, password, FIRSTNAME);
        createCourier(courier)
                .then()
                .statusCode(201);
        courierId = getCourierId(login, password);
        createCourier(courier)
                .then()
                .statusCode(409)
                .body("message", equalTo("Этот логин уже используется"));//ожидаемый не соотвутсвует реальному, баг, не стал исправлять тест
    }
    @Test
    public void testCreateCourier400Login() {
        CourierModel courier = new CourierModel(null, password, FIRSTNAME);

        createCourier(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo( "Недостаточно данных для создания учетной записи"));
    }
    @Test
    public void testCreateCourier400Password() {
        CourierModel courier = new CourierModel(login, null, FIRSTNAME);

        createCourier(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo( "Недостаточно данных для создания учетной записи"));
    }
}