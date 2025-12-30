package com.BDDcucumber.testrunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;



@RunWith(Cucumber.class)
@CucumberOptions
(
	features = "TestCaseFile",
	glue = "com.BDDcucumber.stepdefinition",
	dryRun = false,
	monochrome = true,
	plugin = {"pretty","html:target/mynewreport/rp.html"}
				
)














//@RunWith(Cucumber.class)
//@CucumberOptions
//(
//	features = "TestCaseFile",
//	glue = "com.BDDcucumber.stepdefinition",
//	dryRun = false,
//	tags = "@Negative or @Positive",
//	monochrome = true,
//	plugin = {"pretty","html:target/mynewreport/rp.html"}
//				
//)

public class Runner 
{
//	empty
}
