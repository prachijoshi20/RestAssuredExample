package com.api.base;

import com.api.model.PetBase;
import io.restassured.response.Response;

public class PetService extends  BaseService{

    private static final String baseURL="https://petstore.swagger.io/v2";


    public Response getPetById (int  id)
    {
        return getById(baseURL,id,"/pet");
    }

    public Response updateExistingPet(int id, PetBase payload)
    {
        return putRequest(baseURL,payload,"/pet");
    }
}
