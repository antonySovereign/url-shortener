package com.antonysovereign.URLShortener.service;

import java.util.List;

import com.antonysovereign.URLShortener.model.LinkModel;
import com.antonysovereign.URLShortener.repository.LinkRepository;

public class LinkService implements LinkRepository {
	
	private List<LinkModel> data;

	public LinkService(List<LinkModel> data) {
		this.data = data;
	}

	@Override
	public void save(LinkModel link) {
		data.add(link);
		
	}

	@Override
	public LinkModel get(String url) {
		for (LinkModel link : data) {
			if (link.getUrl().equals(url)) return link;
		}
		return null;
	}

	@Override
	public List<LinkModel> getAll() {
		return data;
	}

}
