package tests;

import api.AgiTestApi.ClassBase;
import api.AgiTestUsuario.DogApiClient;
import io.qameta.allure.Description;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RandomBreedImageTest extends ClassBase {

    private final DogApiClient dogApiClient = new DogApiClient();

    @Test
    @Description("Valida status code 200")
    public void validaStatusCode200() {
        Response response = dogApiClient.getRandomImage();

        response.then()
                .statusCode(200);
    }

    @Test
    @Description("Valida Content Type Json")
    public void validaContentTypeJson() {
        Response response = dogApiClient.getRandomImage();

        response.then()
                .contentType(ContentType.JSON);
    }
}