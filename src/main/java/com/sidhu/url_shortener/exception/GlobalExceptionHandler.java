package com.sidhu.url_shortener.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;



@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(ShortCodeNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleShortCodeNotFound(
	        ShortCodeNotFoundException ex) {

	    ErrorResponse error =
	            new ErrorResponse(404, ex.getMessage());

	    return ResponseEntity.status(404)
	            .body(error);
	}
}
