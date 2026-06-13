package com.sidhu.url_shortener.service;

import org.springframework.stereotype.Service;

import com.sidhu.url_shortener.model.UrlMapping;

@Service
public interface UrlService {
   
	UrlMapping createshorturl(String originalUrl);
	 String getOriginalUrl(String shortCode);
    UrlMapping getAnalytics(String shortCode);
}
