package com.api.base;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class BaseService {

   // private static final String baseURL="http://64.227.160.186:8080";
    private RequestSpecification requestSpecification;

    public BaseService()
    {

    }
    public Response postRequest(String baseURL,Object payload, String endpoint)
    {
       return   given().baseUri(baseURL).contentType(ContentType.JSON).body(payload).post(endpoint);
    }
    public Response getById(String baseURL,int Id, String endpoint)
    {
        return given().baseUri(baseURL).pathParams("Id", Id).when().get(endpoint+"/{Id}");
    }

    public Response putRequest(String baseURL,Object payload, String endpoint)
    {
        return given().baseUri(baseURL).contentType(ContentType.JSON).body(payload).put(endpoint);
    }
}

