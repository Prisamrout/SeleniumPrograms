package FileUploadAndDownlondAndOthersSmallActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WithOutSenndKeys {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://flipkart.com");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[text()='✕']")).click();
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("document.getElementsByName('q')[0].value='Iphone'");
}
}