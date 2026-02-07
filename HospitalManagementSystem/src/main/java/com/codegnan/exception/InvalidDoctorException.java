package com.codegnan.exception;

public class InvalidDoctorException extends RuntimeException{
	String msg;

	public InvalidDoctorException(String msg) {
		super();
		this.msg = msg;
	}
	
	@Override
	public String getMessage() {
		return msg;
	}
}
