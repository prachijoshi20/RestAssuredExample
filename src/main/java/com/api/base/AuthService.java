package com.api.base;

import com.api.model.LloginRequest;
import io.restassured.response.Response;

public class AuthService extends BaseService{

    private static final String baseURL="http://64.227.160.186:8080/api/auth";

    public Response login (LloginRequest payload)
    {
        return postRequest(baseURL,payload,"/login");
    }
}
