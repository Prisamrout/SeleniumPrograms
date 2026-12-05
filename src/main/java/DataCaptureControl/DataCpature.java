package DataCaptureControl;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataCpature {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.gmail.com");
        String title=driver.getTitle();
        System.out.println(title);
        String url=driver.getCurrentUrl();
        System.out.println(url);
        String htmlsourcecode=driver.getPageSource();
        System.out.println(htmlsourcecode);
        driver.close();

        }
    }
