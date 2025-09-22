package com.kukkar.integration_tests;

import static org.hamcrest.CoreMatchers.notNullValue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.given;

public class PatientIntegrationTest {

    //test can be like 
    //if valid jwt -> should recevie patients 

    @BeforeAll
    public static void setUp(){
        RestAssured.baseURI="http://localhost:4004";
    }

    @Test
    public void getAllPatientsTest(){


          String loginPayload = """
                
      {
  "email": "testuser@test.com",
  "password": "mypassword"
}
                """;
       String token= given()
                .contentType("application/json")
                .body(loginPayload)
                .when()
                .post("/auth/login")
                .then()
                .statusCode(200)
                .body("token", notNullValue())
                .extract()
                .response().jsonPath().get("token");
            

                //now use this token and make a get request 
                given()
                .header("Authorization","Bearer "+token)
                .when()
                .get("/api/patients/getAllPatients")
                .then()
                .statusCode(200)
                .body("patien", notNullValue())
                ;



    }
    
}
