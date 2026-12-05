package SomeInterviewTestScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class ScrollUpAndDown {
    public static void main(String[] args) throws InterruptedException {


        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(20));
        driver.get("https://www.amazon.in");
        //Scroll by pixel
        JavascriptExecutor js=(JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)"," ");
        Thread.sleep(2000);
        //Scroll till element found


        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        WebElement wb = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(text(),'Hungama HiLife')]/../../../../img")
        ));

       // WebElement wb=driver.findElement(By.xpath("//span[text()='Hungama HiLife | Starti…']/../../../../img"));
        js.executeScript("arguments[0].scrollIntoView();",wb);
        wb.click();
        //Scroll till bottom
        js.executeScript("window.scrollTo(0,document.body.scrollHeight)");

    }
}