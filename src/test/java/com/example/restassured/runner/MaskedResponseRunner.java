package com.example.restassured.runner;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.example.restassured.pojo.User;

import io.restassured.RestAssured;
import io.restassured.filter.Filter;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.builder.ResponseBuilder;
import java.io.File;
import java.io.FileNotFoundException;
public class MaskedResponseRunner {


//Masked name on console
@Test
public void maskedNameOnConsoleUsingString(){
    Filter maskedFilter = (reqSpec, resSpec, ctx)->{
        Response response = ctx.next(reqSpec, resSpec);
        String maskedRes = response.getBody().asString()
        .replaceAll("\"name\":\\s*\"(.*)\"","\"name\":\"***MASKED***\"");
        return new ResponseBuilder().clone(response).setBody(maskedRes).build();
    };
    Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
        .filter(maskedFilter)
        .get("/users/1");
    System.out.println("masjked: "+response.asPrettyString());    
    JSONObject jsonObject = new JSONObject(response.asString());
    System.out.println("josn: "+jsonObject.toString());
   // User user = response.as(User.class);
    //System.out.println("USer: "+ user.toString());
}
//masking on console using JsonObject
@Test
public void maskedNameOnConsoleUsingJSONObject(){
    Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .get("/users/1");
        JSONObject jsonObject = new JSONObject(response.asString());
        if(jsonObject.has("name"))
            jsonObject.put("name","***MASKED***");
        response = new ResponseBuilder().clone(response).setBody(jsonObject.toString()).build();
        System.out.println("after: "+response.asPrettyString());
}
@Test
//use try with resource
public void maskedNameInPrintStreamUsingJSONObject(){
    String filename = System.getProperty("user.dir")+"/logs/custommasked.log";
    Filter maskedFilter = (filterableReqSpec, filterableResSpec, ctx)->{
        Response response=null;
        JSONObject jsonObject=null;
         try(PrintStream printStream = new PrintStream(new File(filename))){
              response = ctx.next(filterableReqSpec, filterableResSpec);
                jsonObject = new JSONObject(response.asString());
            if(jsonObject.has("name")) jsonObject.put("name","***MASKED***");
            printStream.println(jsonObject.toString(4));
             response = new ResponseBuilder().clone(response).setBody(jsonObject.toString()).build();
         }catch(FileNotFoundException fnfe){System.out.println(fnfe.getMessage());}
         return response;    
    };
  
RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .filter(maskedFilter).get("/users/1");

}
}
