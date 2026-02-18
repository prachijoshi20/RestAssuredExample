package com.api.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PetCategoryResponse {
    private int id;
    private String name;

   /* public petCategoryResponse(int id, String name) {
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
    }*/
}
