package tests;

import api.AgiTestApi.ClassBase;
import api.AgiTestUsuario.DogApiClient;
import io.qameta.allure.Description;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BreedImageTest extends ClassBase {

    private final DogApiClient dogApiClient = new DogApiClient();

    @Test
    @Description("Valida status code 200")
    public void validaStatusCode200() {
        Response response = dogApiClient.getImagesByBreed("hound");

        response.then()
                .statusCode(200);
    }

    @Test
    @Description("Valida Content Type Json")
    public void validaContentTypeJson() {
        Response response = dogApiClient.getImagesByBreed("bullterrier");

        response.then()
                .contentType(ContentType.JSON);
    }

    @Test
    @Description("Valida Status code raca inválida")
    public void retornoRacaInvalida() {
        Response response = dogApiClient.getImagesByBreed("saiyajin");

        Assertions.assertNotEquals(200, response.statusCode());


    }
}