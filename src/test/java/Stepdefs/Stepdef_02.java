package Stepdefs;

import static org.testng.Assert.assertEquals;
import org.openqa.selenium.WebDriver;
import Hooks.DriverClass;
import POM_Package.PomFile2;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Stepdef_02 {
   
	private WebDriver driver;
	private	DriverClass dc;
	private PomFile2 pf2;
 
    
    public Stepdef_02(DriverClass dc) {
    	this.dc = dc;
    }

    
    @Given("Launch the WebPage")
    public void launch_the_web_page() {
   
        driver = dc.dr;
        pf2 = new PomFile2(driver);
        
    }
    
	@When("User search the product on the page {string}")
	public void user_search_the_product_on_the_page(String string) {
		
	    pf2.Search_Product(string);
	}

	@When("User click the product name  on that page {string}")
	public void user_click_the_product_name_on_that_page(String string) {
	    pf2.Click_Product(string);
	}

	@Then("Assert the first search product name with title {string}")
	public void assert_the_first_search_product_name_with_title(String string) throws InterruptedException {
	    boolean actual = pf2.Assert_Name(string);
	    pf2.Close_Browser();
	    assertEquals(actual, true);
	}
	
	@Then("Close the Webpage")
	public void close_the_webpage() {
	    pf2.Close_Browser();
	   
	}


}
