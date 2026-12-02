package data;

import com.github.javafaker.Faker;

public class CourierData {
    private static final Faker user = new Faker();
    public static String getLogin() {
        return user.name().lastName() + System.currentTimeMillis();
    }
    public static String getPassword() {
        return user.regexify("[0-9]{4}");
    }
    public static final String FIRSTNAME = "Bear";
    public static final String COURIER_CREATION_API = "/api/v1/courier";
    public static final String COURIER_LOGIN_API = "/api/v1/courier/login";
    public static final String CREATE_ORDER_API = "/api/v1/orders";
}
