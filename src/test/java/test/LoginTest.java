package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import page.LoginPage;

public class LoginTest {
	
		WebDriver driver;
		
		
		@BeforeMethod
		public void setup() {
			
			System.setProperty("webdriver.chrome.driver","C:/Drivers/chromedriver/chromedriver.exe");
			
			driver = new ChromeDriver();
			
			driver.manage().window().maximize();
			
			driver.get("https://practicetestautomation.com/practice-test-login/");
		}

		
		@Test
		public void loginTest() {
			
			LoginPage loginpage = new LoginPage(driver);
			
			if(loginpage.getPageHeader().contains("Test login")) {
				System.out.println("Correct header");
			}
			else {
				System.out.println("Wrong header");
			}
			
			//positive scenarios
			loginpage.enterUsername("student");
			
			loginpage.enterPassword("Password123");
			
			loginpage.clickSubmit();
			
			String actualHeaderAfterLogIn = loginpage.getAfterLogInPageHeader();
			String expectedHeaderAfterLogIn = "Logged In Successfully";
			
			Assert.assertEquals(actualHeaderAfterLogIn, expectedHeaderAfterLogIn);
			
			String actualSuccessMessageAfterLogIn = loginpage.getSuccessMessageAfterLogIn();
			String expectedSuccessMessageAfterogIn = "Congratulations student. You successfully logged in!";
			
			Assert.assertEquals(actualSuccessMessageAfterLogIn, expectedSuccessMessageAfterogIn);
			
			Assert.assertTrue(loginpage.checkLogOutButtonIsVisible(), "Log out button is visible");
			
			loginpage.clickLogout();
			
			//negative scenarios
			
			loginpage.clickSubmit();
			
			String actualErrorMessage = loginpage.checkErrorMessage();
			String expectedErrorMessage = "Your username is invalid!";
			
			System.out.println(actualErrorMessage);
			
			Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
			
		}
		
		@AfterMethod
		public void tearDown() {
			
			driver.quit();
		}

}
