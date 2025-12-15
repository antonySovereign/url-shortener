package com.antonysovereign.URLShortener;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.List;

import com.sun.net.httpserver.HttpServer;
import com.antonysovereign.URLShortener.hadler.GetLinkHandler;
import com.antonysovereign.URLShortener.hadler.ShortenLinkHandler;
import com.antonysovereign.URLShortener.model.LinkModel;
import com.antonysovereign.URLShortener.service.LinkService;

public class App {
	
	private static List<LinkModel> data;
	private static LinkService service;
	
    public static void main(String[] args) {
    	data = new ArrayList<LinkModel>();
    	data.add(new LinkModel("my_link", "/original_link1"));
    	service = new LinkService(data);
    	
    	try {
			HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
			
			server.createContext("/", new GetLinkHandler(service));
			
			server.createContext("/shorten", new ShortenLinkHandler(service));
			server.setExecutor(null);
			server.start();
			System.out.println("[Server started]");
		} catch (IOException e) {
			e.printStackTrace();
		}
    	
    }
}
