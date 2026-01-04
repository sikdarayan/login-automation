package page;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	
	@FindBy(xpath="//h2[contains(text(),'Test login')]")
	private WebElement pageHeader;
	
	@FindBy(xpath="//input[@id='username']")
	private WebElement usernameField;
	
	@FindBy(xpath="//input[@id='password']")
	private WebElement passwordField;
	
	@FindBy(xpath="//button[@id='submit']")
	private WebElement submitButton;
	
	@FindBy(xpath="//h1[contains(text(),'Logged In Successfully')]")
	private WebElement afterLogInPageHeader;
	
	@FindBy(xpath="//p//strong[contains(text(),'Congratulations student. You successfully logged in!')]")
	private WebElement successMessageAfterLogIn;
	
	@FindBy(xpath="//div//a[contains(text(),'Log out')]")
	private WebElement logOutButton;
	
	@FindBy(xpath="//div[contains(text(),'Your username is invalid!')]")
	private WebElement errorMessage;
	
	//getting the page header	
	public String getPageHeader() {
		return pageHeader.getText();
	}
	
	//enter username in the Username field
	public void enterUsername(String username) {
		usernameField.sendKeys(username);
	}
	
	//enter password in the Password field
	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}
	
	//click on Submit button
	public void clickSubmit() {
		submitButton.click();
	}
	
	//getting the after login page header
	public String getAfterLogInPageHeader() {
		return afterLogInPageHeader.getText();
	}
	
	//getting the success message after log in
	public String getSuccessMessageAfterLogIn() {
		return successMessageAfterLogIn.getText();
	}
	
	//Check Log out button is present with explicit wait
	public boolean checkLogOutButtonIsVisible() {
		return logOutButton.isDisplayed();
	}
	
	//Click on Log out 
	public void clickLogout() {
		logOutButton.click();
	}
	
	//Check error message when Username and Password field is empty and user clicks on Submit
	public String checkErrorMessage() {
		wait.until(ExpectedConditions.visibilityOf(errorMessage));
		return errorMessage.getText();
	}
}
