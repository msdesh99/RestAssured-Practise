package com.example.restassured.service;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;
import io.restassured.http.Headers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Set;
public class LogFiltersWithSLF4j implements Filter {

    private static final Logger logger = LoggerFactory.getLogger(LogFiltersWithSLF4j.class);
    private final Set<String> blacklistHeaders;
    public LogFiltersWithSLF4j(){
        this.blacklistHeaders=null;
    }
    public LogFiltersWithSLF4j(Set<String> blacklistHeaders){
            this.blacklistHeaders = blacklistHeaders;
    }
    private Map<String, String> maskHeaders(Headers headers) {
    Map<String, String> masked = new HashMap<>();

    headers.asList().forEach(header -> {
        String headerName = header.getName();
        String headerValue = header.getValue();
        if (blacklistHeaders.contains(headerName)) {
            masked.put(headerName, "[BLACKLISTED]");
        } else {
            masked.put(headerName, headerValue);
        }
    });

    return masked;
}
    @Override
    public Response filter(FilterableRequestSpecification req,
                           FilterableResponseSpecification res,
                           FilterContext ctx) {
           
        long startTime = System.currentTimeMillis();
        // =========================
        // 🟢 INFO - High Level Request
        // =========================
        logger.info("➡️ API Request: {} {}", req.getMethod(), req.getURI());
        logger.info("API Request Header: {}", maskHeaders(req.getHeaders()));

        // =========================
        // 🔵 DEBUG - Request Logs
        // =========================
        logger.debug("===== API REQUEST START =====");
        logger.debug("Request URI       : {}", req.getURI());
        logger.debug("Request Method    : {}", req.getMethod());
        logger.debug("Request Headers   : {}", maskHeaders(req.getHeaders()));
        logger.debug("Query Params      : {}", req.getQueryParams());
        logger.debug("Path Params       : {}", req.getPathParams());

         if (req.getBody() != null) {
            logger.debug("Request Body      : {}", req.getBody().toString());
        } else {
            logger.debug("Request Body      : EMPTY");
        }

        logger.debug("===== API REQUEST END =====");

        Response response = null;

        try {
            response = ctx.next(req, res);

        } catch (Exception e) {
            // =========================
            // 🔴 ERROR - Exception
            // =========================
            logger.error("❌ Exception during API call");
            logger.error("Request URI       : {}", req.getURI());
            logger.error("Request Method    : {}", req.getMethod());
            logger.error("Error Message     : {}", e.getMessage(), e);
            throw e;
        }

        long endTime = System.currentTimeMillis();
        long responseTime = endTime - startTime;

        // =========================
        // 🟢 INFO - High Level Response
        // =========================
        logger.info("⬅️ API Response: {} {} | Status: {} | Time: {} ms",
                req.getMethod(),
                req.getURI(),
                response.getStatusCode(),
               // response.getBody().asPrettyString(),
                responseTime);

        // =========================
        // 🔵 DEBUG - Response Logs
        // =========================
        logger.debug("===== API RESPONSE START =====");
        logger.debug("Status Code       : {}", response.getStatusCode());
        logger.debug("Response Time(ms) : {}", responseTime);
        logger.debug("Response Headers  : {}", maskHeaders(response.getHeaders()));

        String responseBody = response.getBody().asString();
        if (responseBody != null && !responseBody.isEmpty()) {
            logger.debug("Response Body     : {}", response.getBody().asPrettyString());
        } else {
            logger.debug("Response Body     : EMPTY");
        }

        logger.debug("===== API RESPONSE END =====");

        // =========================
        // 🔴 ERROR - Failure Cases
        // =========================
        if (response.getStatusCode() >= 400) {
            logger.error("❌ API FAILURE DETECTED");
            logger.error("Request URI       : {}", req.getURI());
            logger.error("Request Method    : {}", req.getMethod());
            logger.error("Status Code       : {}", response.getStatusCode());
            logger.error("Response Body     : {}", responseBody);
        }

        return response;
    }
}