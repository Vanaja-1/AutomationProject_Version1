package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.HomePage;
import pageobjects.LoginPage;
import pageobjects.MyAccountPage;

/**
 * Test Case: Login with Valid Credentials
 * 
 * Steps:
 * 1) Navigate to the application URL
 * 2) Navigate to the Login page from the Home page
 * 3) Perform login with valid credentials
 * 4) Verify login by checking the presence of the 'My Account' page
 */

//modified

public class TC2Login extends BaseClass{
	
	//1) Navigate to the application URL
	@Test(groups = {"Sanity","Master"})
	public void userLoginWithValidCredentials()
	{
		String applicationUrl = properties.getProperty("appURL");
		driver.get(applicationUrl);
		logger.info("Navigated to applicationURL:"+applicationUrl);
	
	
//2) Navigate to the Login page from the Home page
	HomePage homePage = new HomePage(driver);
	homePage.clickMyAccount();
	logger.info("Clicked on 'My Account' link.");
	
	LoginPage loginPage = homePage.clickLogin();
	logger.info("Clicked on 'Login' link, naviagted to the Login Page.");
	
// 3) Perform login with valid credentials
	logger.info("Entering user login credentials");
	String userEmail=properties.getProperty("email");
	loginPage.setEmail(userEmail);
	logger.info("Entered userEmail: "+userEmail);
	
	String userPassword = properties.getProperty("password");
	loginPage.setPassword(userPassword);
	logger.info("Entered userPassword: "+userPassword);
	
	loginPage.clickLogin();
	logger.info("Clicked on the 'Login' button");
	
// 4) Verify login by checking the presence of the 'My Account' page
	MyAccountPage myAccountPage = new MyAccountPage(driver);
	logger.info("Verifying the 'myAccountPage' is displayed...");
	boolean ismyAccountPageDisplayed = myAccountPage.isMyAccountPageExists();
	
	Assert.assertTrue(ismyAccountPageDisplayed, "Login failed, myAccountPage is not displayed");
	logger.info("Login successful. 'myAccountPage' is dispalyed");
	}

}
