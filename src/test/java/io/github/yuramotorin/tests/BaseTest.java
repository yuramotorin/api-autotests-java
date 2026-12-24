package io.github.yuramotorin.tests;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class BaseTest {

    protected static RequestSpecification spec;

    @BeforeAll
    static void setUp() throws IOException {
        Properties config = new Properties();
        try (InputStream in = BaseTest.class.getResourceAsStream("/config.properties")) {
            config.load(in);
        }
        String baseUrl = System.getProperty("baseUrl", config.getProperty("baseUrl"));

        spec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .build();
    }
}