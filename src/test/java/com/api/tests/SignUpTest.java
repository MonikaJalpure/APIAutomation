package com.api.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.models.request.SignUpRequest;
import com.api.models.response.LoginResponse;
import com.api.services.AuthService;

import io.restassured.response.Response;

public class SignUpTest {
	
	@Test(description = "Verify user able to create a account succesfully")
	public void validSignUP() {
		SignUpRequest signObj = new SignUpRequest.Builder().username("Moonlight76")
				.password("Moonlight123").email("test@gmail.com").firstName("Moonlight").lastName("Sunlight").mobileNumber("7890675488").build();
		AuthService authObj = new AuthService();
		Response response = authObj.signUP(signObj);
		Assert.assertEquals(response.getStatusCode(), 201);
		//Assert.assertEquals(loginResponse.getUsername(),signObj.getUsername() );
		
	}

}
