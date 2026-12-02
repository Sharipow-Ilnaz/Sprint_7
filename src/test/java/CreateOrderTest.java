import model.OrderModel;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.hamcrest.CoreMatchers.notNullValue;
import static steps.OrderSteps.orderCreate;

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
                .statusCode(201)
                .body("track", notNullValue());
    }
}