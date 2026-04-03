package com.example.restassured.utility;
import com.github.javafaker.Faker;

public class DynamicTestDataFactory {
    private static final Faker faker = new Faker();

    public static String generateUniqueEmailId(){
        return faker.internet().emailAddress();
    }
    public static String generateUserName(){
        return faker.name().fullName();
    }
    public static String generateName(){
        return faker.name().firstName();
    }
    public static int generateRollNo(){
        return faker.number().numberBetween(1, 500);
    }
    public static String generatePhoneNumber(){
        return faker.phoneNumber().phoneNumber();
    }

}
