package com.example.restassured.runner;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.RestAssured;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import static io.restassured.RestAssured.*;

import java.util.Set;

import com.example.restassured.service.LogFiltersWithSLF4j;
import io.restassured.config.LogConfig;
public class TestRunnerSlF4j {
    private static final Logger logger = LoggerFactory.getLogger(TestRunnerSlF4j.class);
    private RestAssuredConfig logConfig;
    int j=10;
    @BeforeTest
    public void setup(){
        //RestAssured.baseURI = "https://restful-booker.herokuapp.com";
       /*  RestAssured.filters(
            new RequestLoggingFilter(LogDetail.ALL),
            new ResponseLoggingFilter(LogDetail.ALL)
        );*/
            logConfig = RestAssuredConfig.config()
                        .logConfig(new LogConfig()
                        .blacklistHeaders(Set.of("Accept","Cookie"))
                        .blacklistHeader("Accept")
                        .blacklistHeader("Authorization")); // Add header name to black list
                         // .blacklistHeader("Cookie")
                         // .enablePrettyPrinting(true));
        //RestAssured.config().logConfig(logConfig);
        RestAssured.filters(new LogFiltersWithSLF4j(Set.of("Accept","Cookies")));
        //RestAssured.filters(new LogFiltersWithSLF4j());
    }
    @Test
    public void test1(){
            Response response = RestAssured.given().baseUri("https://restful-booker.herokuapp.com")
            .header("ContentType","application/json")
            .get("/booking");
            System.out.println(response.asPrettyString());
    }
    @Test
    public void getBookings(){
        ValidatableResponse vResponse = RestAssured.given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .config(logConfig)
        .log().all().get("/ping").then().log().all();
        //System.out.println(vResponse.toString());
        logger.info("===================This is information from testclass==========================");
    }
    


}
