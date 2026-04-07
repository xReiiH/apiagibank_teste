package api.AgiTestUsuario;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class DogApiClient {

    private static final String BASE_PATH = "/";

    public Response getAllBreeds() {
        return given()
                .basePath(BASE_PATH)
                .when()
                .get("breeds/list/all");
    }

    public Response getImagesByBreed(String breed) {
        return given()
                .basePath(BASE_PATH)
                .pathParam("breed", breed)
                .when()
                .get("breed/{breed}/images");
    }

    public Response getRandomImage() {
        return given()
                .basePath(BASE_PATH)
                .when()
                .get("breeds/image/random");
    }
}