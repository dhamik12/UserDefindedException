package com.soumik.utility;

import com.soumik.exception.InvalidPhoneNumberException;

public class ValidatePhoneNumber {
	
	public boolean status=false;
	
	public void validatePhoneNumber(String phNumber) throws InvalidPhoneNumberException 
	{
		
	if(phNumber.length()!=10) {
		
		InvalidPhoneNumberException phException = new InvalidPhoneNumberException("Invalid Phone Number");
		phException.getMessage();
		throw phException;
	
	
	}
		
		
	else {
	
		System.out.println("Number contains 10 digits, so we are good.");
	
	}
		
		
	

	}
}

