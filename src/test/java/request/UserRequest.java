package request;

import base.BaseTest;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserRequest extends BaseTest {

    public Response getAllUsers() {

        return given()
                .header("Authorization", "Bearer " + token)
                .when()
                .get("/api/siswa");
    }

    public Response getSingleUser(String id) {

        return given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
                .when()
                .get("/api/siswa/{id}");
    }

    public Response createUser(String body) {

        return given()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/api/siswa");
    }

    public Response updateUser(String id, String body) {

        return given()
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
                .body(body)
                .when()
                .put("/api/siswa/{id}");
    }

    public Response deleteUser(String id) {

        return given()
                .header("Authorization", "Bearer " + token)
                .pathParam("id", id)
                .when()
                .delete("/api/siswa/{id}");
    }

}


















