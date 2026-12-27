package ASBS;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

public class BrowserAction {
    public static void main(String[] args) throws InterruptedException, IOException {
        io.github.bonigarcia.wdm.WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        //Browser Actions
        //1. Open a web page
        driver.get("https://www.google.com/");

        String originalWindow = driver.getWindowHandle();

//        driver.navigate().to("https://www.amazon.com/");

        //2. Get current URL
        String currentUrl = driver.getCurrentUrl();
        System.out.println("Current URL: " + currentUrl);

        //3. Get page title
        String pageTitle = driver.getTitle();
        System.out.println("Page Title: " + pageTitle);

        //4. Forward, Backward and Refresh Navigation
        // driver.navigate().back();

        //Wait for 2 seconds to see the effect of navigation
        //Thread.sleep() for the hard wait
        //It should use expection or try and catch block to handle the InterruptedException
        // Thread.sleep(2000);

        // driver.navigate().forward();
        //Thread.sleep(2000);

        //driver.navigate().refresh();

        //5. Switch between windows or tabs
        //driver.switchTo().window(originalWindow);

        //6. Open new window and switch to it
        //driver.switchTo().newWindow(org.openqa.selenium.WindowType.WINDOW);

        //7. Open new tab and switch to it
        //driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);

        //driver.switchTo().window(originalWindow);

        //9. Frame Handling
        // Frames(Ads/Third party) are used to embed another HTML document within the current document. To interact with elements inside a frame, you need to switch the driver's context to that frame first.
//        driver.navigate().to("https://demo.automationtesting.in/Frames.html");

        //9.1 Using WebElement to switch to the frame
        //WebElement iframeElement = driver.findElement(By.cssSelector(".rightContainer>iframe"));

        //9.2 Using index to switch to the frame
        //driver.switchTo().frame(1);

        //9.3 Using name or ID to switch to the frame
        //driver.switchTo().frame("singleframe");

        //9.4 Returning to the main document from the frame
        //driver.switchTo().defaultContent();

        //10.Window Handling

        //10.1. Get the size of the browser window
        //Way 1: Using getSize() method to get the size of the window
//        int width = driver.manage().window().getSize().getWidth();
//        int height = driver.manage().window().getSize().getHeight();
//        System.out.println("Window Size: " + width + "x" + height);

        //Way 2: Using getSize() method to get the size of the window
//        Dimension windowSize = driver.manage().window().getSize();
//        int width = windowSize.getWidth();
//        int height = windowSize.getHeight();
//        System.out.println("Window Size: " + width + "x" + height);

        //Way 3: Set the size of the window using setSize() method
//        driver.manage().window().setSize(new Dimension(800, 600));

        //10.2. Get the position of the browser window
        //Way 1: Using getPosition() method to get the position of the window
//        int x = driver.manage().window().getPosition().getX();
//        int y = driver.manage().window().getPosition().getY();
//        System.out.println("Window Position: (" + x + ", " + y + "));

        //Way 2: Using getPosition() method to get the position of the window
//        Point windowPosition = driver.manage().window().getPosition();
//        int x = windowPosition.getX();
//        int y = windowPosition.getY();
//        System.out.println("Window Position: (" + x + ", " + y + ")

        //Way 3: Set the position of the window using setPosition() method
//        driver.manage().window().setPosition(new Point(100, 100));

        //10.3. Maximize, Minimize and Fullscreen the browser window
        //Maximize the window
        driver.manage().window().maximize();

        //Minimize the window
        //driver.manage().window().minimize();

        //Fullscreen the window
        //driver.manage().window().fullscreen();

        //11. Screenshot Capture
        //Take a screenshot of the current page and save it to a file
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(screenshot, new File("./images/screenshot1.png"));

        //Take a screenshot of specific element and save it to a file
        WebElement element = driver.findElement(By.cssSelector("#sI1XGe"));
        File elementScreenshot = element.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(elementScreenshot, new File("./images/element_screenshot.png"));

        //12. Javascript Executor
        //Execute JavaScript code using JavascriptExecutor interface
        JavascriptExecutor js = (JavascriptExecutor) driver;

        //Get return value from JavaScript code
        String title = (String) js.executeScript("return document.title;");
        System.out.println("Page Title from JavaScript: " + title);

        //Scroll down the page by 500 pixels
        //js.executeScript("window.scrollBy(0,500)");

        WebElement button = driver.findElement(By.name("btnI"));
        js.executeScript("arguments[0].click();", button);

        js.executeScript("console.log('Button clicked from JavaScript');");

        //8. Closing the browser
        // close to close the current window opened by the driver
        driver.close();

        // quit to close all the windows opened by the driver
        //driver.quit();
    }
}
