package tests.negative;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import request.UserRequest;
import utils.JsonDataReader;

public class NegativeUserTest extends BaseTest {

    UserRequest userRequest = new UserRequest();

    @Test
    public void createUserWithoutName() {

        System.out.println("Working dir = " + System.getProperty("user.dir"));

        java.io.File file =
                new java.io.File("src/test/resources/testdata/InvalidUser.json");

        System.out.println("Absolute path = " + file.getAbsolutePath());
        System.out.println("Exists = " + file.exists());

        String body =
                JsonDataReader.readJson(
                        "InvalidUser.json"
                );

        Response response = userRequest.createUser(body);
        response.prettyPrint();

        Assert.assertEquals(response.statusCode(), 400);
    }
}