package com.example.restassured.runner;

import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.ResponseSpecification;

import org.testng.annotations.Test;

import com.example.restassured.utility.ResponsespecUtility;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.builder.ResponseSpecBuilder;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import static org.hamcrest.Matchers.*;
public class ExtractValuesRunner {
    
    public ResponseSpecification basicResSpec(int statusCode, Map<String,Object> map){
                return new ResponseSpecBuilder()
                       // .expectStatusLine(statusLine)
                        .expectStatusCode(statusCode)
                       // .expectHeaders(map)
                        .expectHeader("Content-Type",containsString("application/json"))
                        .build();
    }
    @Test
    public void getCompanyUsingJSONObject(){
     Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .get("/users/1");
     //use of ResponseSpec from the testclass               
                        response.then().spec(basicResSpec(200,
                            Map.of("Content-Type","application/json")));

    System.out.println(response.asPrettyString());
    System.out.println(response.getHeaders());
    //using JSONObject
        //get Full Company Object  using JSONObject 
            JSONObject jsonObject = new JSONObject(response.asString());
            JSONObject companyObj = new JSONObject(jsonObject.getJSONObject("company"));
            System.out.println(companyObj.toString());
        //or 
            System.out.println(jsonObject.getJSONObject("company").toString());
        //individual fields
        try{
            System.out.println("CompanyNAme: "+ jsonObject.getJSONObject("company")
                            .getString("name"));
        }catch(JSONException e){
            System.out.println("Error: "+ e.getMessage());
        }
    }
@Test
public void getCompanyUsingJSONPath(){
        Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .get("/users/1");
    System.out.println(response.asPrettyString());

    //use of ResponseSpec from the ResponsespecUtility class            
        response.then()
            .spec(ResponsespecUtility.basicResSpec(200, null));

    String companyName = response.getBody().jsonPath().getString("company.name");
    System.out.println("company: "+companyName);
}
@Test
public void getCompanyUsingThen(){
        Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .get("/users/1");
            ValidatableResponse vResponse = response.then().assertThat().statusCode(200);
        //Extract object in MAp or in POJO class using .as(POJO.class)
            Map<String,Object> map = vResponse.extract().as(Map.class);
            System.out.println(map.toString());
        //extarct individual   .path("company.name")
            String name = vResponse.extract().path("company.name");
            System.out.println(name);
        //extract resposne and then apply all methods from response  .response()
            response = vResponse.extract().response();
}
@Test
//for scable framework
public void getCompanyUsingJsonNode(){
     Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                        .get("/users/1");
    //using ObjectMapper and JsonNode 
        ObjectMapper mapper = new ObjectMapper();
        JsonNode node =null;
        try{
            node = mapper.readTree(response.asString());
        }catch(JsonProcessingException jpe){
            System.out.println(jpe.getMessage());
        }
        JsonNode companyNode = node.get("company");
        System.out.println(companyNode.toString());
        
        String name = companyNode.get("name").asText();
        System.out.println(name);
}
}
