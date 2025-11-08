package com.example.clients;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.http.ContentType.JSON;

public class AuthClient {
    public AuthClient(String baseUrl) {
        RestAssured.baseURI = baseUrl;
    }

    public Response createAuthToken(String username, String password) {
        String payload = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", username, password);
        return RestAssured
                .given()
                .contentType(JSON)
                .body(payload)
                .when()
                .post("/auth")
                .then()
                .extract()
                .response();
    }
}
