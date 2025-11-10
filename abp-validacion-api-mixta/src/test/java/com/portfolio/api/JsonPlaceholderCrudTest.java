package com.portfolio.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class JsonPlaceholderCrudTest {

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    void createPost_shouldReturn201() {
        String payload = "{ \"title\": \"foo\", \"body\": \"bar\", \"userId\": 1 }";

        given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .body(payload)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("foo"))
            .body("body", equalTo("bar"))
            .body("id", notNullValue());
    }

    @Test
    void updatePost_shouldReturn200() {
        String payload = "{ \"id\": 1, \"title\": \"foo-updated\", \"body\": \"bar-updated\", \"userId\": 1 }";

        given()
            .contentType(ContentType.JSON)
            .accept(ContentType.JSON)
            .body(payload)
        .when()
            .put("/posts/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("foo-updated"))
            .body("body", equalTo("bar-updated"));
    }

    @Test
    void deletePost_shouldReturn200or204() {
        given()
            .accept(ContentType.JSON)
        .when()
            .delete("/posts/1")
        .then()
            .statusCode(anyOf(is(200), is(204)));
    }
}
