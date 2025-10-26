package tests;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import utils.PayloadUtil;

public class UserCRUDTest extends BaseTest {

    String username = "RiteshUser";

    @Test(priority = 1)
    public void createUser() {
        Response response = given()
                .header("Content-Type", "application/json")
                .body(PayloadUtil.createUserPayload(username))
        .when()
                .post("/user")
        .then()
                .statusCode(200)
                .extract().response();

        Assert.assertEquals(response.jsonPath().getString("message"), "101");
    }

    @Test(priority = 2)
    public void getUser() {
        given()
                .pathParam("username", username)
        .when()
                .get("/user/{username}")
        .then()
                .statusCode(200)
                .body("username", equalTo(username));
    }

    @Test(priority = 3)
    public void updateUser() {
        String updatedPayload = PayloadUtil.createUserPayload(username);
        given()
                .header("Content-Type", "application/json")
                .body(updatedPayload)
                .pathParam("username", username)
        .when()
                .put("/user/{username}")
        .then()
                .statusCode(200)
                .body("message", equalTo("101"));
    }

    @Test(priority = 4)
    public void deleteUser() {
        given()
                .pathParam("username", username)
        .when()
                .delete("/user/{username}")
        .then()
                .statusCode(200)
                .body("message", equalTo(username));
    }
}
