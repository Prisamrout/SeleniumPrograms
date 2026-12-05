package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Filpkart1 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://flipkart.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='✕']")).click();
        driver.findElement(By.name("q")).sendKeys("Iphone", Keys.ENTER);
        String price=driver.findElement(By.xpath("//div[text()='Apple iPhone 16 (Black, 128 GB)']/../../div[2]/div/div/div")).getText();
        System.out.println(price);

    }
}
