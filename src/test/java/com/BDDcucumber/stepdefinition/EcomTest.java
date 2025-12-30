package com.BDDcucumber.stepdefinition;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.BDDcucumber.pageobject.EcomAccountCreation;
import com.BDDcucumber.pageobject.EcomAddressPage;
import com.BDDcucumber.pageobject.EcomCheckoutPage;
import com.BDDcucumber.pageobject.EcomProductPage;
import com.BDDcucumber.pageobject.EcomSignIn;
import com.BDDcucumber.pageobject.MyFirstAddress;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class EcomTest  {

	public WebDriver driver;
//	public String randomEmail;
	
	@Given("user launch the browser")
	public void user_launch_the_browser() 
	{
	   driver=new ChromeDriver();
	   driver.manage().window().maximize();
	}

	@When("user open url {string}")
	public void user_open_url(String url) 
	{
	    driver.get(url);
	}

	@When("click SignPage and enter valid email id and next")
	public void click_sign_page_and_enter_valid_email_id_and_next() 
	{
		EcomSignIn si=new EcomSignIn(driver);
		si.signIn();
//		randomEmail = generateRandomEmail();   // from BaseClass
//		System.out.println("Generated Email: " + randomEmail);
		si.emailCreate("test" + System.currentTimeMillis() + "@gmail.com");
		si.createAccountBtn();
		
	}

	@When("fill the PersonalDetail and next")
	public void fill_the_personal_detail_and_next() 
	{
		EcomAccountCreation ec=new EcomAccountCreation(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    	ec.gender();
    	ec.Firstname("Anup");
    	ec.Lastname("Singh");
    	ec.password("tata@12345");
    	ec.days();
    	ec.months();
    	ec.years();
    	ec.Newsletter();
    	ec.submitAccount();

	}

	@Then("click Firstaddress")
	public void click_firstaddress() 
	{
		MyFirstAddress fa=new MyFirstAddress(driver);
		fa.firstaddress();
	}

	@Then("fill the Address")
	public void fill_the_address() 
	{
		EcomAddressPage ad=new EcomAddressPage(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    	ad.Company("Ducat");
    	ad.Address1("Test");
    	ad.Address2("Sector 16");
    	ad.City("Noida");
    	ad.state();
    	ad.Postcode("00000");
    	ad.phone("9887463890");
    	ad.Mobile("9887463899");
    	ad.alias("Nothing");
    	ad.save();
	}

	@Then("Select the Product")
	public void select_the_product() 
	{
		EcomProductPage pp=new EcomProductPage(driver);
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

    	pp.product();
    	pp.SelectDress();
    	pp.DressSize();
    	pp.AddToCart();
	}

	@Then("then click Chechout")
	public void then_click_chechout() 
	{
		EcomCheckoutPage cp=new EcomCheckoutPage(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));

		cp.checkout();
		cp.cartcheckout();
		cp.AddressCheckout();
		cp.Terms();
		cp.Shipping();
		cp.BankWire();
		cp.Confirm();

	}

	@Then("Page title should be {string}")
	public void page_title_should_be(String exptitle) 
	{
	    String actittle=driver.getTitle();
	    Assert.assertEquals(exptitle, actittle);
	}
}
