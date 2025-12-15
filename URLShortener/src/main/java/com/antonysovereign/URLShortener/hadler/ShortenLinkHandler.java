package com.antonysovereign.URLShortener.hadler;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.Arrays;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import com.antonysovereign.URLShortener.model.LinkModel;
import com.antonysovereign.URLShortener.service.LinkService;
import com.antonysovereign.URLShortener.util.CreateLink;
import com.antonysovereign.URLShortener.util.URLValidator;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

public class ShortenLinkHandler implements HttpHandler {
	
	private LinkService service;
	
	public ShortenLinkHandler(LinkService service) {
		this.service = service;
	}
	
	@Override
	public void handle(HttpExchange exchange) throws IOException {
		
		InputStream inputStream = exchange.getRequestBody();
		BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
		String inputLine;
		StringBuilder data = new StringBuilder();
		while ( (inputLine = reader.readLine()) != null )  {
			data.append(inputLine);
		}
		
		String originalUrl = null;
		String response;
		
		try {
			Object o = new JSONParser().parse(data.toString());
			JSONObject jsonObj = (JSONObject) o;
			
			originalUrl = URLValidator.isValidURL((String) jsonObj.get("url")) ? (String) jsonObj.get("url") : null;
			
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		if (originalUrl != null) {
			String url = CreateLink.getLink();
			service.save(new LinkModel(url, originalUrl));
			response = url;
			exchange.sendResponseHeaders(200, response.length());
		} else {
			response = "Wrong url";
			exchange.sendResponseHeaders(403, response.length());
		}
		
		
		OutputStream outputS = exchange.getResponseBody();
		outputS.write(response.getBytes());
		outputS.close();
		
	}
}
