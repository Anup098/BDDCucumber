package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomSignIn 
{
	
public WebDriver ldriver;
	
	public EcomSignIn(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	@FindBy(className = "login") WebElement signIn;

    @FindBy(id = "email_create") WebElement emailCreate;

    @FindBy(css = "i.icon-user") WebElement createAccountBtn;

    public void signIn() 
    {
        signIn.click();
    }

    public void emailCreate(String email) 
    {
        emailCreate.sendKeys(email);
    }

    public void createAccountBtn() 
    {
        createAccountBtn.click();
    }

	
	
}
