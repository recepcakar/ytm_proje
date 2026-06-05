package com.testproject.config;

public class ApiConfig {
    public static final String BASE_URL       = "https://localhost:7016";
    public static final String POSTS_ENDPOINT = "/api/posts";
    public static final long   RESPONSE_TIME_MS = 3000L;

    private ApiConfig() {} // nesne üretilmesini istemiyorum.
}