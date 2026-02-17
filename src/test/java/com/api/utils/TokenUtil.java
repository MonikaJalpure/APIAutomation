package com.api.utils;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.mail.MessagingException;

public class TokenUtil {
	
	public static String extractToken() throws MessagingException, IOException, InterruptedException {
		Pattern pattern = Pattern.compile("token=([A-Za-z0-9-_]+)");
		Matcher matcher = pattern.matcher(EmailUtil.readEmail());

		String token = null;
		if (matcher.find()) {
		    token = matcher.group(1);
		}

		System.out.println("Extracted Token: " + token);
		return token;
	}
}
