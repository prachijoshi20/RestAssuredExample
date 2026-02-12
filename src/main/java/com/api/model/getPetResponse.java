package com.api.model;

import java.util.List;

public class getPetResponse {
   private  int id;
   private String Name;
   private List<String> photoUrls;
   private String Status;
   private petCategoryResponse category;
   private List<petTagsResponse> tags;


    public  getPetResponse()
    {

    }

    public getPetResponse(int id, String name, List<String> photoUrls, String status, petCategoryResponse category, List<petTagsResponse> tags) {
        this.id = id;
        Name = name;
        this.photoUrls = photoUrls;
        Status = status;
        this.category = category;
        this.tags = tags;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return Name;
    }

    public List<String> getPhotoUrls() {
        return photoUrls;
    }

    public String getStatus() {
        return Status;
    }

    public petCategoryResponse getCategory() {
        return category;
    }

    public List<petTagsResponse> getTags() {
        return tags;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        Name = name;
    }

    public void setPhotoUrls(List<String> photoUrls) {
        this.photoUrls = photoUrls;
    }

    public void setStatus(String status) {
        Status = status;
    }

    public void setCategory(petCategoryResponse category) {
        this.category = category;
    }

    public void setTags(List<petTagsResponse> tags) {
        this.tags = tags;
    }
}
