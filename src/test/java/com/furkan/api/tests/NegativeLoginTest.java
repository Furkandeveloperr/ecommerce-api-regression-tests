package com.furkan.api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class NegativeLoginTest {

    @Test
    public void invalidLoginTest() {

        RestAssured.baseURI = "https://dummyjson.com";

        String requestBody = "{"
                + "\"username\":\"wrongUser\","
                + "\"password\":\"wrongPassword\""
                + "}";

        given()
                .contentType("application/json")
                .body(requestBody)

                .when()
                .post("/auth/login")

                .then()
                .statusCode(400)
                .body("message", equalTo("Invalid credentials"))
                .time(lessThan(5000L));
    }
}