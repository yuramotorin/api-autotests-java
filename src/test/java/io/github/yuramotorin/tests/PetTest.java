package io.github.yuramotorin.tests;
import io.github.yuramotorin.models.Pet;
import io.github.yuramotorin.models.PetStatus;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

class PetTest extends BaseTest {

    @Test
    void findAvailablePets() {
        Pet[] pets = given()
                .spec(spec)
                .queryParam("status", "available")
                .when()
                .get("/pet/findByStatus")
                .then()
                .log().all()
                .statusCode(200)
                .extract().as(Pet[].class);
        assertThat(pets).isNotEmpty();

        for (Pet pet : pets) {
            assertThat(pet.getStatus()).isEqualTo(PetStatus.AVAILABLE);
        }
    }
}