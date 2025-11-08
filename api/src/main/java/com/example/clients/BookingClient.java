package com.example.clients;

import com.example.models.Booking;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.http.ContentType.JSON;

public class BookingClient {
    private final String baseUrl;
    private final ObjectMapper mapper = new ObjectMapper();

    public BookingClient(String baseUrl) {
        this.baseUrl = baseUrl;
        RestAssured.baseURI = baseUrl;
    }

    public Response createBooking(Booking booking) {
        return RestAssured
                .given()
                .contentType(JSON)
                .body(booking)
                .when()
                .post("/booking")
                .andReturn();
    }

    public Response getBooking(int id) {
        return RestAssured
                .given()
                .when()
                .get("/booking/" + id)
                .andReturn();
    }

    public Response updateBooking(int id, Booking booking, String token) {
        return RestAssured
                .given()
                .contentType(JSON)
                .cookie("token", token)
                .body(booking)
                .when()
                .put("/booking/" + id)
                .andReturn();
    }

    public Response deleteBooking(int id, String token) {
        return RestAssured
                .given()
                .cookie("token", token)
                .when()
                .delete("/booking/" + id)
                .andReturn();
    }

     // Auth token creation
    public Response createAuthToken(String username, String password) {
        String payload = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);
        return RestAssured
                .given()
                .contentType(JSON)
                .body(payload)
                .when()
                .post("/auth")
                .andReturn();
    }

}
