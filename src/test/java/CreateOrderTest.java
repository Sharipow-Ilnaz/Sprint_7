import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.OrderModel;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.orderCreate;
import static org.apache.http.HttpStatus.*;

@RunWith(Parameterized.class)
public class CreateOrderTest extends BaseApiTest{
    private final String[] color;

    public CreateOrderTest(String[] color) {
        this.color = color;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> getTestData() {
        return Arrays.asList(new Object[][]{
                {new String[]{"BLACK"}},
                {new String[]{"GREY"}},
                {new String[]{"BLACK", "GREY"}},
                {new String[]{}}
        });
    }@Test
    @DisplayName("Проверка успешного создания заказа")
    @Description("Проверка, что при создании заказа получаем код 201ок и не пустой параметр track в теле")
    public void testCreateOrder() {
        OrderModel order = new OrderModel(
                "я",
                "я",
                "Питер",
                4,
                "+79000000000",
                1,
                "2026-12-12",
                "нет",
                color
        );

        orderCreate(order)
                .then()
                .statusCode(SC_CREATED)
                .body("track", notNullValue());
    }
}