package com.antonysovereign.URLShortener.util;

import java.security.SecureRandom;
import java.util.Base64;

public class CreateLink {
	public static String getLink() {
		SecureRandom secureRandom = new SecureRandom();
		byte[] tokenBytes = new byte[10];
		secureRandom.nextBytes(tokenBytes);
		
		String token = Base64.getUrlEncoder().withoutPadding().encodeToString(tokenBytes);
		if (token.length() > 10) {
			return token.substring(0, 10);
		}
		
		return token;
	}
}
