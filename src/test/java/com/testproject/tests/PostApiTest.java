package com.testproject.tests;

import com.testproject.config.ApiConfig;
import com.testproject.models.Post;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.concurrent.TimeUnit;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

class PostApiTest extends BaseTest {

    @Test
    @DisplayName("GET /posts → 200 döner, liste gelir")
    void getAllPosts_shouldReturn200() {

        Response response = given()
                .spec(requestSpec)
                .when()
                .get(ApiConfig.POSTS_ENDPOINT)
                .then()
                .statusCode(200)                    // ✔ status code
                .extract().response();

        long ms = response.getTimeIn(TimeUnit.MILLISECONDS);
        assertTrue(ms < ApiConfig.RESPONSE_TIME_MS,
                "Süre aşıldı: " + ms + "ms");      // ✔ response time

        System.out.println("✅ GET başarılı — Süre: " + ms + "ms");
    }

    @Test
    @DisplayName("POST /posts → 201 döner, gönderilen body geri gelir")
    void createPost_shouldReturn201() {

        Post newPost = new Post(1, "Test Basligi", "Bu bir regresyon testi mesajidir.");

        Response response = given()
                .spec(requestSpec)
                .body(newPost)                          // ✔ request body
                .when()
                .post(ApiConfig.POSTS_ENDPOINT)
                .then()
                .statusCode(201)                        // ✔ status code
                .body("userId", equalTo(1))             // ✔ body kontrolü
                .body("title",  equalTo("Test Basligi")) // ✔ body kontrolü
                .body("id",     notNullValue())         // ✔ body kontrolü
                .extract().response();

        long ms = response.getTimeIn(TimeUnit.MILLISECONDS);
        assertTrue(ms < ApiConfig.RESPONSE_TIME_MS,
                "Süre aşıldı: " + ms + "ms");          // ✔ response time

        System.out.println("✅ POST başarılı — Süre: " + ms + "ms");
    }
}