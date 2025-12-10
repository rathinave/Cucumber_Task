package Hooks;

import Utilites.Common_Methods;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks_Class {
	
	private final DriverClass dc;
	
	public Hooks_Class(DriverClass dc) {
		this.dc = dc;
	}
	
	@Before
	public void Before_Method() {
		
		Common_Methods cm = new Common_Methods("https://www.amazon.in/");
		
		dc.dr = cm.driver();
		
		System.out.println("Browser is Launching.........");
	}
	
	@After
	public void After_Method() {
		System.out.println("Browser is Clodsed......");
	}

	
}
