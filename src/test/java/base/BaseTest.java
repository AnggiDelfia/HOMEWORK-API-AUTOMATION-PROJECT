package base;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeSuite;
import request.AuthRequest;
import utils.ConfigReader;

public class BaseTest {

    protected static String token;

    @BeforeSuite
    public void setup() {

        RestAssured.baseURI =
                ConfigReader.getProperty("base.url");

        login();
    }

    private void login() {

        String body = """
                {
                  "email":"anggidelfia7@gmail.com",
                  "password":"Anggidelfia7"
                }
                """;

        AuthRequest authRequest =
                new AuthRequest();

        Response response =
                authRequest.login(body);

        response.then().log().all();

        token =
                response.jsonPath()
                        .getString("data.token");

        System.out.println(
                "TOKEN = " + token
        );
    }
}
