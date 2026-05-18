package com.demo.exception;

public class userexception extends RuntimeException{
	 private String exception;

	 public userexception() {
		 
	 }
	public userexception(String exception) {
		this.exception = exception;
	}

	public String getException() {
		return exception;
	}

	public void setException(String exception) {
		this.exception = exception;
	}

	@Override
	public String toString() {
		return "userexception [exception=" + exception + "]";
	}
	 
}
