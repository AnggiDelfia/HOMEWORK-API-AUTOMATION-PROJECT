package request;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class AuthRequest {

    public Response login(String body) {

        return given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/api/auth/login");
    }
}