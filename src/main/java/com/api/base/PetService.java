package com.api.base;

import io.restassured.response.Response;

public class PetService extends  BaseService{

    private static final String baseURL="https://petstore.swagger.io/v2";


    public Response getPetById (int  id)
    {
        return getById(baseURL,id,"/pet");
    }
}
