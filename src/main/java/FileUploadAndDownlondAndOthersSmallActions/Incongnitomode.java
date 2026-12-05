package FileUploadAndDownlondAndOthersSmallActions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.awt.*;
import java.util.concurrent.TimeUnit;

public class Incongnitomode {
    public static void main(String[] args) throws InterruptedException, AWTException {



        ChromeOptions option=new ChromeOptions();
        option.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(option);
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://demo.guru99.com/test/upload/");
        Thread.sleep(2000);
        driver.manage().window().maximize();


    }
}