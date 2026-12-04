import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.getOrderList;
import static org.apache.http.HttpStatus.*;

public class GetOrderTest extends BaseApiTest{
    @Test
    @DisplayName("Проверка получения списка заказов")
    @Description("Проверка, что при получении списка заказов код 200ок, тело не пустое и содержит список")
    public void testGetOrder(){
        Response response = getOrderList();
        response.then()
                .statusCode(SC_OK)
                .body("orders", notNullValue())
                .body("orders", instanceOf(java.util.List.class));
    }
    }
