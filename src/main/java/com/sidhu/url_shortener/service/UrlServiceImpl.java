package com.sidhu.url_shortener.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sidhu.url_shortener.dao.UrlRepository;
import com.sidhu.url_shortener.model.UrlMapping;
import com.sidhu.url_shortener.util.ShortCodeGenerator;
import com.sidhu.url_shortener.exception.DomainResolvable_exception;
import com.sidhu.url_shortener.exception.Invalidurl_exception;
import com.sidhu.url_shortener.exception.SelfDomain_exception;
import com.sidhu.url_shortener.exception.ShortCodeNotFoundException;
import com.sidhu.url_shortener.util.UrlValidator;
@Service
public class UrlServiceImpl implements UrlService{
    @Autowired
    private UrlRepository urlRepository;
	@Override
	public UrlMapping createshorturl(String originalUrl) {
		// TODO Auto-generated method stub
		System.out.println("Received URL : " + originalUrl);
		if (!UrlValidator.isValidUrl(originalUrl)) {
		    throw new Invalidurl_exception("Invalid URL");
		}
		System.out.println("URL structure validation successful");
		if (UrlValidator.isOwnDomain(originalUrl, "localhost")) {
		    throw new SelfDomain_exception("Cannot shorten application URL");
		}
		System.out.println("Self-domain validation successful");

		if (!UrlValidator.isDomainResolvable(originalUrl)) {
		    throw new DomainResolvable_exception("no domain exsits");
		}
		System.out.println("domain exsists successful");
		/*
		 * if (!UrlValidator.isReachable(originalUrl)) { throw new
		 * RuntimeException("URL is not reachable"); }
		 * System.out.println("URL is reachable");
		 */
		UrlMapping url = new UrlMapping();

	    url.setOrignalurl(originalUrl);
	    url.setClickcount(0L);
	    url.setCreatedAt(LocalDateTime.now());

	    url = urlRepository.save(url);
	    System.out.println("Generated Database ID : " + url.getId());
	    String code =
	            ShortCodeGenerator.generate(url.getId());
	    System.out.println("Generated Short Code : " + code);
	    url.setShortcode(code);

	    url = urlRepository.save(url);
	    System.out.println("URL saved successfully");
	    System.out.println(url);
	    return url;
		
	}

	@Override
	public String getOriginalUrl(String shortCode) {
		UrlMapping url = urlRepository
	            .findByShortCode(shortCode)
	            .orElseThrow(() -> new ShortCodeNotFoundException("Short code not found"));

	    url.setClickcount(url.getClickcount() + 1);

	    urlRepository.save(url);

	    return url.getOrignalurl();
	}

	@Override
	public UrlMapping getAnalytics(String shortCode) {
		UrlMapping url = urlRepository
	            .findByShortCode(shortCode)
	            .orElseThrow(() ->
	                    new ShortCodeNotFoundException("Short code not found"));

	    return url;

	}

}
