package com.example.restassured.runner;
import io.restassured.RestAssured;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;

import org.testng.annotations.Test;
import java.io.PrintStream;
import java.io.File;
import java.io.FileNotFoundException;
import io.restassured.response.ValidatableResponse;
import io.restassured.config.HttpClientConfig;
public class IndividualReqRes {

    @Test
    public void loggingOnConsole(){
        String fileName = System.getProperty("user.dir")+"/logs/indiviFile.log";
        ValidatableResponse vResponse;
        try{
        PrintStream ps = new PrintStream(new File(fileName));
        vResponse =  RestAssured.given()
                                .baseUri("https://restful-booker.herokuapp.com")
                                .config(RestAssuredConfig.config()
                                .logConfig(new LogConfig().defaultStream(ps)))
                                .log().all()
                                .get("/booking")
                                .then().log().all();
        }catch(FileNotFoundException fnf){
            System.out.println(fnf.getMessage());
        }        
    }
    @Test
    public void HttpClientConfig(){
        RestAssured.given().baseUri("https://restful-booker.herokuapp.com")
                .config(RestAssuredConfig.config()
                .httpClient(HttpClientConfig.httpClientConfig()
                .setParam("http.connection.timeout", 5000) 
                .setParam("http.socket.timeout", 5000)))
                .get("/booking");
    }
    @Test
    public void DBConnectionConfig(){
        //RestAssuredConfig.config().
    } 
}
