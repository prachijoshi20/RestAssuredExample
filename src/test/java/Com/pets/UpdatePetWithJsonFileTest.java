package Com.pets;

import com.api.base.PetService;
import com.api.model.PetBase;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class UpdatePetWithJsonFileTest {

    @Test
    public void testWithJsonFile() throws IOException {

        ObjectMapper mapper = new ObjectMapper();
        PetBase pet = mapper.readValue(new File("src/test/resources/payloads/updatePet.json"), PetBase.class);
        pet.setName("petNameUpdated");
        pet.setId(5);


        PetService petService=new PetService();
        Response updatePetResponse=petService.updateExistingPet(5,pet);
        Assert.assertEquals(updatePetResponse.statusCode(),200);

        //verify with get
        Response getResponse =petService.getPetById(5);
        Assert.assertEquals(getResponse.getStatusCode(),200);
        PetBase myResponse=getResponse.as(PetBase.class);
        Assert.assertEquals(myResponse.getId(),5);
        Assert.assertEquals(myResponse.getName(),"petNameUpdated");


    }
}
