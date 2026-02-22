package StepDefinitions;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import PageObjects.LoginPagePOM;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Steps extends Base {

	@Given("User launch Chrome Browser")
	public void user_launch_chrome_browser() {
		loginPage = new LoginPagePOM(driver);
	}

	@When("User opens URL {string}")
	public void user_opens_url(String url) {
		driver.get(url);
	}

	@When("User enters email as {string} and password as {string}")
	public void user_enters_email_as_and_password_as(String email, String password) {
		loginPage.setEmail(email);
		loginPage.setPassword(password);
	}

	@When("click on Login")
	public void click_on_login() {
		loginPage.login();
	}
	
	@Then("Page Title should be {string}")
	public void page_title_should_be(String pageTitle) throws InterruptedException {
	    Thread.sleep(5000);
	    Assert.assertEquals(driver.getTitle(),pageTitle);
	}

	@When("User adds {string} product to cart")
	public void user_adds_product_to_cart(String productName) {
		List<WebElement> productsList = driver.findElements(By.className("mb-3"));

		WebElement product = productsList.stream().filter(prod -> prod.findElement(By.cssSelector("b")).

				getText().equalsIgnoreCase(productName)).findFirst().orElse(null);

		product.findElement(By.cssSelector(".card-body button:last-of-type")).click();

		w = new WebDriverWait(driver, Duration.ofSeconds(5));

		w.until(ExpectedConditions.invisibilityOf(driver.findElement(By.className("ng-animating"))));

		w.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("toast-container"))));

		driver.findElement(By.cssSelector("button[routerlink*=cart]")).click();

		driver.findElement(By.cssSelector(".totalRow button")).click();

		driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("IND");

		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("section[class*='ta-results']")));

		List<WebElement> countryList = driver.findElements(By.cssSelector("section[class*='ta-results'] button"));

		WebElement country = countryList.stream().filter(s -> s.getText().equalsIgnoreCase("India")).findFirst()
				.orElse(null);

		country.click();

	}


	@When("CheckOut the Order")
	public void check_out_the_order() {
		driver.findElement(By.className("action__submit")).click();
		
	}

	@Then("{string} message should be displayed")
	public void message_should_be_displayed(String expectedMessage) {
String actual = driver.findElement(By.className("hero-primary")).getText().trim();
Assert.assertEquals(actual,expectedMessage.trim());
	}

	@Then("close browser")
	public void close_browser() {
driver.quit();
	}

}
