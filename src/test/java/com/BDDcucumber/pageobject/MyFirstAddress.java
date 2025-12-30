package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyFirstAddress 
{

public WebDriver ldriver;
	
	public MyFirstAddress(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	 @FindBy(xpath = "//span[text()='Add my first address']") WebElement firstaddress;
	
	
	public void firstaddress()
	{
		firstaddress.click();
	}
	
	
}
