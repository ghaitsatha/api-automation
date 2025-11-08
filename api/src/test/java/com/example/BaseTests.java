package com.example;

import com.example.clients.BookingClient;
import com.example.helpers.Env;

public class BaseTests {
    protected static BookingClient bookingClient;
    protected static String baseUrl;
    protected static String username;
    protected static String password;

    import com.example.clients.BookingClient;
    import com.example.helpers.Env;
    import org.junit.jupiter.BeforeAll;

    @BeforeAll
    public static void setup() {
        baseUrl = Env.get("BASE_URL", "https://restful-booker.herokuapp.com");
        username = Env.get("USERNAME", "admin");
        password = Env.get("PASSWORD", "password123");
        bookingClient = new BookingClient(baseUrl);
    }
}
