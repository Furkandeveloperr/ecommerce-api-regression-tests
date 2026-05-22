package com.furkan.api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

public class LoginTest {

    @Test
    public void loginTest() {

        RestAssured.baseURI = "https://dummyjson.com";

        String requestBody = "{"
                + "\"username\":\"emilys\","
                + "\"password\":\"emilyspass\""
                + "}";

        given()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("username", equalTo("emilys"))
                .time(lessThan(5000L));
    }
}
