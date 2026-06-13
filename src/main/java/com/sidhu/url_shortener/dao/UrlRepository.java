package com.sidhu.url_shortener.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;


import com.sidhu.url_shortener.model.UrlMapping;

public interface UrlRepository extends JpaRepository<UrlMapping , Long> {
	
	Optional<UrlMapping> findByShortCode(String shortCode);

}
