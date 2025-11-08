package com.example;

import com.example.models.Booking;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.junit.jupiter.api.*;
import java.io.InputStream;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BookingTests {
     private static ObjectMapper mapper = new ObjectMapper();

    private List<Booking> loadBookings(String resource) throws Exception {
        InputStream is = getClass().getResourceAsStream("/test-data/" + resource);
        return mapper.readValue(is, new TypeReference<List<Booking>>() {});
    }

    @Test
    @Order(1)
    public void createBooking_positive() throws Exception {
        Booking b = loadBookings("booking_positive.json").get(0);
        Response r = bookingClient.createBooking(b);
        assertThat(r.getStatusCode()).isEqualTo(200);
        assertThat(r.jsonPath().getInt("bookingid")).isGreaterThan(0);
    }

    @Test
    @Order(2)
    public void createBooking_negative_missingField() throws Exception {
        // gunakan booking_negative.json (payload missing firstname misalnya)
        Booking b = loadBookings("booking_negative.json").get(0);
        Response r = bookingClient.createBooking(b);
        // API mungkin masih mengizinkan, tetapi contoh negatif cek status != 200 atau response invalid
        assertThat(r.getStatusCode()).isIn(400, 422);
    }

    @Test
    public void getBooking_notFound() {
        Response r = bookingClient.getBooking(999999); // id random besar
        assertThat(r.getStatusCode()).isEqualTo(404);
    }

    @Test
    public void auth_and_updateBooking_positive() throws Exception {
        Booking b = loadBookings("booking_positive.json").get(1);
        Response create = bookingClient.createBooking(b);
        int id = create.jsonPath().getInt("bookingid");

        Response auth = bookingClient.createAuthToken(username, password);
        assertThat(auth.getStatusCode()).isEqualTo(200);
        String token = auth.jsonPath().getString("token");

        // update some field
        b.firstname = "UpdatedName";
        Response update = bookingClient.updateBooking(id, b, token);
        assertThat(update.getStatusCode()).isEqualTo(200);
        assertThat(update.jsonPath().getString("firstname")).isEqualTo("UpdatedName");

        // cleanup: delete
        Response del = bookingClient.deleteBooking(id, token);
        assertThat(del.getStatusCode()).isEqualTo(201);
    }
}
