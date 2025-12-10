package Stepdefs;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.WebDriver;

import Hooks.DriverClass;
import POM_Package.PomFile1;
import Utilites.Common_Methods;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdef_01 {
	   
	    private final DriverClass dc;
	    private  WebDriver driver;
	    private  PomFile1 pf1;
	    
	    
	    public Stepdef_01(DriverClass dc) {
	    	this.dc = dc;
	    }

		@Given("Launch the Browser")
		public void launch_the_browser() {
			
			driver = dc.dr;
			pf1 = new PomFile1(driver);
		}
	
		@When("User click the today's deal options")
		public void user_click_the_today_s_deal_options() {
		     pf1.Click_Todaydeals();
		}
	
		@Then("Assert the today's deal page by title")
		public void assert_the_today_s_deal_page_by_title() throws InterruptedException {
		   boolean actual = pf1.Assert_DealsPage();
		   assertEquals(actual, true);
		}
	
		@When("User click the first product in today's deal page")
		public void user_click_the_first_product_in_today_s_deal_page() throws InterruptedException {
		   pf1.Click_Product1();
		}
	
		@Then("Assert the product name")
		public void assert_the_product_name() {
		  boolean actual = pf1.Assert_Product1();
		  assertEquals(actual, true);
		}
	
		@When("User Navigate back to the today's deal")
		public void navigate_back_to_the_today_s_deal() {
		  pf1.Navigate_Back();
		}
	
		@When("User click the next product in today's deal page")
		public void user_click_the_next_product_in_today_s_deal_page() throws InterruptedException {
		  pf1.Click_Product2();
		}
	
		@Then("Assert that product name")
		public void assert_that_product_name() {
		   boolean actual = pf1.Assert_Product2();
		   assertEquals(actual, true);
		}
	
		@Then("close the Browser")
		public void close_the_browser() {
		  pf1.Close_Browser();
		}

}
