package FileUploadAndDownlondAndOthersSmallActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class ScollUpandDown {

    public static void main(String[] args) throws InterruptedException, AWTException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://www.amazon.in/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
       // driver.findElement(By.tagName("body")).sendKeys(Keys.PAGE_DOWN);

        JavascriptExecutor js = (JavascriptExecutor) driver;

// Scroll Down
        js.executeScript("window.scrollBy(0,500)");
        Thread.sleep(2000);

// Scroll Up
        js.executeScript("window.scrollBy(0,-500)");


    }
}