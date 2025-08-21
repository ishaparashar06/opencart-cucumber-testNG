package steps;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import basePackage.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import pages.LoginPage;
import pages.SearchResultPage;

public class OpencartSteps{
	HomePage hp;
	LoginPage lp;
	SearchResultPage srp;
	WebDriver driver= BaseClass.driver;
	WebDriverWait wait = BaseClass.wait;
	String email = "ishaparashar06@gmail.com";
	String pass = "Isha0607@";
	
	@Given("user opens the website")
	public void user_opens_the_website() {
		driver.get("https://demowebshop.tricentis.com/");
		hp = new HomePage(driver);
		lp = new LoginPage(driver);
		srp = new SearchResultPage(driver);
	}

	@When("user clicks on login")
	public void user_clicks_on_login() {
		hp.loginClick();
	}

	@When("enters valid email password and clicks on login button")
	public void enters_valid_email_password_and_clicks_on_login_button() {
		lp.enterEmail(email);
		lp.enterPass(pass);
		lp.loginBtn();
	}
	
	@Then("user should be directed to the profile\\/dashboard")
	public void user_should_be_directed_to_the_profile_dashboard() {
        String actualEmail = lp.profileEmail();
        Assert.assertEquals(actualEmail, email,"Login failed or wrong user");
	}

	@When("user enters productname in search box and clicks on search button")
	public void user_enters_productname_in_search_box_and_clicks_on_search_button() {
	   hp.searchProduct("book");
	}
	
	@Then("search results should be visible")
	public void search_results_should_be_visible() {
	    // Wait for the search result container to be stable
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("div.item-box")));

	    // Now safely fetch the elements AFTER the DOM is stable
	    List<WebElement> productItems = driver.findElements(By.cssSelector("div.item-box"));

	    // Assert that results exist
	    Assert.assertTrue(
	        productItems.size() > 0,
	        "Expected search results, but no product items were found."
	    );
	}

	@When("clicks on Add to cart")
	public void clicks_on_add_to_cart() {
		srp.addToCart();
	}

	@Then("a success message sgould be visible")
	public void a_success_message_sgould_be_visible() {
	    wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("p.content")));
		String successMsg = driver.findElement(By.cssSelector("p.content")).getText();
		Assert.assertEquals(successMsg, "The product has been added to your shopping cart");
	}
	
	
}
