package Task9;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WikipediaProgram {

	public static void main(String[] args) {
		
		 	WebDriver driver = new ChromeDriver();

	        driver.get("https://www.wikipedia.org/");
	        driver.manage().window().maximize();
	        
	        driver.findElement(By.id("searchInput")).sendKeys("Artificial Intelligence");
	        driver.findElement(By.xpath("//button[@type='submit']")).click();
	        
	        driver.findElement(By.xpath("//span[normalize-space()='History']")).click();
	        
	        WebElement historyTitle = driver.findElement(By.id("History"));
	        System.out.println("Section title: " + historyTitle.getText());

	        driver.quit();

	}

}
