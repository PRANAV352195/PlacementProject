package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	 public WebDriver driver;//throughout accesss
	
	 public LoginPage(WebDriver driver) {//created consructor
			
			
			this.driver=driver; //instance variabl
			PageFactory.initElements(driver, this);
			
			
		}
	 
	@FindBy(xpath = "//input[@name='username']")
	WebElement username;
	@FindBy(xpath = "//input[@name='password']")
	WebElement password;
	@FindBy(xpath = "//button[text()='Sign In']")
	WebElement signin;
	@FindBy(xpath="//p[text()='Dashboard']") WebElement dashboard; 
	
	

	public void enterTheUserName(String username2) {

		username.sendKeys(username2);
		
	}

	public void enterThePassword(String password2) {

		
		password.sendKeys(password2);
		
	}

	public void signClick() {

		signin.click();
		
		
	}
	
	public boolean isDashBoardDisplayed() {
		 
		return dashboard.isDisplayed();
		
	}
	
}
