package NavigationandWindowsControlandwebElementControl;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebelementControl {
    public static void main(String[] args) throws InterruptedException {
        String exptitile="gmail";
        String errormsg="Couldnot find your googleaccount";
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.gmail.com");
        driver.manage().window().maximize();
        String actualTitle=driver.getTitle();
        if(exptitile.equals(actualTitle))
        {
            System.out.println("displayed titile");
        }
        else {
            System.out.println("title not displayed");
        }
       driver.findElement(By.id("identifierId")).sendKeys("test@gmail.com");
        driver.findElement(By.xpath("//span[text()='Next']")).click();
        Thread.sleep(2000);
        WebElement wb=driver.findElement(By.xpath("//div[text()='Couldn’t find this account']"));
       String actualmsg=wb.getText();
       if(errormsg.equals(actualmsg))
       {
           System.out.println("displayed error message");
       }
       else {
           System.out.println("error message not displayed");
       }
      String color= wb.getCssValue("color");
        System.out.println(color);
        driver.close();
    }
}