package POM_Package;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PomFile2 {
	
	private final WebDriver dr;
	
	public PomFile2(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(xpath = "//*[@id=\"twotabsearchtextbox\"]")
	 WebElement search;
	
	public void Search_Product(String s) {
		search.clear();
		search.sendKeys(s);
		Actions action = new Actions(dr);
		action.sendKeys(search, Keys.ENTER).perform();
	}
	
	public void Click_Product(String p) {
		
		if(p.equals("Watches")) {
			dr.findElement(By.xpath("//div[@cel_widget_id=\"MAIN-SEARCH_RESULTS-4\"]")).click();
		}
		else if(p.equals("Shoes")) {
			dr.findElement(By.xpath("//div[@cel_widget_id=\"MAIN-SEARCH_RESULTS-3\"]")).click();
		}
		else {
			dr.findElement(By.xpath("//div[@cel_widget_id=\"MAIN-SEARCH_RESULTS-3\"]//div[@class='aok-relative']")).click();
		}
	}
	
	 public boolean Assert_Name(String p) throws InterruptedException {
		 
		 String parent_win = dr.getWindowHandle();
		 Set<String> windows = dr.getWindowHandles();
		 
			for(String win: windows) {
				if(!parent_win.equals(win)) {
					dr.switchTo().window(win);
				}
			}
			
		  Thread.sleep(4000);
		  
		  String title;
		  String P_name;
		
		  if(p.equals("Watches")) {
				P_name = dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
				title  = dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
			}
			else if(p.equals("Shoes")) {
				P_name = dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
				title =  dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
			}
			else {
				P_name = dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
				title =  dr.findElement(By.xpath("//span[@id='productTitle']")).getText();
			}
		  return title.equals(P_name);
	 }
	 
	 public void Close_Browser() {
		 dr.quit();
	 }

}
