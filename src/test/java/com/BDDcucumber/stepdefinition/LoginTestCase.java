package com.BDDcucumber.stepdefinition;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.BDDcucumber.pageobject.Login;
import com.BDDcucumber.pageobject.Logout;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class LoginTestCase 
{
	public WebDriver driver;
	public Login lg;
	public Logout lo;

	@Given("open chrome Browser")
	public void open_chrome_browser() 
	{
	    driver=new ChromeDriver();
	    driver.manage().window().maximize();
	    lg=new Login(driver);
	    lo=new Logout(driver);
	}

	@When("open url {string}")
	public void open_url(String url) 
	{
	    driver.get(url);
	}

	@When("enter username {string} password {string}")
	public void enter_username_password(String user, String pass) 
	{
	    lg.getUsername(user);
	    lg.getPassword(pass);
	}

	@When("click submit button")
	public void click_submit_button()
	{
	   lg.clicksubmit();
	   lo.loGout();
	}
	
	@Then("verify title {string}")
	public void verify_title(String exptitle) 
	{
	    String actitle=driver.getTitle();
	    Assert.assertEquals(exptitle, actitle);
	}
	
	@When("quit the browser")
	public void quit_the_browser() 
	{
	    driver.quit();
	}
	
}
