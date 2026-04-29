package com.testrun;

import java.util.HashMap;
import java.util.Map;

import org.testng.asserts.SoftAssert;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BasicAPITest {
	
	public void getFunction() {
		//request>> catch response
		// int a = 10
		
		Response obj = RestAssured.get("https://httpbin.org/get");
		// Test cases
		obj.statusCode();
		obj.time();
		obj.body(); //not null, check test data
		obj.headers();//JSON
		
	}
	
	public void putFunction() {
		//request>> catch response
		// int a = 10
		
		Response obj = RestAssured.put("https://httpbin.org/put");
		// Test cases
		obj.statusCode();
		obj.time();
		obj.body(); //not null, check test data
		obj.headers();//JSON
		
	}
	
	public void postFunction() {

	    RequestSpecification rqs = RestAssured.given();

	    //add data in the request
	    Map<String, Object> data = new HashMap<>();
	    data.put("Name", "Moeze");
	    data.put("Salary", 5000);
	    data.put("City", "New York");

	    //add data in the body
	    rqs.body(data);
	    rqs.header("Content-Type","application/json");

	    //send data with post() & get the response
	    Response obj = rqs.post("https://httpbin.org/post");

	    // PRINT EVERYTHING- TEST CASES
	    SoftAssert sas = new SoftAssert();

	    // BASIC VALIDATIONS
	    sas.assertTrue(obj.statusCode() == 200, "Status code is not 200");
	    sas.assertTrue(obj.getTime() < 2000, "Response time too high");
	    sas.assertNotNull(obj.getBody(), "Response body is null");
	    sas.assertTrue(obj.getHeader("Content-Type").toLowerCase()
	    .contains("application/json"),"Content-Type is not JSON");

	    System.out.println("Status Code: " + obj.getStatusCode());
	    System.out.println("Response Time: " + obj.getTime());
	    System.out.println("Response Header: " + obj.getHeader("Content-Type"));
	    System.out.println("Response Body: ");
	    System.out.println();
	    System.out.println(obj.asString());

	    //>> needed to break Json with parser => JsonPath
	    JsonPath jp = obj.jsonPath();

	    // DATA VALIDATION (THIS is your real test case)
	    sas.assertEquals(jp.get("json.Name"), "Moeze");
	    //sas.assertEquals(String.valueOf(jp.get("json.Salary")), "5000");
	    sas.assertEquals(((Number) jp.get("json.Salary")).intValue(), 5000);
	    
	    sas.assertAll();
	}
	
	public void deleteFunction() {
		//request>> catch response
		// int a = 10
		
		Response obj = RestAssured.delete("https://httpbin.org/delete");
		// Test cases
		obj.statusCode();
		obj.time();
		obj.body(); //not null, check test data
		obj.headers();//JSON
	
	}
	
	public static void main(String[] args) {
		
		BasicAPITest obj = new BasicAPITest();
		obj.postFunction();
	}
}


	