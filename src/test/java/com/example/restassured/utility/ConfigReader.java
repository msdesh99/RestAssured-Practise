package com.example.restassured.utility;
import java.util.Properties;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
public class ConfigReader {
    private static ConfigReader configReader;
    private Properties prop;
    private static final String fileName = System.getProperty("user.dir")+"/src/test/resources/config.properties";
    private ConfigReader(){
            prop = new Properties();
            try{
                System.out.println("file: "+ fileName);
            FileInputStream fis = new FileInputStream(new File(fileName));
            prop.load(fis);
            }catch(IOException ioe){
                throw new RuntimeException("BaseURl is not set");
            }
    }        
    public static ConfigReader getInstance(){
            if(configReader==null){
                configReader =  new ConfigReader();
            }
            return configReader;
    }
    public String get(String key){
        return prop.getProperty(key);
    }
    }
