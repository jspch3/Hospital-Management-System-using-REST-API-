package com.codegnan.exception;

public class InvalidPatientException extends RuntimeException{
	String msg;

	public InvalidPatientException(String msg) {
		super();
		this.msg = msg;
	}
	
	@Override
	public String getMessage() {
		return msg;
	}
}
