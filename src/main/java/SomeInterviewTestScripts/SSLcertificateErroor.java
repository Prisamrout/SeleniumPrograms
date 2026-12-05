package SomeInterviewTestScripts;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLcertificateErroor {
    public static void main(String[] args) {

        ChromeOptions options=new ChromeOptions();
        options.setAcceptInsecureCerts(true);
        WebDriver driver = new ChromeDriver();
        driver.get("https://self-signed.badssl.com/");

    }
}