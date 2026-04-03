package com.example.restassured.service;
import io.restassured.config.Config;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import org.apache.http.params.CoreConnectionPNames;
import io.restassured.RestAssured;
import java.io.PrintStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.File;
public class CustomConfigsRestAssured {
    //timeouts
    public static HttpClientConfig getHttpClientConfig(){
        HttpClientConfig httpClientConfig = HttpClientConfig.httpClientConfig()
        .setParam("http.connection.timeout", 5000)
        .setParam("http.socket.timeout",5000);
    return httpClientConfig;
} 
    public static LogConfig getLogConfig(){
        String file = System.getProperty("user.dir")+"/logs/MyLogFile.log";
        //RestAssuredConfig raConfig=null;
        LogConfig logConfig=null;
        try{
            System.out.println("Creting log file");
       // FileOutputStream fileOutputStream = new FileOutputStream(file); 
       // PrintStream printStream = new PrintStream(fileOutputStream);
       PrintStream printStream = new PrintStream(new File(file));
        logConfig = new LogConfig().defaultStream(printStream)
        .enablePrettyPrinting(true)   
        .enableLoggingOfRequestAndResponseIfValidationFails(LogDetail.ALL);  
        }catch(FileNotFoundException fnfe){
            System.out.println(fnfe.getMessage());
        }
        return logConfig;
    }
}
