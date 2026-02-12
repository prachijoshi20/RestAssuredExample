package Com.pets;

import com.api.base.PetService;
import com.api.model.getPetResponse;
import com.api.model.petTagsResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetPet {

    @Test
    public void getPetById() {

       /* // Base URI
        RestAssured.baseURI = "https://petstore.swagger.io";

        // Send GET request and validate response
        given()
                .pathParam("petId", 5)
                .when()
                .get("/v2/pet/{petId}")
                .then()
                .statusCode(200)
                .body("id", equalTo(5));*/


        PetService petService=new PetService();
        Response response =petService.getPetById(5);
        Assert.assertEquals(response.getStatusCode(),200);
        getPetResponse getPetResponse=response.as(getPetResponse.class);
        Assert.assertEquals(getPetResponse.getId(),5,"verified id in resposne");
        Assert.assertNotNull(getPetResponse.getCategory().getName());
        List<petTagsResponse> tags = getPetResponse.getTags();

        Assert.assertEquals(tags.size(), 1);

        for (petTagsResponse tag : tags) {

            Assert.assertNotNull(tag.getName());
        }



    }
}
