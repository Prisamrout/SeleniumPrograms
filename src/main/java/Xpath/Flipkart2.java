package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Flipkart2 {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://flipkart.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='✕']")).click();
        driver.findElement(By.name("q")).sendKeys("Iphone", Keys.ENTER);
        String Products = driver.findElement(By.xpath("//span[text()='Showing 1 – 24 of 515 results for \"']")).getText();
        String[] arr = Products.split(" ");

        System.out.println(arr[5]);
    }

    }

