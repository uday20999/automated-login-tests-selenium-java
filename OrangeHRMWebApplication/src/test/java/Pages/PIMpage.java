package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PIMpage {
	WebDriver driver;

	public PIMpage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	public void clickAddEmployee()
	{
		//System.out.println("hello world");
		driver.findElement(By.xpath("//a[text()='Add Employee']")).click();
	}
	
	public void addEmployee(String firstName, String lastName) throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@name='firstName']")).sendKeys(firstName);
		driver.findElement(By.xpath("//input[@name='lastName']")).sendKeys(lastName);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
	}
	
}
