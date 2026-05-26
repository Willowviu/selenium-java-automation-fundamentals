import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;

public class Locators2 {

    public static void main(String[] args) throws InterruptedException {

        String name = "TestUser";

        WebDriver driver = new EdgeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        String password = getPassword(driver);

        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        driver.findElement(By.id("inputUsername")).sendKeys(name);
        driver.findElement(By.name("inputPassword")).sendKeys(password);
        driver.findElement(By.className("signInBtn")).click();

        Thread.sleep(1000);

        String successMessage = driver.findElement(By.tagName("p")).getText();
        String welcomeMessage = driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText();

        System.out.println(successMessage);

        Assert.assertEquals(successMessage, "You are successfully logged in.");
        Assert.assertEquals(welcomeMessage, "Hello " + name + ",");

        driver.findElement(By.xpath("//*[text()='Log Out']")).click();

        driver.quit();
    }

    public static String getPassword(WebDriver driver) throws InterruptedException {

        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        driver.findElement(By.linkText("Forgot your password?")).click();

        Thread.sleep(1000);

        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();

        String passwordText = driver.findElement(By.cssSelector("form p")).getText();
        String[] passwordArray = passwordText.split("'");

        return passwordArray[1];
    }
}