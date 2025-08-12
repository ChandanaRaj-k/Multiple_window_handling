package Generic_library;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;

public class base_class {
	
	
		public static WebDriver driver;
		
		@BeforeTest
		public void LaunchBrowser() {
			
			driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.flipkart.com/");
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		}
		
		
		
		
		

	}



