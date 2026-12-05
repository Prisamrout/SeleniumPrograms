package NavigationandWindowsControlandwebElementControl;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsControl {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.gmail.com");
        driver.manage().window().maximize();
        Dimension dem=new Dimension(100,200);
        Thread.sleep(2000);
        driver.manage().window().setSize(dem);
        driver.close();
    }
}