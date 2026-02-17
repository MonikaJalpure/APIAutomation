package com.api.services;

import java.util.HashMap;
import java.util.LinkedHashMap;

import com.api.base.BaseService;
import com.api.models.request.LoginRequest;
import com.api.models.request.SignUpRequest;

import io.restassured.response.Response;

public class AuthService extends BaseService {
	private final static String  BASE_PATH = "/api/auth/";
	
	public Response login(LoginRequest payload) {
		return postRequest(payload, BASE_PATH + "login");
	}
	
	public Response signUP(SignUpRequest payload) {
		return postRequest(payload, BASE_PATH + "signup");
	}
	
	public Response forgotPassword(String emailAdress) {
		HashMap<String, String> payload = new HashMap<>();
		payload.put("email", emailAdress);
		return postRequest(payload, BASE_PATH + "forgot-password");
	}
	
	public Response restPassword(String token, String newPassword, String confirmPassword){
		LinkedHashMap<String, String> payload = new LinkedHashMap<>();
		payload.put("token", token);
		payload.put("newPassword", newPassword);
		payload.put("confirmPassword", confirmPassword);
		System.out.println(payload);
		return postRequest(payload, BASE_PATH + "reset-password");
	}
}
