package com.api.tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.models.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.services.AuthService;

import io.restassured.response.Response;

public class LoginAPITest {

	@Test(description = "Verify is login API is working as expected.")
	public void loginTest() {
		LoginRequest loginObj = new LoginRequest("monika123","Monika@123");
		AuthService auth = new AuthService();
		Response response = auth.login(loginObj);
		//System.out.println(response.asPrettyString());
		LoginResponse loginResponse = response.as(LoginResponse.class);
		Assert.assertEquals(response.getStatusCode(), 200);
		Assert.assertEquals(loginResponse.getUsername(),loginObj.getUsername() );
	}
	
	
	
}
