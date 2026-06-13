package com.sidhu.url_shortener.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sidhu.url_shortener.model.UrlMapping;
import com.sidhu.url_shortener.service.UrlService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
@RequestMapping("/api")
public class UrlController {
  @Autowired
  private UrlService urlservice;
  
  @PostMapping("/shorten")
  public UrlMapping shorten(@RequestParam String url) {
      //TODO: process POST request
      
      return urlservice.createshorturl(url);
  }
  @GetMapping("/{code}")
  public ResponseEntity<Void> redirect(
          @PathVariable String code) {

      String originalUrl = urlservice.getOriginalUrl(code);

      return ResponseEntity.status(302)
              .location(URI.create(originalUrl))
              .build();
  }
  @GetMapping("/analytics/{code}")
  public UrlMapping getAnalytics(
          @PathVariable String code) {

      return urlservice.getAnalytics(code);

  }

}
