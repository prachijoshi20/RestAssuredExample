package com.api.model;

public class petCategoryResponse {
    private int id;
    private String name;

    public petCategoryResponse(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public petCategoryResponse()
    {

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}
