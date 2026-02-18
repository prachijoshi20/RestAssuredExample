package Com.pets;

import com.api.base.PetService;
import com.api.model.PetBase;
import com.api.model.PetCategoryResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdatePetTest {


    @Test
    public void verifyUpdatePet()
    {
        //Verify pet exists
        PetService petService=new PetService();
        Response response =petService.getPetById(5);
        Assert.assertEquals(response.getStatusCode(),200);

        //Update pet

        PetBase payload=PetBase.builder()
                .id(5)
                .Name("updateName")
                .category(PetCategoryResponse.builder()
                        .name("UpdateCategory").build())
                .build();
        Response updatePetResponse=petService.updateExistingPet(5,payload);
        Assert.assertEquals(updatePetResponse.statusCode(),200);
        //verify updated details


        Response getResponse =petService.getPetById(5);
        Assert.assertEquals(getResponse.getStatusCode(),200);
        PetBase myResponse=getResponse.as(PetBase.class);
        Assert.assertEquals(myResponse.getId(),5);
        Assert.assertEquals(myResponse.getName(),"updateName");
        Assert.assertEquals(myResponse.getCategory().getName(),"UpdateCategory");
    }
}
