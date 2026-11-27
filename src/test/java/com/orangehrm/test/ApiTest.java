package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.utilities.ApiUtility;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

import io.restassured.response.Response;

public class ApiTest {
	
	@Test
	public void verifyGetUserAPI() {
		
		SoftAssert softAssert = new SoftAssert();
		
		//Step 1: Define API EndPoint
		String endPoint ="https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep("API Endpoint: "+endPoint);
		
		//Step 2: Send Get Request
		ExtentManager.logStep("Sending get Request to the API");
		Response response = ApiUtility.sendGetRequest(endPoint);
		
		//Step 3: Validate Status Code
		ExtentManager.logStep("Validating API response status code");
		boolean  isStatusCodeValid= ApiUtility.validateStatusCode(response, 200);
		
		softAssert.assertTrue(isStatusCodeValid,"Status code is not as Expected");
		
		if(isStatusCodeValid) {
			ExtentManager.logStepValidationforAPI("Status Code Validation Passed!");
		}
		else
		{
			ExtentManager.logFailureAPI("Status Code Validation Failed!");
		}
		
		//Step 4: Validate username
		ExtentManager.logStep("Validating response body for username");
		String userName = ApiUtility.getJsonValue(response, "username");
		boolean isUserNameValid = "Bret".equals(userName);
		softAssert.assertTrue(isUserNameValid,"Username is not valid");
		if(isUserNameValid) {
			ExtentManager.logStepValidationforAPI("Username Validation Passed");
		}else {
			ExtentManager.logFailureAPI("Username Validation Failed!");
		}
		
		//Step 4: Validate email
		ExtentManager.logStep("Validating response body for email");
		String userEmail = ApiUtility.getJsonValue(response, "email");
		boolean isEmailValid = "Sincere@april.biz".equals(userEmail);
		softAssert.assertTrue(isEmailValid,"Email is not valid");
		if(isEmailValid) {
			ExtentManager.logStepValidationforAPI("Email Validation Passed");
		}else {
			ExtentManager.logFailureAPI("Email Validation Failed!");
		}
		
		softAssert.assertAll();
		
	}

}
