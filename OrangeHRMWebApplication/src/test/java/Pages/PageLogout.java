package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageLogout {

	WebDriver driver;
	
	public PageLogout(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	public void LogOut() throws InterruptedException
	{
		driver.findElement(By.xpath("//span[@class='oxd-userdropdown-tab']")).click();
		driver.findElement(By.xpath("//a[text()='Logout']")).click();
	}
}
