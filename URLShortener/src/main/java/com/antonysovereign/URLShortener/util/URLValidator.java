package com.antonysovereign.URLShortener.util;

import java.net.MalformedURLException;
import java.net.URL;

public class URLValidator {
	public static boolean isValidURL(String url) {
		try {
			new URL(url);
			return true;
		} catch (MalformedURLException e) {
			return false;
		}
	}
}
