package Flipkart_test;

import java.util.Set;

import org.testng.annotations.Test;

import Generic_library.base_class;
import POM.POM_Flipkart;


public class window_test extends base_class{
	
	@Test
	
	public void windowFlip_test() {
	
	POM_Flipkart flip = new POM_Flipkart();

	flip.setSerachItem("mobile");
	
	flip.setMobileClick();
	
	driver.getTitle();
	
	Set<String> windowIds = driver.getWindowHandles();
	
	for(String windowId : windowIds)  
	{
		
		
		String pageName= driver.getTitle(); 
		
		System.out.println("name of the page : " +pageName);
		
		if(pageName.startsWith("Compare")) 
		{
			
			break;
			
		}
		
		driver.switchTo().window(windowId);
	}
	String pageName= driver.getTitle(); 
	
	System.out.println("name of the page : " +pageName);
	
	flip.setRatings();
}
}
