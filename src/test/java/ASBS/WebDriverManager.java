package ASBS;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverManager {
    public static void main(String[] args) {
        //You can use system property to set the manual path of the driver executable in your project
        //System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");

        /**
        *instead of using system property, you can also use WebDriverManager to manage the driver executable automatically
         * - Add the WebDriverManager dependency in your pom.xml file
         **/
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();

        //If you want to use a specific version of the driver, you can specify it as follows:
        //WebDriverManager.chromedriver().driverVersion("114.0.5735.90").setup();

        WebDriver driver = new ChromeDriver();

        //to navigate to the URL
        driver.get("https://www.google.com/");

        // timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().scriptTimeout(Duration.ofMinutes(2));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

        // close
        driver.close();
    }
}