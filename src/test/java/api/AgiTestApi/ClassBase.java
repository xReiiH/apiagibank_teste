package api.AgiTestApi;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class ClassBase {

    protected static RequestSpecification request;

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://dog.ceo/api";

        request = RestAssured
                .given()
                .header("Content-Type", "application/json");
    }
}