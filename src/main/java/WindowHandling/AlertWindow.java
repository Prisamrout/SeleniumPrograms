package WindowHandling;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.concurrent.TimeUnit;

public class AlertWindow {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.get("https://online.actitime.com/work2/login.do");
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys("ppsam1225@gmail.com");
        driver.findElement( By.name("pwd")).sendKeys("ppsam@1234");
        Thread.sleep(2000);
        driver.findElement(By.id("loginButton")).click();
        driver.findElement(By.xpath("//span[text()='Users']")).click();
        driver.findElement(By.xpath("//div[text()='Group']/../following-sibling::div")).click();
        driver.findElement(By.xpath("//input[@placeholder='Start typing name...'][1]")).sendKeys("pritipriya", Keys.ENTER);
        driver.findElement(By.xpath("//span[text()='Pritipriya']")).click();
        driver.findElement(By.xpath("//div[text()='DELETE']")).click();
        Alert alt=driver.switchTo().alert();
        alt.accept();



    }
}
