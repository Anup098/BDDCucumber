package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EcomCheckoutPage 
{

public WebDriver ldriver;
	
	public EcomCheckoutPage(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	@FindBy(xpath = "//a[contains(@title,'Proceed to checkout')]") WebElement checkout;
	@FindBy(xpath = "//a[contains(@class,'standard-checkout')]") WebElement cartcheckout;
	@FindBy(name = "processAddress") WebElement addressCheckout;
    @FindBy(id = "cgv") WebElement terms;
    @FindBy(name = "processCarrier") WebElement shipping;
    @FindBy(className = "bankwire") WebElement bankWire;
    @FindBy(xpath = "//button[contains(@class,'button btn')]") WebElement confirm;
    
    public void checkout()
    {
    	checkout.click();
    }
    
    public void cartcheckout()
    {
    	cartcheckout.click();
    }
    
    public void AddressCheckout()
    {
    	addressCheckout.click();
    }
	
    public void Terms()
    {
    	terms.click();
    }
    public void Shipping()
    {
    	shipping.click();
    }
    
    public void BankWire()
    {
    	bankWire.click();
    }
    
    public void Confirm()
    {
    	confirm.click();
    }
	
}
