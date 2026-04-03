package com.example.restassured.utility;
import io.restassured.specification.RequestSpecification;
import io.restassured.response.Response;

import com.example.restassured.service.CustomConfigsRestAssured;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.RestAssuredConfig;
public class AppContext {
    public ConfigReader configReader;
    public RequestSpecification reqSpec;
    public Response response;

    public AppContext(){
        configReader = ConfigReader.getInstance();
        reqSpec = new RequestSpecBuilder()
                                .setBaseUri(configReader.get("baseUri"))
                                .setConfig(RestAssured.config)
                                .build();
    };
    
}
