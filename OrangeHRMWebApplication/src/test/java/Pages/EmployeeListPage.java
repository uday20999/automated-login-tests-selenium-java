package Pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class EmployeeListPage {
	WebDriver driver;
	
	public EmployeeListPage(WebDriver driver)
	{
		this.driver = driver;
	}
	
	public void NavigateToEmployeelist() throws InterruptedException
	{
		driver.findElement(By.xpath("//a[text()='Employee List']")).click();
	}
	
	public void verifyEmployee(String name) throws InterruptedException{
        List<WebElement> names = driver.findElements(By.xpath("//input[@placeholder='Type for hints...']"));
        for (WebElement n : names) {
            if (n.getText().equalsIgnoreCase(name)) {
                System.out.println(name + " - Name Verified");
                return;
            }
        }
        System.out.println(name + " - Name Not Found");
    }

}
