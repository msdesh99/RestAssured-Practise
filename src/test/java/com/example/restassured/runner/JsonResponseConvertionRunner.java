package com.example.restassured.runner;
import org.testng.annotations.Test;

import com.example.restassured.pojo.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import io.restassured.response.Response;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;

import io.restassured.RestAssured;
import com.fasterxml.jackson.core.type.TypeReference;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
public class JsonResponseConvertionRunner {
    //Deserialzation
    @Test
    public void jsonResToString(){
         Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");
         String resString = response.asString();
                System.out.println(resString); 
    }
    @Test
    public void jsonResToJSONObject(){
         Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");

        JSONObject jsonObject = new JSONObject(response.asString());
        System.out.println(jsonObject.toString());
    }
    @Test
    public void jsonResponseToJsonNode(){
         Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");
        try{
            ObjectMapper mapper = new ObjectMapper();
            JsonNode jsonNode = mapper.readTree(response.asString());
            System.out.println(jsonNode.toString());
        }catch(JsonProcessingException jpe){System.out.println(jpe.getMessage());}
    }
    @Test
    public void jsonResponseToMap(){
        Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");
        ObjectMapper mapper = new ObjectMapper();
        try{
            Map<String,Object> map = mapper.readValue(response.asString(),
                        new TypeReference<HashMap<String,Object>>(){});
            System.out.println(map.toString());
    //extract field from inside map object   
            String street = ((Map<String,Object>)map.get("address")).get("street").toString();
            System.out.println(street);
        
        }catch(JsonProcessingException jpe){System.out.println(jpe.getMessage());}
    }
    @Test
    public void jsonResponseToPOJO(){
         Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");
        ObjectMapper mapper = new ObjectMapper();
        try{
                User user = mapper.readValue(response.asString(),User.class);
                System.out.println(user.toString());
        }catch(JsonProcessingException jpe){System.out.println(jpe.getMessage());}
    }
  @Test
    private void convertJsonResponseIntoXml(){
    //read response in Json format
    //Map jsonString into a Jackson JsonNode  using JSONObject readTree() and JsonNode
    //Use XMLMapper to convert JsonNode inot XMl    
                Response response = RestAssured.given().baseUri("https://jsonplaceholder.typicode.com")
                    .accept("application/xml")
                    .get("/users/1");
                System.out.println(response.asPrettyString());    
                String jsonStr = response.asString();  //toString not worked
                ObjectMapper mapper = new ObjectMapper();
                try{
                    JsonNode node = mapper.readTree(jsonStr);
                    XmlMapper xMapper = new XmlMapper();
                    String resXml = xMapper.writer().withRootName("User").writeValueAsString(node); //rootname=root
                   // String resXml = xMapper.writeValueAsString(node);  //rootname = ObjectNode
                    System.out.println(resXml);
                }catch(JsonProcessingException jpe){
                    System.out.println(jpe.getMessage());
                }
    }
}
