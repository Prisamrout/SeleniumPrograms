package ActionClass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


import java.util.concurrent.TimeUnit;

public class Program1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://www.amazon.in/");
        WebElement wb = driver.findElement(By.xpath("//span[text()='Fresh']"));
        Actions act=new Actions(driver);
        act.moveToElement(wb).perform();
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone", Keys.ENTER);




        }

    }
