import io.restassured.response.Response;
import org.junit.Test;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.getOrderList;

public class GetOrderTest extends BaseApiTest{
    @Test
    public void testGetOrder(){
        Response response = getOrderList();
        response.then()
                .statusCode(200)
                .body("orders", notNullValue())
                .body("orders", instanceOf(java.util.List.class));
    }
    }
