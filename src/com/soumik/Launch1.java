package com.soumik;

import java.util.Scanner;

import com.soumik.exception.InvalidPhoneNumberException;
import com.soumik.utility.ValidatePhoneNumber;

public class Launch1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Welcome to Mobile Number Validation Program");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name first:");
		String name=sc.nextLine();
		System.out.println("Enter your Mobile number :");
		String number = sc.nextLine();
		System.out.println("Your entered name & phone number is "+ name+" "+number);
		ValidatePhoneNumber validate=new ValidatePhoneNumber();
		try {
		validate.validatePhoneNumber(number);
		
		}
		catch(InvalidPhoneNumberException e) {
			
			System.out.println("InvalidPhoneNumberException Occured.Phone number must contain only 10 digit");
		}
		
		finally {
			System.out.println("Thanks, visit again.");
		}

	}

}
