package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class EcomAddressPage 
{

public WebDriver ldriver;
	
	public EcomAddressPage(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	    @FindBy(id = "company") WebElement company;
	    @FindBy(name = "address1") WebElement address1;
	    @FindBy(name = "address2") WebElement address2;
	    @FindBy(id = "city") WebElement city;
	    @FindBy(id = "id_state") WebElement state;
	    @FindBy(id = "postcode") WebElement postcode;
	    @FindBy(id = "phone") WebElement phone;
	    @FindBy(id = "phone_mobile") WebElement mobile;
	    @FindBy(id = "alias") WebElement alias;
	    @FindBy(name = "submitAddress") WebElement save;
	
	    public void Company(String Company)
	    {
	    	company.sendKeys(Company);
	    }
	    
	    public void Address1(String Address1)
	    {
	    	address1.sendKeys(Address1);
	    }
	    
	    public void Address2(String Address2)
	    {
	    	address1.sendKeys(Address2);
	    } 
	    
	    public void City(String City)
	    {
	    	city.sendKeys(City);
	    }
	    
	    public void state()
	    {
	    	Select s4=new Select(state);
	    	s4.selectByValue("14");
	    }
	    
	    public void Postcode(String Postcode)
	    {
	    	postcode.sendKeys(Postcode);
	    }
	    
	    public void phone(String Phone)
	    {
	    	phone.sendKeys(Phone);
	    }
	    
	    public void Mobile(String Mobile)
	    {
	    	mobile.sendKeys(Mobile);
	    }
	    
	    public void alias(String Alias)
	    {
	    	alias.sendKeys(Alias);
	    }
	    
	    public void save()
	    {
	    	save.click();
	    }
	    
}
