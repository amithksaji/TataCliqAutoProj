package pagepckg;

import java.awt.Window;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TataCliqPage {
	WebDriver driver;
	WebDriverWait wait;
	
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[1]/div/div/div[2]")
	WebElement SignInUp;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[1]/div/div/div[1]/div/div[1]/div/div/span")
	WebElement loginRegister;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[5]/div/div/div/div[2]/div[1]/div[2]/button")
	WebElement usemail;
	@FindBy(id = "emailAddress")
	WebElement emailid;
//	@FindBy(xpath = "//*[@id=\"accordion-header-1\"]")
//	WebElement category;
	@FindBy(xpath = "/html/body/div[1]/div/div[3]/div/div[2]/div/div[8]/div/div/div/img")
	WebElement gadget;
	@FindBy(xpath = "/html/body/div[1]/div/div[3]/div[2]/div[2]/div/div/select")
	WebElement sortby;
	@FindBy(xpath = "//*[@id=\"ProductModule-MP000000029978896\"]/a/div")
	WebElement fitem;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[3]/div/div[1]/div[2]/div[8]/div[2]/div/div/span")
	WebElement addToBag;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[2]/div[2]/div[2]/div[2]/div[3]/div[1]")
	WebElement cart;
	@FindBy(xpath = "//*[@id=\"root\"]/div/div[3]/div[3]")
	WebElement screenshot;
	
	
	public TataCliqPage(WebDriver driver) {
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		PageFactory.initElements(driver, this);
	}
	public void signing() {
		Actions act=new Actions(driver);
		act.moveToElement(SignInUp).perform();
	}
	public void login() {
		wait.until(ExpectedConditions.visibilityOf(loginRegister)).click();
	}
	public void useEmail() {
	usemail.click();
	}
	public void emailEnter(String userName) {
		emailid.sendKeys(userName);///click login button to login--when needed add the code
		emailid.clear();
	}
//	public void categories() {
//		driver.navigate().refresh();
//	Actions act=new Actions(driver);
//	act.moveToElement(category).perform();;
//	Select categoryItem=new Select(category);
//	categoryItem.selectByValue("Gadgets");
//	}
	public void gadgets() {
		driver.navigate().refresh();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,250)");
		wait.until(ExpectedConditions.visibilityOf(gadget)).click();
	}
	public void dropdown() {
		Select sortBy=new Select(sortby);
		sortBy.selectByValue("isProductNew");
	}
	public void chooseitem() {  //window handle--new tab
		String parentWindow = driver.getWindowHandle();
		fitem.click();
		wait.until(ExpectedConditions.numberOfWindowsToBe(2));
		Set<String> allWindows=driver.getWindowHandles();
		for (String handle : allWindows) {
	        if (!handle.equals(parentWindow)) {
	            driver.switchTo().window(handle);
	            break; 
	        }
	    }
	}
	public void addCart() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,300)");
		wait.until(ExpectedConditions.visibilityOf(addToBag)).click();;
	}
	public void cartView() {
		wait.until(ExpectedConditions.visibilityOf(cart)).click();;
	}
	public void screenshotCapture() throws IOException {
		wait.until(ExpectedConditions.visibilityOf(screenshot));
		File carts=screenshot.getScreenshotAs(OutputType.FILE);
		FileHandler.copy(carts, new File("./Screenshot/TataCartImg.png"));
	}
}
