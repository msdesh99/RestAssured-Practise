package com.example.restassured.endpoints;

public enum Endpoints {
    GET_BOOKINGS("/booking"),
    GET_USERBYID("/booking/{bookingId}"),
    POST("/users"),
    PUT("/users/{id}"),
    PATCH("/users/{id}"),
    DELETE("/users/{id}");
    private final String endUrl;
    private Endpoints(String endUrl){
            this.endUrl = endUrl;
    }
    public String getEndUrl(){
        return this.endUrl;
    }
public static void main(String[] args){
    Endpoints endPts = Endpoints.GET_BOOKINGS;
    String endurl = endPts.getEndUrl();
    System.out.println("end: "+ endurl);
}
}
