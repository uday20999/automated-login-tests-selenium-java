package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class DashBoard {
	
	WebDriver driver;
	
	
	
	public DashBoard(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public void navigateToPIM() throws InterruptedException{
		
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//span[text()='PIM']"))).click().perform();
	}

}
