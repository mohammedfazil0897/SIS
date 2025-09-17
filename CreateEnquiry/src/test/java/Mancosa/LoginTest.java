package Mancosa;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import Utils.ConfigReader;
import base.BaseTest;
import base.DriverFactory;
import pages.LoginPage;


//public class LoginTest extends BaseTest {
public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() throws InterruptedException {
    	String baseurl= ConfigReader.get("baseUrl");
    	DriverFactory.getDriver().get(baseurl);
    	int implicitWait = Integer.parseInt(ConfigReader.get("implicitWait"));
    	DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
    	String username = ConfigReader.get("username");
        String password = ConfigReader.get("password");
        String Surname = ConfigReader.get("Surname");
        String Firstname = ConfigReader.get("Firstname");
        String Email = ConfigReader.get("Email");
        String Number = ConfigReader.get("Number");
        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.login(username, password);
        
        DriverFactory.getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        System.out.println("Page Title: " + DriverFactory.getDriver().getTitle());
        WebDriver driver = DriverFactory.getDriver();
        Usernavigation usernavigation = new Usernavigation(driver);
		usernavigation.navi(Surname, Firstname, Email, Number);
    }

    }

