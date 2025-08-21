package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(css="input#Email.email") WebElement email;
	@FindBy(css="input#Password.password") WebElement password;
	@FindBy(css="input.button-1.login-button") WebElement loginBtn;
	@FindBy(css="div.header-links > ul > li > a.account") WebElement profileEmail;
	
	public void enterEmail(String e) {
		email.sendKeys(e);
	}
	public void enterPass(String pass) {
		password.sendKeys(pass);
	}
	public void loginBtn() {
		loginBtn.click();
	}
	public String profileEmail() {
		return profileEmail.getText();
	}
}
