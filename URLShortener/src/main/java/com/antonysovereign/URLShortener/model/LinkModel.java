package com.antonysovereign.URLShortener.model;

public class LinkModel {
//	private Long id;
	private String url;
	private String originalUrl;
	
	public LinkModel(String url, String originalUrl) {
		this.url = url;
		this.originalUrl = originalUrl;
	}

	public String getUrl() {
		return url;
	}

	public String getOriginalUrl() {
		return originalUrl;
	}
}
