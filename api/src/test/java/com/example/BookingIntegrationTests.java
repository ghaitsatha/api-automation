package com.example;

import com.example.helpers.DataLoader;
import com.example.models.Booking;
import com.fasterxml.jackson.core.type.TypeReference;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class BookingIntegrationTests {
     @Test
    public void create_update_delete_integration() {
        List<Booking> list = DataLoader.loadList("/test-data/booking_positive.json", new TypeReference<List<Booking>>() {});
        Booking toCreate = list.get(0);

        // create
        Response createResp = bookingClient.createBooking(toCreate);
        assertThat(createResp.getStatusCode()).isEqualTo(200);
        int bookingId = createResp.jsonPath().getInt("bookingid");

        // auth
        Response authResp = authClient.createAuthToken(username, password);
        assertThat(authResp.getStatusCode()).isEqualTo(200);
        String token = authResp.jsonPath().getString("token");
    
    // update
        toCreate.firstname = toCreate.firstname + "_UPDATED";
        Response updateResp = bookingClient.updateBooking(bookingId, toCreate, token);
        assertThat(updateResp.getStatusCode()).isEqualTo(200);
        assertThat(updateResp.jsonPath().getString("firstname")).isEqualTo(toCreate.firstname);

        // get
        Response getResp = bookingClient.getBooking(bookingId);
        assertThat(getResp.getStatusCode()).isEqualTo(200);
        assertThat(getResp.jsonPath().getString("firstname")).isEqualTo(toCreate.firstname);
    
    // delete
        Response delResp = bookingClient.deleteBooking(bookingId, token);
        // Some implementations return 201 for delete; accept 201 or 200
        assertThat(delResp.getStatusCode()).isIn(200, 201, 204);
    }

    @Test
    public void create_get_delete_integration() {
        List<Booking> list = DataLoader.loadList("/test-data/booking_positive.json", new TypeReference<List<Booking>>() {});
        Booking toCreate = list.get(1);

        Response createResp = bookingClient.createBooking(toCreate);
        assertThat(createResp.getStatusCode()).isEqualTo(200);
        int bookingId = createResp.jsonPath().getInt("bookingid");

        Response getResp = bookingClient.getBooking(bookingId);
        assertThat(getResp.getStatusCode()).isEqualTo(200);

        Response authResp = authClient.createAuthToken(username, password);
        String token = authResp.jsonPath().getString("token");

        Response delResp = bookingClient.deleteBooking(bookingId, token);
        assertThat(delResp.getStatusCode()).isIn(200, 201, 204);
    }

}
