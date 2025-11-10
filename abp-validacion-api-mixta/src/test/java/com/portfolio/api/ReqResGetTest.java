package com.portfolio.api;

import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ReqResGetTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://reqres.in";
    }

    @Test
    void getUsers_page2_shouldReturnData() {
        given()
            .queryParam("page", 2)
        .when()
            .get("/api/users")
        .then()
            .statusCode(200)
            .body("page", equalTo(2))
            .body("data", notNullValue())
            .body("data.size()", greaterThan(0))
            .body("data[0].email", containsString("@"));
    }
}
