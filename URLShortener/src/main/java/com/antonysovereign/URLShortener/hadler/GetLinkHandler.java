package com.antonysovereign.URLShortener.hadler;

import java.io.IOException;
import java.io.OutputStream;

import com.antonysovereign.URLShortener.model.LinkModel;
import com.antonysovereign.URLShortener.service.LinkService;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class GetLinkHandler implements HttpHandler {
	private LinkService service;

	public GetLinkHandler(LinkService service) {
		this.service = service;
	}

	@Override
	public void handle(HttpExchange exchange) throws IOException {
		String path = exchange.getRequestURI().getPath().substring(1);
		String response = service.get(path).getOriginalUrl();
		System.out.println(response);
		exchange.sendResponseHeaders(200, response.length());
		OutputStream outputS = exchange.getResponseBody();
		outputS.write(response.getBytes());
		outputS.close();
		
	}

}
