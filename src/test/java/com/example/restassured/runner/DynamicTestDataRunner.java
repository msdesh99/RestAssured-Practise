package com.example.restassured.runner;

import org.testng.annotations.Test;

import com.example.restassured.pojo.User;
import com.example.restassured.utility.DynamicTestDataFactory;
public class DynamicTestDataRunner {

    @Test
    public void getDynamicUserData(){
        User user = new User();
        user.setEmail(DynamicTestDataFactory.generateUniqueEmailId());
        user.setName(DynamicTestDataFactory.generateName());
        user.setUsername(DynamicTestDataFactory.generateUserName());
        user.setId(DynamicTestDataFactory.generateRollNo());

        System.out.println(user.toString());
        System.out.println("phone: "+ DynamicTestDataFactory.generatePhoneNumber());
    }
    

}
