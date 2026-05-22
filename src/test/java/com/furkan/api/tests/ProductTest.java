package com.furkan.api.tests;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;
import static org.hamcrest.Matchers.notNullValue;

public class ProductTest {

    @Test
    public void getSingleProductTest() {

        RestAssured.baseURI = "https://dummyjson.com";

        given()
                .when()
                .get("/products/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", notNullValue())
                .body("category", notNullValue())
                .time(lessThan(5000L));
    }
}