package tests.api;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import utils.LoggerUtils;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class OwnerApiTest {

    String baseUrl = "http://localhost:8080";

    @Test
    public void verifyCreateOwnerPageLoads() {

        given()
                .contentType(ContentType.JSON)
                .when()
                .get(baseUrl + "/owners/new")
                .then()
                .statusCode(200);
    }

    @Test
    public void verifyOwnersPageLoads() {

        LoggerUtils.info("Sending request to create owner API");

        given()
                .when()
                .get(baseUrl + "/owners")
                .then()
                .statusCode(200)
                .body(containsString("Owners"));

        LoggerUtils.info("Owner API response validated");
    }
}
