package com.example.restassured.runner;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.example.restassured.endpoints.Endpoints;
import com.example.restassured.service.CustomConfigsRestAssured;
import com.example.restassured.utility.AppContext;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;
import java.util.List;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import java.sql.DriverManager;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.io.File;

public class TestNGRunner {
     private final AppContext appContext = new AppContext();
     private Response response = appContext.response;
     private RequestSpecification reqSpec;
     @BeforeTest
     public void setup(){
        System.out.println("Before Test: ");        
      RestAssuredConfig  customConfig = RestAssuredConfig.config()
                           .httpClient(CustomConfigsRestAssured.getHttpClientConfig())
                           .logConfig(CustomConfigsRestAssured.getLogConfig());
        reqSpec = new RequestSpecBuilder()
                                    .setBaseUri("https://restful-booker.herokuapp.com")                               
                                    .setConfig(customConfig)
                                    .build();
     }
     //log on console
     @Test
     public void healthCheckWithDelay(){
      System.out.println("healthcheck with dealy");
      RestAssured.baseURI = "https://restful-booker.herokuapp.com";
         ValidatableResponse vResponse = RestAssured.given().log().all()
                  .when().get("/ping")
                  .then().log().all();
         System.out.println(vResponse.toString());
     }
     // without log().all() and using RestAssuredConfig in printStream
     // logging using .filter 
     @Test
     public void healthCheck1(){
        PrintStream file=null;
        try{
         file = new PrintStream(
                  new File(System.getProperty("user.dir")+"/logs/filtered.log"));
           }catch(FileNotFoundException fnfe){System.out.println(fnfe.getMessage());}  
         RestAssured.baseURI="https://restful-booker.herokuapp.com";
         RequestSpecification reqSpec =  RestAssured.given()
                     .filter(RequestLoggingFilter.logRequestTo(file))
                     .filter(ResponseLoggingFilter.logResponseTo(file));
         //Extract values from requestSpecification
         QueryableRequestSpecification queryRequest = SpecificationQuerier.query(reqSpec);
         String retrieveURI = queryRequest.getBaseUri();
         System.out.println("Base URI is: " + retrieveURI);
        response = RestAssured.given(reqSpec).when()
                     .get("/ping");                        
        System.out.println("Helath: "+response.asPrettyString());
     }
     //log().all() in PrintStream using RestAssuredConfig
     //for response then().log().all()  use validatbaleResposne
     @Test
     public void healthCheck(){  //logfile is logs/MyLogFile.log
        ValidatableResponse vResponse = RestAssured.given(reqSpec).log().all()
                              .when().get("/ping")
                              .then().log().all();                    
        System.out.println("Helath: "+vResponse.toString());
        System.out.println(vResponse.extract().statusLine());
        System.out.println(vResponse.extract().body().asPrettyString());
        
     }
     @Test
     public void getUsers(){
        response =  RestAssured.given(appContext.reqSpec).log().all()
                    .when().get(Endpoints.GET_BOOKINGS.getEndUrl());
        System.out.println(response.asPrettyString());
        response.then().assertThat().statusCode(200);
        List<Integer> bookingIds = response.jsonPath().getList("bookingid");
        System.out.println("bbokinid: "+ bookingIds);
     }
     @Test
     public void postUser(){
        System.out.println("Second test");
        JSONObject body = new JSONObject();
        body.put("firstname", "Oleksandr");
        body.put("lastname", "Semenenko");
        body.put("totalprice", 150);
        body.put("depositpaid", false);


        JSONObject bookingdates = new JSONObject();
        bookingdates.put("checkin", "2024-07-01");
        bookingdates.put("checkout", "2024-07-15");
        body.put("bookingdates", bookingdates);
        body.put("additionalneeds", "Baby crib");

        System.out.println("jsobonj: "+ body.toString());
        response = RestAssured.given(appContext.reqSpec)
                .contentType(ContentType.JSON)
                .body(body.toString())
                .post("/booking");
         System.out.println(response.asPrettyString());       
         int bookingId = response.jsonPath().getInt("bookingid");
         System.out.println(bookingId);
       Connection conn=null;
       PreparedStatement pmt=null;
       ResultSet rs=null;
         
         try{
         conn = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/ReqResAPI","postgres","admin");
      /*  String insQuery = "Insert into booking_response(booking_id, firstname,lastname,totalprice,depositpaid,checkin,checkout,additionalneeds) values(?)";
            pmt = conn.prepareStatement(insQuery);
            pmt.setString(1, body.toString());
            pmt.executeQuery();*/
        bookingId=637;
            String selQuery = "Select * from booking_response where booking_id = ?";
            pmt = conn.prepareStatement(selQuery);
            pmt.setInt(1,bookingId);
            rs = pmt.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
		        int columnsNumber = rsmd.getColumnCount();

		        // Print column names (header)
		        for (int i = 1; i <= columnsNumber; i++) {
		            System.out.print(rsmd.getColumnName(i) + (i == columnsNumber ? "" : ", "));
		        }
		        System.out.println();
			 while (rs.next()) {
		            for (int i = 1; i <= columnsNumber; i++) {
		                // Use the appropriate getter method (getString is versatile)
		                String columnValue = rs.getString(i);
		                System.out.print(columnValue + (i == columnsNumber ? "" : ", "));
		            }
		            System.out.println();
                //  System.out.println("name: ====="+rs.getString(2));

		        }
         }catch(SQLException se){
               System.out.println(se.getMessage());
         }finally{
            try{
            rs.close();
            pmt.close();
            conn.close();
            }catch(SQLException e){
               System.out.println(e.getMessage());
            }


         }


     }
     @Test
     public void getUser(){
      String endpt = Endpoints.GET_USERBYID.getEndUrl();
      System.out.println("end: "+endpt);
      response = RestAssured.given(appContext.reqSpec)
            .pathParam("bookingId", 1055).when().get(endpt);
      System.out.println(response.asPrettyString());
     }
}
