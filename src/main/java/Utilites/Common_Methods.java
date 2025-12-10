package Utilites;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Common_Methods {
	   
	
    protected static WebDriver dr;
    static String URL;
    
    public Common_Methods(String URL) {
    	this.URL = URL;
    }
    
 
	public WebDriver driver()
    {
    	dr = new EdgeDriver();
    	dr.manage().window().maximize();
    	dr.get(URL);
    	return dr;
    }
    

}
