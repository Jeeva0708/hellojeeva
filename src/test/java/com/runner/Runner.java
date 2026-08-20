package com.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/resources", 
				 glue = "com.stepdefinitions"
//				 ,
//				 plugin = { "pretty", 
//						 	"html:target/cucumber-reports/cucumber.html"
////						   , 
//						 	"json:target/cucumber-reports/Cucumber.json",
//							"junit:target/cucumber-reports/Cucumber.xml" 
//						 	}
//, 
//				 monochrome = true,  
//				 publish = true, 
//				 dryRun = true, 
//				 tags = "@login"
)

public class Runner {

	
}
