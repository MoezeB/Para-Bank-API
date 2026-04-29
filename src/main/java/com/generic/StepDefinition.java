package com.generic;

import java.util.HashMap;
import java.util.Map;

import org.testng.asserts.SoftAssert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class StepDefinition {

    RequestSpecification rqs;
    Response obj;
    JsonPath jp;

    // PRINT EVERYTHING- TEST CASES
    SoftAssert sas = new SoftAssert();

    @Given("Create a new request and add data test data \\(JSON)")
    public void create_a_new_request_and_add_data_test_data_json() {

        rqs = RestAssured.given();

        //add data in the request
        Map<String, Object> data = new HashMap<>();
        data.put("Name", "Moeze");
        data.put("Salary", 5000);
        data.put("City", "New York");

        //add data in the body
        rqs.body(data);
        rqs.header("Content-Type", "application/json");
    }

    /* =========================
       POSITIVE FLOW – STATIC DATA
       ========================= */

    @When("data is sent with Post method and URL")
    public void data_is_sent_with_post_method_and_url() {

        //send data with post() & get the response
        obj = rqs.post("https://httpbin.org/post");
        obj.prettyPrint();

        //>> needed to break Json with parser => JsonPath
        jp = obj.jsonPath();
    }

    @Then("check status code to be {int}")
    public void check_status_code_to_be(Integer int1) {

        // BASIC VALIDATIONS
        sas.assertEquals(String.valueOf(obj.statusCode()), String.valueOf(int1), "Status code mismatch");
    }

    @Then("check response time to be below {int}")
    public void check_response_time_to_be_below(Integer int1) {

        sas.assertTrue(obj.getTime() < int1, "Response time too high");
    }

    @Then("check response header Contain-Type == application\\/json")
    public void check_response_header_contain_type_application_json() {

        sas.assertTrue(obj.getHeader("Content-Type").toLowerCase()
                .contains("application/json"), "Content-Type is not JSON");
    }

    @Then("check for response body to contain key = Name")
    public void check_for_response_body_to_contain_key_name() {

        sas.assertNotNull(jp.get("json.Name"), "Name key missing");
    }

    @Then("check for response body to contain key = Salary")
    public void check_for_response_body_to_contain_key_salary() {

        sas.assertNotNull(jp.get("json.Salary"), "Salary key missing");
    }

    @Then("check for response body to contain value = Moeze")
    public void check_for_response_body_to_contain_value_moeze() {

    	sas.assertEquals(jp.get("json.Name"), "Moeze");
    }

    @Then("check for response body to contain value = {int}")
    public void check_for_response_body_to_contain_value(Integer int1) {

        // ✅ FIXED LINE
        sas.assertEquals(((Number) jp.get("json.Salary")).intValue(), int1.intValue());
        sas.assertAll();
    }

    /* =========================
       NEGATIVE FLOW – STATIC DATA
       ========================= */

    @Then("check status code to not be {int}")
    public void check_status_code_to_not_be(Integer int1) {

        sas.assertNotEquals(String.valueOf(obj.statusCode()), String.valueOf(int1), "Status code should not match");
    }

    @Then("check response time to not be above {int}")
    public void check_response_time_to_not_be_above(Integer int1) {

        sas.assertTrue(obj.getTime() <= int1, "Response time shouldn't be above limit");
    }

    @Then("check response header Contain-Type to not equal text")
    public void check_response_header_contain_type_to_not_equal_text() {

        sas.assertFalse(obj.getHeader("Content-Type").toLowerCase()
                .contains("text"), "Content-Type should not be text");
    }

    @Then("check for response body to not be null")
    public void check_for_response_body_to_not_be_null() {

        sas.assertNotNull(obj.getBody(), "Response body is null");
    }

    @Then("check for response body to not contain key = Address")
    public void check_for_response_body_to_not_contain_key_address() {

        sas.assertNull(jp.get("json.Address"), "Address should not exist");
    }

    @Then("check for response body to not contain key = DOB")
    public void check_for_response_body_to_not_contain_key_dob() {

        sas.assertNull(jp.get("json.DOB"), "DOB should not exist");
    }

    @Then("check for response body to not contain value = Adam")
    public void check_for_response_body_to_not_contain_value_adam() {

    	sas.assertNotEquals(jp.get("json.Name"), "Adam");
    }

    @Then("check for response body to not contain value = {int}")
    public void check_for_response_body_to_not_contain_value(Integer int1) {

        // ✅ FIXED LINE
        sas.assertNotEquals(((Number) jp.get("json.Salary")).intValue(), int1.intValue());
        sas.assertAll();
    }
}