package tests;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.*;

public class PetStoreSteps {

    private Response response;

    @Given("the Pet Store API is available")
    public void thePetStoreAPIIsAvailable() {
        RestAssured.baseURI = "https://petstore.swagger.io/v2";
    }

    @When("I request pet with id {int}")
    public void iRequestPetWithId(int id) {
        response = given()
                .header("Accept", "application/json")
                .when()
                .get("/pet/" + id);
    }

    @When("I add a new pet with name {string} and status {string}")
    public void iAddANewPet(String name, String status) {
        String body = String.format("""
            {
                "name": "%s",
                "status": "%s",
                "photoUrls": ["https://example.com/photo.jpg"]
            }
            """, name, status);

        response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .post("/pet");
    }

    @When("I request all pets with status {string}")
    public void iRequestAllPetsWithStatus(String status) {
        response = given()
                .queryParam("status", status)
                .when()
                .get("/pet/findByStatus");
    }

    @When("I update pet with id {int} to status {string}")
    public void iUpdatePetStatus(int id, String status) {
        String body = String.format("""
            {
                "id": %d,
                "status": "%s",
                "photoUrls": ["https://example.com/photo.jpg"]
            }
            """, id, status);

        response = given()
                .header("Content-Type", "application/json")
                .body(body)
                .when()
                .put("/pet");
    }

    @When("I delete pet with id {int}")
    public void iDeletePetWithId(int id) {
        response = given()
                .when()
                .delete("/pet/" + id);
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int statusCode) {
        assertEquals(response.getStatusCode(), statusCode);
    }

    @Then("the pet id should be {int}")
    public void thePetIdShouldBe(int id) {
        assertEquals(response.jsonPath().getInt("id"), id);
    }

    @Then("the pet name should be {string}")
    public void thePetNameShouldBe(String name) {
        assertEquals(response.jsonPath().getString("name"), name);
    }

    @Then("the response should contain at least {int} pet")
    public void theResponseShouldContainAtLeastOnePet(int count) {
        assertTrue(response.jsonPath().getList("$").size() >= count);
    }
}
