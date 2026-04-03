package com.example.restassured.utility;

import java.util.Map;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponsespecUtility {
    public static ResponseSpecification basicResSpec(int statusCode,Map<String,Object> map){
        ResponseSpecBuilder resSpecBuilder = new ResponseSpecBuilder();
                return resSpecBuilder.expectStatusCode(statusCode)
                                    //.expectHeaders(map)
                                .build();
    }


}
