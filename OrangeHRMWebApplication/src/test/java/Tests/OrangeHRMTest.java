package Tests;



//import java.time.Duration;

//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Pages.DashBoard;
import Pages.EmployeeListPage;
import Pages.LoginPage;
import Pages.PIMpage;
import Pages.PageLogout;
import Utilis.BaseTest;
import junit.framework.Assert;

public class OrangeHRMTest extends BaseTest{
	@Test
	public void testLogin() throws InterruptedException
	{
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	
		
		//LoginPage
	LoginPage loginpage = new LoginPage(driver);
			
			loginpage.login("Admin", "admin123");
	         		
			String url = driver.getCurrentUrl();
			
			Assert.assertTrue(url.contains("dashboard"));
			
		//PIM dash board
	DashBoard dashboard = new DashBoard(driver);
	dashboard.navigateToPIM();
	
	//add Employee
	
	PIMpage pimpage = new PIMpage(driver);
	
	String employees[][]={
			{"John", "Smith"},
            {"Alice", "Brown"},
            {"David", "Wilson"}
	};
	
	for(String[] emp: employees)
	{
		pimpage.clickAddEmployee();
		//Thread.sleep(3000);
		pimpage.addEmployee(emp[0], emp[1]);
		//Thread.sleep(3000);
		dashboard.navigateToPIM();
		
	}
	
	//Verify Employee
	
	EmployeeListPage Employeelist = new EmployeeListPage(driver);
	
	Employeelist.NavigateToEmployeelist();
	for(String[] emp : employees)
	{
		Employeelist.verifyEmployee(emp[0]);
		
	}
	
	//Log out 
	
	PageLogout logout = new PageLogout(driver);
	
	logout.LogOut();
			
	}

}
