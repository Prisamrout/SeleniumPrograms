package INterviewPrograms;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class Flipkart {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://www.flipkart.com/");
        driver.manage().window().maximize();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='✕']")).click();
        driver.findElement(By.name("q")).sendKeys("Mobile", Keys.ENTER);
        driver.findElement(By.xpath("//div[text()='realme P4 Lite (Beach Gold, 128 GB)']")).click();



    }
}