package com.example.restassured.runner;
import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.json.XML;
import org.json.JSONObject;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.example.restassured.pojo.User;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
public class Validate207XMLResponseRunner {
  //add org.json dependency 
  // use java.nio packga eform java11 and user Files and Path
   @Test
    public void convertJsonResponseIntoXml(){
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
    @Test
    //how to convert .xml file into string
    //user java.nio package (Files and Path) from java11
    public void ReadXMLFileIntoString(){
        String fileName = System.getProperty("user.dir")+"/src/test/resources/207XMLResponse.xml";
        try{
        String resXml = Files.readString(Path.of(fileName));
        XmlPath xmlPath = new XmlPath(resXml);      
        //System.out.println(xmlPath.getString("multistatus")); 
        System.out.println(xmlPath.prettyPrint()); 
        }catch(IOException ioe){
            System.out.println(ioe.getMessage());
        } 
    }
    @Test
    public void xmlFileIntoJSONObject(){
        //add org.json dependency and user java,nio from java11
        String fileName = System.getProperty("user.dir")+"/src/test/resources/207XMLResponse.xml";
        try{
            String resXml = Files.readString(Path.of(fileName));
            
            JSONObject jsonObject = XML.toJSONObject(resXml);
            System.out.println(jsonObject.toString(4));
            System.out.println(jsonObject.get("d:multistatus"));
            System.out.println(jsonObject.getJSONObject("d:multistatus")
                    .getJSONArray("d:response").getJSONObject(0));
        }catch(IOException ioe){
            System.out.println(ioe.getMessage());
        }    
    }
    @Test
    public void convertXMLStringOrFileIntoPOJO(){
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
                    User user = xMapper.readValue(resXml,User.class);
                    System.out.println(user.toString());
                }catch(JsonProcessingException jpe){
                    System.out.println(jpe.getMessage());
                }
    }

  

}
