package Task9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FireFoxTest {

	public static void main(String[] args) {
		
		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();
		driver.get("http://google.com");
		System.out.println("Current URL: " + driver.getCurrentUrl());
		
		// Reload the page
        driver.navigate().refresh();
        
     // Close the browser
        driver.quit();
	}

}
