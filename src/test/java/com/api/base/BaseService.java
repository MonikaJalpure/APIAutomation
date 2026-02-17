package com.api.base;

import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import io.restassured.response.Response;

public abstract class BaseService {
	private static final String BASE_URI = "http://64.227.160.186:8080";
	private RequestSpecification rs;
	
	public BaseService(){
		rs = given().baseUri(BASE_URI);
	}
	
	public Response postRequest(Object payload, String endpoint) {
		return rs.contentType("application/json").body(payload).post(endpoint);
	}
	
	public Response getRequest(String endpoint) {
		return rs.get(endpoint);
	}
	
}
