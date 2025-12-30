package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class EcomAccountCreation 
{

    public WebDriver ldriver;
	
	public EcomAccountCreation(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	@FindBy(id = "id_gender1") WebElement id_gender1;
    @FindBy(id = "customer_firstname") WebElement customer_firstname;
    @FindBy(id = "customer_lastname") WebElement customer_lastname;
    @FindBy(id = "passwd") WebElement password;
    @FindBy(id = "days") WebElement days;
    @FindBy(id = "months") WebElement months;
    @FindBy(id = "years") WebElement years;
    @FindBy(id = "newsletter") WebElement newsletter;
    @FindBy(id = "submitAccount") WebElement submitAccount;
    
    public void gender()
    {
    	id_gender1.click();
    }
    
    public void Firstname(String firstName)
    {
    	customer_firstname.sendKeys(firstName);
    }
    
    public void Lastname(String Lastname)
    {
    	customer_lastname.sendKeys(Lastname);
    }
    
    public void password(String passwd)
    {
    	password.sendKeys(passwd);
    }
    
    public void days()
    {
    	Select s1=new Select(days);
    	s1.selectByValue("25");		
    }
    
    public void months()
    {
    	Select s2=new Select(months);
    	s2.selectByValue("6");
    }
    
    public void years()
    {
    	Select s3=new Select(years);
    	s3.selectByValue("2001");
    }
    
    public void Newsletter()
    {
    	newsletter.click();
    }
    
    public void submitAccount()
    {
    	submitAccount.click();
    }
	
}