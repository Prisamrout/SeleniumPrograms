package NavigationandWindowsControlandwebElementControl;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class VerificationDatacAptureandOperationalControl {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://opensource-demo.orangehrmlive.com/");
        driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
        driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
        driver.findElement(By.xpath(" //button[@type='submit']")).click();
        Thread.sleep(2000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='(1) Pending Self Review']")));
       WebElement wb =driver.findElement(By.xpath("//p[text()='(1) Pending Self Review']"));
        wb = driver.findElement(By.xpath("//p[text()='(1) Pending Self Review']"));
        System.out.println(wb.getText());
      String attributes= wb.getAttribute("Pending Self Review");
        System.out.println(attributes);
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='Admin']")).click();
       WebElement wb1= driver.findElement(By.xpath("//input[@placeholder='Search']"));
       Dimension dem=wb1.getSize();
        System.out.println(dem.getHeight());
        System.out.println(dem.getHeight());
        Point p=wb1.getLocation();
        System.out.println(p.getX());
        System.out.println(p.getY());
        Thread.sleep(2000);
      WebElement wb2 =driver.findElement(By.xpath("//input[@type='checkbox']"));
      boolean atmt=wb2.isSelected();
      if(atmt)
      {
          System.out.println("selected");
      }
      else {
          System.out.println("not");

      }



    }
}