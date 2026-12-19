package com.omrBrach.stepdefinition;

import org.junit.Assert;

import com.omrBrach.postmanBasicAuthLogin.PostmanBasicAuthLogin_Output_Pojo;
import com.omrBrach.utility.BaseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;




public class TC001_LoginStep extends BaseClass {
	
	
	Response response;

	public static String logtoken;




	@Given("User adds required login headers")

	public void userAddsRequiredLoginHeaders() {

	initRestAssured();

	addHeader("accept", "application/json");

	}




	@When("User adds basic authentication for login")

	public void userAddsBasicAuthenticationForLogin() {

	addBasicAuth("greenstechchennaiomr@gmail.com", "Pl@y4Data");




	}




	@When("User sends {string} request to the login endpoint")

	public void userSendsRequestToTheLoginEndpoint(String type) {

	response = sendRequest(type, "https://omrbranch.com/api/postmanBasicAuthLogin");

	}




	@Then("User should verify the status code is {int}")

	public void userShouldVerifyTheStatusCodeIs(int expStatusCode) {

	int actStatusCode = getStatusCode(response);

	Assert.assertEquals("Verify status Code", expStatusCode, actStatusCode);

	}




	@Then("User should verify the login response body contains firstName {string} and save the logtoken")

	public void userShouldVerifyTheLoginResponseBodyContainsFirstNameAndSaveTheLogtoken(String expFirstName) {

	PostmanBasicAuthLogin_Output_Pojo postmanBasicAuthlogin_Output_Pojo = response

	.as(PostmanBasicAuthLogin_Output_Pojo.class);

	String actFirst_name = postmanBasicAuthlogin_Output_Pojo.getData().getFirst_name();

	Assert.assertEquals("Verify first name for login Endpoint", expFirstName, actFirst_name);

	logtoken = postmanBasicAuthlogin_Output_Pojo.getData().getLogtoken();




	}
}
