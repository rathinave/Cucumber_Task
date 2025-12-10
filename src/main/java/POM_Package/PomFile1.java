package POM_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class PomFile1 {
	
    private final WebDriver dr;
    static String pr1;
    static String pr2;
	
	public PomFile1(WebDriver dr) {
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}
	
	@FindBy(xpath = "//div[@id='nav-xshop-container']/div/ul/li[6]/div/a")
    WebElement Todaydeals;
	@FindBy(xpath = "//div[@data-test-index='0']")
	WebElement product1;
	@FindBy(xpath = "//div[@data-test-index='1']")
    WebElement product2;
	
	public void Click_Todaydeals() {
		Todaydeals.click();
	}
	
	public boolean Assert_DealsPage() throws InterruptedException {
		Thread.sleep(1000);
		String title = dr.getTitle();
		return title.contains("Deals");
	}
	
	public void Click_Product1() throws InterruptedException {
		Thread.sleep(1000);
		product1.click();
	}
	
	public boolean  Assert_Product1() {
		
		String s2 = dr.findElement(By.xpath("//*[@id=\"productTitle\"]")).getText();
		pr1 = dr.findElement(By.xpath("//*[@id=\"productTitle\"]")).getText();
		System.out.println(pr1);
		System.out.println(s2);
		return pr1.equals(s2);
	}
	
	public void Navigate_Back() {
		dr.navigate().back();
	}
	
	public void Click_Product2() throws InterruptedException {
		Thread.sleep(2000);
		product2.click();
	}
	
	public boolean Assert_Product2() {
		
		String s2 = dr.findElement(By.xpath("//*[@id=\"productTitle\"]")).getText();
		pr2 = dr.findElement(By.xpath("//*[@id=\"productTitle\"]")).getText();
		return pr2.equals(s2);
	}
	
	public void Close_Browser() {
		 dr.quit();
	}
	

}
