package Com.api.test;

import com.api.base.AuthService;
import com.api.model.loginRequest;
import com.api.model.loginResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginAPITest {

    @Test
    public void Validlogin() throws Exception
    {
        loginRequest request= new loginRequest("testprachi","test1234");

        AuthService authService=new AuthService();
        Response resp= authService.login(request);
        //System.out.println(resp.prettyPrint());
        Assert.assertEquals(resp.getStatusCode(),200);
        loginResponse loginResponse=resp.as(loginResponse.class);
        Assert.assertNotNull(loginResponse.getToken());
        Assert.assertEquals(loginResponse.getEmail(),"testprachi@test.com");

        //2nd API
        loginRequest request1= new loginRequest("testprachi","test1234");
        AuthService authServic1e=new AuthService();
        Response resp1= authService.login(request);
        //System.out.println(resp1.prettyPrint());
        Assert.assertEquals(resp1.getStatusCode(),200);
        loginResponse loginResponse1=resp.as(loginResponse.class);

        //compare 2 json
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode node1 = objectMapper.readTree(resp.asString());
        JsonNode node2 = objectMapper.readTree(resp1.asString());

        ((ObjectNode) node1).remove("token");
        ((ObjectNode) node2).remove("token");

    System.out.println(node1.toPrettyString());
        Assert.assertEquals(node1,node2,"Comapred 2 login responses");


    }
}
