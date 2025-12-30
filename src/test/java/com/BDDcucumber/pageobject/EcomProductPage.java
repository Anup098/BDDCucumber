package com.BDDcucumber.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class EcomProductPage 
{

public WebDriver ldriver;
	
	public EcomProductPage(WebDriver rdriver)
	{
		
		ldriver=rdriver;
		PageFactory.initElements(rdriver,this);
	}
	
	  @FindBy(xpath = "//a[@title='Women']") WebElement women;
	  @FindBy(xpath = "//img[@title='Printed Chiffon Dress']") WebElement dress;
	  @FindBy(tagName = "select") WebElement size;
	  @FindBy(id = "add_to_cart") WebElement addToCart;
	
	  public void product()
	  {
		  women.click();
	  }
	  
	  public void SelectDress()
	  {
		  dress.click();
	  }
	  
	  public void DressSize()
	  {
		  Select sc=new Select(size);
		  sc.selectByIndex(2);
	  }
	  
	  public void AddToCart()
	  {
		  addToCart.click();
	  }
}
