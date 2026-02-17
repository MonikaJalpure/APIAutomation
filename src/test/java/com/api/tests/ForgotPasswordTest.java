package com.api.tests;

import java.io.IOException;
import java.time.LocalDateTime;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.api.services.AuthService;
import com.api.utils.TokenUtil;

import io.restassured.response.Response;
import jakarta.mail.MessagingException;

public class ForgotPasswordTest {
	
	@Test(description = "Verify user able to do forgot password.")
	public void forgotPassword() {
		AuthService authObj = new AuthService();
		Response response = authObj.forgotPassword("monikasjalpure@gmail.com");
		Assert.assertEquals(response.statusCode(), 200);
		System.out.println("Forgot password triggered at: " + LocalDateTime.now());
	}
	
	@Test(description = "Reset password", dependsOnMethods = "forgotPassword")
	public void resetPassword() throws MessagingException, IOException, InterruptedException {
		AuthService authObj = new AuthService();
		System.out.println("Forgot password read at: " + LocalDateTime.now());
		Response response = authObj.restPassword(TokenUtil.extractToken(), "Monika@123", "Monika@123");
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	
}
