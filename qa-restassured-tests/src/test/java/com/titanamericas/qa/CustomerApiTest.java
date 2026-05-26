package com.titanamericas.qa;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class CustomerApiTest {



    String baseUrl;

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = System.getProperty("baseUrl", "http://localhost:8083");
    }

    @Test
    void JQA_T1_health_check_should_pass() {
        given()
                .when()
                .get("/api/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("UP"));
    }

    @Test
    void JQA_T2_get_customer_should_pass() {
        given()
                .when()
                .get("/api/customers/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("name", equalTo("Test Customer"));
    }
}