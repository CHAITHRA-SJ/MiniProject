package miniproject;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class project {
	WebDriver driver;
	
	@BeforeTest
	@Parameters("browser")
	public void start(String browser) {
		/*ChromeOptions options = new ChromeOptions();
		options.addArguments("--disable-notifications");
		options.addArguments("--disable-infobars");
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		
		EdgeOptions options1 = new EdgeOptions();
		options1.addArguments("--disable-notifications");
		options1.addArguments("--disable-infobars");
		options1.addArguments("--disable-extensions");
		options1.addArguments("--disable-popup-blocking");
		
		FirefoxOptions options2 = new FirefoxOptions();
		options2.addArguments("--disable-notifications");
		options2.addArguments("--disable-infobars");
		options2.addArguments("--disable-extensions");
		options2.addArguments("--disable-popup-blocking");
*/
		if(browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}
		else {
			driver = new FirefoxDriver();
		}
		driver.get("https://automationexercise.com/products");
		driver.manage().window().maximize();

	}
	
	
	@Test(priority = 0)
	public void productSelection() throws InterruptedException {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(driver.getTitle());
		SoftAssert s = new SoftAssert();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement productImg = driver.findElement(By.xpath("//img[@src='/get_product_picture/39']"));
		js.executeScript("arguments[0].scrollIntoView();", productImg);
		String expectedProductName = driver.findElement(By.xpath("//p[text()='Cotton Silk Hand Block Print Saree']")).getText();
		WebElement product =  driver.findElement(By.xpath("//a[@href='/product_details/39']"));
		product.click();
		Thread.sleep(2000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement ProductName = driver.findElement(By.xpath("//h2[text()='Cotton Silk Hand Block Print Saree']"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Cotton Silk Hand Block Print Saree']")));
		String actualproductName =  ProductName.getText();
		s.assertEquals(actualproductName, expectedProductName,"The selected product is not get selected");
		s.assertAll();
	}
	
	@Test(priority = 1)
	public void addToCart() throws InterruptedException {
		System.out.println(driver.getTitle());
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement quantity= driver.findElement(By.id("quantity"));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quantity")));
		quantity.clear();
		quantity.sendKeys("4");
		WebElement addcart = driver.findElement(By.xpath("//button[@type='button']"));
		addcart.click();
//		SoftAssert s = new SoftAssert();
//		String expectedAddedText = "Your product has been added to cart.";
//		WebElement AddedText = driver.findElement(By.xpath("//p[text()='Your product has been added to cart.']"));
//		String actualAddedText = AddedText.getText();
//		s.assertEquals(actualAddedText,expectedAddedText);
//		System.out.println(actualAddedText);
		WebElement viewCart = driver.findElement(By.xpath("//u[text()='View Cart']"));
		wait.until(ExpectedConditions.elementToBeClickable(viewCart));
		viewCart.click();
//		s.assertAll();
	}
	
	@Test(priority = 2)
	public void checkout() {
		System.out.println(driver.getTitle());
		WebElement checkoutButton = driver.findElement(By.xpath("//a[text()='Proceed To Checkout']"));
		checkoutButton.click();
		WebElement loginButton = driver.findElement(By.xpath("//u[text()='Register / Login']"));
		loginButton.click();
	}

	@Test(priority = 3)
	public void login() {
		System.out.println(driver.getTitle());
		WebElement emailid = driver.findElement(By.xpath("//input[@data-qa='login-email']"));
		emailid.sendKeys("abcde$%#1234@gmail.com");
		WebElement password = driver.findElement(By.xpath("//input[@data-qa='login-password']"));
		password.sendKeys("Abcde@1234");
		WebElement login = driver.findElement(By.xpath("//button[text()='Login']"));
		login.click();
	}
	
	@Test(enabled = false)
	public void signup() {
		System.out.println(driver.getTitle());
		WebElement userName = driver.findElement(By.xpath("//input[@placeholder='Name']"));
		userName.sendKeys("Abcde");
		WebElement emailID = driver.findElement(By.xpath("//input[@data-qa='signup-email']"));
		emailID.sendKeys("abcde$%#123@gmail.com");
		WebElement signUp = driver.findElement(By.xpath("//button[@data-qa='signup-button']"));
		signUp.click();
	}
	
	@Test(enabled = false)
	public void register() {
		System.out.println(driver.getTitle());
		WebElement title = driver.findElement(By.id("id_gender1"));
		title.click();
		WebElement name = driver.findElement(By.id("name"));
		System.out.println(name.getText());
		WebElement email = driver.findElement(By.id("email"));
		System.out.println(email.getText());
		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("Abcde@1234");
		WebElement day = driver.findElement(By.id("days"));
		Select s1 = new Select(day);
		s1.selectByValue("21");
		WebElement month = driver.findElement(By.id("months"));
		Select s2 = new Select(month);
		s2.selectByVisibleText("September");
		WebElement year = driver.findElement(By.id("years"));
		Select s3 = new Select(year);
		s3.selectByValue("1998");
		WebElement newsletterCheckbox = driver.findElement(By.id("newsletter"));
		newsletterCheckbox.click();
		WebElement offer = driver.findElement(By.id("optin"));
		offer.click();
		WebElement firstName = driver.findElement(By.id("first_name"));
		firstName.sendKeys("Abcde");
		WebElement lastName = driver.findElement(By.id("last_name"));
		lastName.sendKeys("z");
		WebElement address = driver.findElement(By.id("address1"));
		address.sendKeys("fdsdagtfsyjdyhtfghfghfghshghjtyhtgyg");
		WebElement country = driver.findElement(By.id("country"));
		Select s4 = new Select(country);
		s4.selectByVisibleText("India");
		WebElement state = driver.findElement(By.id("state"));
		state.sendKeys("Goa");
		WebElement city = driver.findElement(By.id("city"));
		city.sendKeys("Adivoi");
		WebElement zipcode = driver.findElement(By.id("zipcode"));
		zipcode.sendKeys("403530");
		WebElement mobno = driver.findElement(By.id("mobile_number"));
		mobno.sendKeys("9072112657");
		WebElement createAccount = driver.findElement(By.xpath("//button[text()='Create Account']"));
		createAccount.click();
		String expectedaccountcreatedtext = "ACCOUNT CREATED!";
		WebElement accountcreatedtext = driver.findElement(By.xpath("//b[text()='Account Created!']"));
		String actualaccountcreatedtext = accountcreatedtext.getText();
		SoftAssert s = new SoftAssert();
		s.assertEquals(actualaccountcreatedtext, expectedaccountcreatedtext);
		s.assertAll();
		WebElement continueshop = driver.findElement(By.xpath("//a[text()='Continue']"));
		continueshop.click();
	}
	
	@Test(priority = 4)
	public void screenShotCart() throws IOException {
		WebElement cart = driver.findElement(By.xpath("//a[@href='/view_cart']"));
		cart.click();
		File screenShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(screenShot, new File(".//screenshot/cart.png"));
	}
	
	@AfterTest
	public void end() {
		driver.quit();
	}
}
