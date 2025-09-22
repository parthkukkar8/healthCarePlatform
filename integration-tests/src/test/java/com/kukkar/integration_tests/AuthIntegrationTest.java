package com.kukkar.integration_tests;

import static org.hamcrest.CoreMatchers.notNullValue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

public class AuthIntegrationTest {

    @BeforeAll
    static void setUp() {

        RestAssured.baseURI = "http://localhost:4004";

    }

    @Test
    public void shouldReturnOKWithValidToken() {

        String loginPayload = """
                
      {
  "email": "testuser@test.com",
  "password": "mypassword"
}
                """;
        Response response = given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract()
                .response();

        System.out.println("generated token " + response.jsonPath().getString("token"));
    }

    @Test
    public void shouldReturnUnauthariseStatusCodeWhenWrongCredentialGiven(){

        String payload = """
               {
  "email": "testuser@test.com",
  "password": "mypasswordwrong"
}

                """;
    

            given()
            .contentType("application/json")
            .body(payload)
            .when()
            .post("/auth/login")
            .then()
            .statusCode(401);
    }


}
