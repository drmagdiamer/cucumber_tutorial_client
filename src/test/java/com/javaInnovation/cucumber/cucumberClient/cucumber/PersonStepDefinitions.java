package com.javaInnovation.cucumber.cucumberClient.cucumber;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import com.javaInnovation.cucumber.cucumberClient.model.PersonDao;
import com.javaInnovation.cucumber.cucumberClient.repository.PersonRepo;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class PersonStepDefinitions {

  //    @LocalServerPort
  //    private int port;

  @Autowired private PersonRepo personRepository;

  private Response response;
  private String endpoint;

  // Clear the DB before each scenario to prevent state leakage between tests
  @Before
  public void setup() {
    personRepository.deleteAll().block();
  }

  @Given("the {string} API is available")
  public void theApiIsAvailable(String apiName) {
    RestAssured.baseURI = "http://localhost:8021";
    endpoint = "/public/create";
  }

  @When("I send a POST request with name {string} and address {string}")
  public void iSendAPostRequest(String name, String address) {
    Map<String, String> requestBody = new HashMap<>();
    requestBody.put("name", name);
    requestBody.put("address", address);

    response =
        RestAssured.given().contentType(ContentType.JSON).body(requestBody).when().post(endpoint);
  }

  @Then("the response status code should be {int}")
  public void theResponseStatusCodeShouldBe(int statusCode) {
    response.then().statusCode(statusCode);
  }

  @Then("the response should contain the name {string}")
  public void theResponseShouldContainTheName(String expectedName) {
    response.then().body("name", equalTo(expectedName));
  }

  @Then("the person {string} should exist in the database with address {string}")
  public void thePersonShouldExistInTheDatabase(String name, String expectedAddress) {
    PersonDao personDao = personRepository.findByName(name).block();

    assertNotNull(personDao, "Person was not found in the database");
    assertEquals(expectedAddress, personDao.getAddress(), "Address in DB did not match");
  }

  @And("the response should have an id")
  public void theResponseShouldHaveAndId() {
    // Write code here that turns the phrase above into concrete actions
    response.then().body("id", notNullValue());
  }
}
