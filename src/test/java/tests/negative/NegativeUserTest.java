package tests.negative;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import request.UserRequest;
import utils.JsonDataReader;

public class NegativeUserTest extends BaseTest {

    UserRequest userRequest =
            new UserRequest();

    @Test
    public void createUserWithoutName() {

        String body =
                JsonDataReader.readJson(
                        "src/test/resources/testdata/invalidUser.json"
                );

        Response response =
                userRequest.createUser(body);
        response.prettyPrint();

        Assert.assertEquals(
                response.statusCode(),
                400
        );
    }
}
