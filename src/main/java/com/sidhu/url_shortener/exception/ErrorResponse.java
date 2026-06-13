package com.sidhu.url_shortener.exception;

public class ErrorResponse {

	private int status;
    private String message;
	public int getStatus() {
		return status;
	}
	public String getMessage() {
		return message;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public ErrorResponse(int status, String message) {
		this.status = status;
		this.message = message;
	}
	
	
}
