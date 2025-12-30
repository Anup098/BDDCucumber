package com.BDDcucumber.Randommail;

public class randomEmail 
{
		public String generateRandomEmail() 
		{
			return "testuser" + System.currentTimeMillis() + "@gmail.com";
		}
		
	}
