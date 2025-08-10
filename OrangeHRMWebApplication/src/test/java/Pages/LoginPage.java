package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
//	 By usernameField = By.id("username");
//	    By passwordField = By.id("password");
//	    By loginButton = By.id("login");
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver= driver;
		//System.out.println("hello world");
	}
	
	public void login(String username , String password) throws InterruptedException
	{
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys(username);
		//System.out.println("Entered  to login class");
          	
         //driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		//System.out.println("Entered  to login class");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys(password);
		
		driver.findElement(By.cssSelector("button.orangehrm-login-button")).click();
		
	}

}
