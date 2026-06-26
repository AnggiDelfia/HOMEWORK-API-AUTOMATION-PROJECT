package tests.positive;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import request.UserRequest;
import utils.JsonDataReader;

public class PositiveUserTest extends BaseTest {

    UserRequest userRequest = new UserRequest();


    String userId;

    @Test(priority = 1)
    public void getAllUserTest() {

        Response response = userRequest.getAllUsers();

        response.then().log().all();

        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 2)
    public void createUserTest() {

        String body = JsonDataReader.readJson(
                "src/test/resources/testdata/createUser.json"
        );

        Response response = userRequest.createUser(body);

        response.then().log().all();

        int status = response.statusCode();

        System.out.println("STATUS = " + status);

        Assert.assertTrue(status == 200 || status == 201);


        userId = response.jsonPath().getString("data.id");

        if (userId == null || userId.isEmpty()) {
            userId = response.jsonPath().getString("id");
        }


        String nama = response.jsonPath().getString("data.nama");

        if (nama == null || nama.isEmpty()) {
            nama = response.jsonPath().getString("nama");
        }

        System.out.println("User ID = " + userId);
        System.out.println("Nama = " + nama);

        Assert.assertNotNull(userId);
        Assert.assertEquals(nama, "Anggi");
    }

    @Test(priority = 3, dependsOnMethods = "createUserTest")
    public void getSingleUserTest() {

        Response response = userRequest.getSingleUser(userId);

        response.then().log().all();

        Assert.assertEquals(response.statusCode(), 200);

        String id = response.jsonPath().getString("data.id");

        if (id == null || id.isEmpty()) {
            id = response.jsonPath().getString("id");
        }

        Assert.assertEquals(id, userId);
    }

    @Test(priority = 4, dependsOnMethods = "createUserTest")
    public void updateUserTest() {

        String body = """
            {
                "nama": "Update User"
            }
            """;

        Response response = userRequest.updateUser(userId, body);

        response.then().log().all();

        System.out.println("Status Code = " + response.statusCode());

        Assert.assertEquals(response.statusCode(), 200);

        String updatedName = response.jsonPath().getString("data.nama");

        if (updatedName == null || updatedName.isEmpty()) {
            updatedName = response.jsonPath().getString("nama");
        }

        Assert.assertEquals(updatedName, "Update User");
    }

    @Test(priority = 5, dependsOnMethods = "createUserTest")
    public void deleteUserTest() {

        Response response = userRequest.deleteUser(userId);

        response.then().log().all();

        int status = response.statusCode();

        System.out.println("Status Code = " + status);


        Assert.assertTrue(status == 200 || status == 204);
    }
}














