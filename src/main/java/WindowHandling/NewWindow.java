package WindowHandling;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class NewWindow {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://flipkart.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='✕']")).click();
        driver.findElement(By.name("q")).sendKeys("Iphone", Keys.ENTER);
        driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']")).click();
        Set<String> set=driver.getWindowHandles();
        Iterator<String> it=set.iterator();
        String Childwindow=it.next();
        String parentwind=it.next();
        driver.switchTo().window(Childwindow);
        driver.close();
        driver.switchTo().window(parentwind);
        driver.findElement(By.name("q")).clear();
        driver.findElement(By.name("q")).sendKeys("Nokia", Keys.ENTER);

    }

}
