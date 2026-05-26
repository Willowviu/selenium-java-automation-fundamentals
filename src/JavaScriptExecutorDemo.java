import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class JavaScriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.get("https://flourish.studio/visualisations/create-a-table/?");
		
		// Explicit Wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		// Refuse cookies
		WebElement rejectCookiesButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("onetrust-reject-all-handler")));
		rejectCookiesButton.click();

		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("document.documentElement.scrollBy(0, 2600)");
		Thread.sleep(2000);
		
		
		
		//WebElement tableContainer = driver.findElement(By.xpath("//h3[@id='Charts-vs-tables']"));

		//Scroll down within the table container
		//System.out.println(tableContainer.isDisplayed());
		
		//Actions a = new Actions(driver);
		
		//Adjust offset as needed
		//a.moveToElement(tableContainer).clickAndHold().moveByOffset(500, 0).release().perform(); 
        //Thread.sleep(2000); // Observe the scrolling

		
	    
		
	}

}
