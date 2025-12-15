package com.antonysovereign.URLShortener.repository;

import java.util.List;

import com.antonysovereign.URLShortener.model.LinkModel;

public interface LinkRepository {
	public void save(LinkModel link);
	public LinkModel get(String url);
	public List<LinkModel> getAll();
}
