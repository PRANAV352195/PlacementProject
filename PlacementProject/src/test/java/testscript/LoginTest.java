package testscript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constants;
import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {
	@Test
	public void verifyUserIsLoginWithvalidCredentials() throws IOException {
		//String username = "admin";
		//String password = "admin";
		String username=ExcelUtility.getStringData(0, 1,"loginpage");
		String password=ExcelUtility.getStringData(1, 0,"loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUserName(username);
		loginpage.enterThePassword(password);
		loginpage.signClick();
		boolean dashboard = loginpage.isDashBoardDisplayed();
		Assert.assertTrue(dashboard);
	}

	@Test
	public void verifyUserIsAbleToLoginWithInvalidCredentials() throws IOException {
		
		String username=ExcelUtility.getStringData(4,0, "loginpage");
		String password=ExcelUtility.getStringData(4,1,"loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUserName(username);
		loginpage.enterThePassword(password);
		loginpage.signClick();
		boolean dashboard = loginpage.isDashBoardDisplayed();
		Assert.assertTrue(dashboard);
	}
@Test
public void verifyTheUserIsUnableToLoginUsingInvalidUserNameAndValidPassword() throws IOException {
		
		String user_name=ExcelUtility.getStringData(3, 0,"loginpage");
		String password=ExcelUtility.getStringData(3,0,"loginpage");
		LoginPage loginpage=new LoginPage(driver);
		loginpage.enterTheUserName(user_name);
		loginpage.enterThePassword(password);
		loginpage.signClick();
		boolean dashboard = loginpage.isDashBoardDisplayed();
		Assert.assertTrue(dashboard);
		
		
		
}
@Test

public void verifyTheUserIsAbleToLoginUsingValidUserNameAndIncorrectPassword() throws IOException {
	
	String username=ExcelUtility.getStringData(3, 0, "loginpage");
	String password=ExcelUtility.getStringData(3, 1, "loginpage");
	LoginPage loginpage=new LoginPage(driver);
	loginpage.enterTheUserName(username);
	loginpage.enterThePassword(password);
	loginpage.signClick();
	boolean dashboard = loginpage.isDashBoardDisplayed();
	Assert.assertTrue(dashboard);
	
	
	
	
	
	
	
}


		
	}
	
	
	
	
	
	
	
	

