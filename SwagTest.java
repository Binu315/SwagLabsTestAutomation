package SwagLabTest;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class SwagTest {

	WebDriver driver;

	@BeforeClass
	public void setup() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com/");
	}

	@Test(priority = 1)
	public void Login() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// User hard assertion
		WebElement abcd = driver.findElement(By.xpath("/html/body/div/div/div[1]"));
		String kamrul = abcd.getText();
		String islam = "Swag Labs";
		Assert.assertEquals(kamrul, islam, "Condition Mismatch");
		// login function
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		System.out.println("log in done");
	}

	@Test(priority = 2, dependsOnMethods = { "Login" })
	public void product() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Verify Product Page
		String URL = driver.getCurrentUrl();
		String ActualURL = "https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(URL, ActualURL, "Product page URL mismatch");
		System.out.println("Product Tested by hard assertion");

		// Add item to cart
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

		// Force click on cart icon using JavascriptExecutor
		WebElement cartIcon = driver.findElement(By.cssSelector("a.shopping_cart_link"));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", cartIcon);
		System.out.println("Cart icon clicked");

	}

	@Test(priority = 3, dependsOnMethods = { "product" })
	public void Cart() {
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// Verify Product Page
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, "https://www.saucedemo.com/cart.html", "Cart page not opened after click!");
		System.out.println("Navigated to Cart page");

		// Verify product is in cart
		WebElement cartItem = driver.findElement(By.className("inventory_item_name"));
		Assert.assertTrue(cartItem.isDisplayed(), "Cart item not visible");
		System.out.println("Cart tested successfully: " + cartItem.getText());

		// click checkout button
		WebElement checkoutBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
		((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", checkoutBtn);
		System.out.println("Checkout button on Cart page clicked");
	}

	@Test(priority = 4, dependsOnMethods = { "Cart" })
	public void CheckoutInfo() {
		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Verify Product Page
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, "https://www.saucedemo.com/checkout-step-one.html",
				"Checkout page not opened after click!");
		System.out.println("Navigated to Checkout page");

		driver.findElement(By.id("first-name")).sendKeys("Meher");
		driver.findElement(By.id("last-name")).sendKeys("Afroz");
		driver.findElement(By.id("postal-code")).sendKeys("1690");

		// click checkout button safely
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("continue")));
		continueBtn.click();
		System.out.println("Continue button clicked");
	}

	@Test(priority = 5, dependsOnMethods = { "CheckoutInfo" })
	public void Checkout_OverView() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Verify Product Page
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, "https://www.saucedemo.com/checkout-step-two.html",
				"Checkout page not opened after click!");
		System.out.println("Navigated to Checkout Overview page");

		driver.findElement(By.id("finish")).click();

		System.out.println("finish button clicked");
	}

	@Test(priority = 6, dependsOnMethods = { "Checkout_OverView" })
	public void Checkout_Complete() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Verify Product Page
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, "https://www.saucedemo.com/checkout-complete.html",
				"Checkout page not opened after click!");
		System.out.println("Navigated to Checkout page");

		driver.findElement(By.id("back-to-products")).click();

		System.out.println("Back Home button clicked");

	}
	
	
	@Test(priority = 7, dependsOnMethods = { "Checkout_Complete" })
	public void BackTo_Home() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Verify Product Page
		String currentURL = driver.getCurrentUrl();
		Assert.assertEquals(currentURL, "https://www.saucedemo.com/inventory.html",
				"Home page not opened after click!");
		System.out.println("Navigated to Home page");
		
		// test Drop-Down
				WebElement dropdownOption = driver
						.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select"));
				Select dropdown = new Select(dropdownOption);
				Thread.sleep(3000);
				dropdown.selectByVisibleText("Name (Z to A)");
				Thread.sleep(3000);
				WebElement dropdownOption1 = driver
						.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select"));
				Select dropdown1 = new Select(dropdownOption1);
				dropdown1.selectByValue("hilo");
				Thread.sleep(3000);
				WebElement dropdownOption2 = driver
						.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select"));
				Select dropdown2 = new Select(dropdownOption2);
				dropdown2.selectByIndex(0);

				Thread.sleep(3000);
				WebElement dropdownOption3 = driver
						.findElement(By.xpath("/html/body/div/div/div/div[1]/div[2]/div/span/select"));
				Select dropdown3 = new Select(dropdownOption3);
				dropdown3.selectByValue("hilo");
		

	}

	@AfterClass
	public void Close() {

		// driver.manage().window().minimize();
		// driver.close();
		// driver.quit();
		System.out.println("Test Process Comleted");
	}

}
