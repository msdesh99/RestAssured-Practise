package com.example.restassured.runner;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class JsonSchemaValidationRunner {


    @Test
    public void jsonSchmaValidation(){
        Response  response = RestAssured.given()
                    .baseUri("https://jsonplaceholder.typicode.com")
                    .get("/users/1");
        System.out.println(response.asPrettyString());
      try{
        System.out.println("========SChema Validation==================");
        response.then().body(matchesJsonSchemaInClasspath(
            "jsonSchemaValidator.json"));   
        }catch(AssertionError e){
            System.out.println("=======================================");
            System.out.println(e.getMessage());
            Assert.assertTrue(0==1,"JSON schema validation failed: " + e.getMessage());
        }   
    }
    
}
