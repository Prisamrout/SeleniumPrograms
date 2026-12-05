package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

public class ReadDataFromPropertiesFile {
    public static void main(String[] args) throws InterruptedException, IOException {

       // driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        FileInputStream fis=new FileInputStream("target/actitime.properties");
        //Create a object of properties class to store all the craete of Files keys
        Properties pobj=new Properties();
        pobj.load(fis);
        //To read data from properties file
        String user=pobj.getProperty("username");
        String pwd=pobj.getProperty("password");
        String url=pobj.getProperty("url");
        WebDriver driver = new ChromeDriver();
        driver.get(url);
        Thread.sleep(2000);
        driver.findElement(By.id("username")).sendKeys(user);
        driver.findElement(By.name("pwd")).sendKeys(pwd);

    }
}
