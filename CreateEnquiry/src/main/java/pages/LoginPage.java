package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import base.BasePage;

public class LoginPage extends BasePage {

		@FindBy(xpath=("//input[@id='userId']"))
		private WebElement usernameField;
	 
		@FindBy(xpath=("//input[@id='Pwd']"))
		private WebElement passwordField;
	 
		@FindBy(xpath=("//button[@id='LoginBtn']"))
		private WebElement loginButton;


	    public LoginPage(WebDriver driver) {
	        super(driver);
	        PageFactory.initElements(driver, this);
	    }

	    public void login(String username, String password) {
	        Type(usernameField, username);
	        Type(passwordField, password);
	        click(loginButton);
	    }
}
    