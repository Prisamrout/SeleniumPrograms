package FileUploadAndDownlondAndOthersSmallActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

public class FileUpload {
    public static void main(String[] args) throws InterruptedException, AWTException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
        driver.navigate().to("https://demo.guru99.com/test/upload/");
        driver.manage().window().maximize();
        Thread.sleep(2000);

        WebElement wb=driver.findElement(By.xpath("//input[@id='uploadfile_0']" +
                ""));
        JavascriptExecutor js=(JavascriptExecutor)driver;
        js.executeScript("arguments[0].click();",wb);

        //Three action need to do
        //Copy ,paste and enter

        //Copy action
        Robot rb=new Robot();
        rb.delay(2000);

        StringSelection ss=new StringSelection("C:\\Users\\ppsam\\OneDrive\\Pictures\\Copilot_20260715_102631.png");
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
        rb.delay(2000);

        //Paste
        rb.keyPress(KeyEvent.VK_CONTROL);
        rb.keyPress(KeyEvent.VK_V);

        rb.delay(2000);

        rb.keyRelease(KeyEvent.VK_CONTROL);
        rb.keyRelease(KeyEvent.VK_V);
        rb.delay(2000);

        //enter
        rb.keyPress(KeyEvent.VK_ENTER);
        rb.keyRelease(KeyEvent.VK_ENTER);




    }
}