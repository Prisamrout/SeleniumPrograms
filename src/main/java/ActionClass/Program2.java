package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class Program2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://www.google.com");
        Thread.sleep(2000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
       WebElement wb= wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input")));
        wb.sendKeys("Wipro jobs", Keys.ENTER);
        WebElement wb1=driver.findElement(By.xpath("//h3[text()='Wipro Careers | Reinvent Your World']"));
        Actions act=new Actions(driver);
        act.contextClick(wb).perform();

        }

    }

