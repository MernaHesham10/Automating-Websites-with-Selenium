# Automating-Websites-with-Selenium

A web automation project based on **Selenium 4**, covering core browser actions, window and tab management, frames, screenshots, and JavaScript execution.

## Selenium 4 vs Selenium 3

| Aspect | Selenium 3 | Selenium 4 |
|---|---|---|
| Communication protocol | JSON Wire Protocol | **W3C WebDriver protocol** — WebDriver communicates directly with the browser, no JSON Wire conversion layer |
| Element location | Standard locators only | **Relative locators** (`above`, `below`, `toLeftOf`, `toRightOf`, `near`) |
| Window & tab management | Manual handling | **New APIs** — `switchTo().newWindow(WindowType.WINDOW/TAB)` opens and switches in one step |
| Documentation | Older docs | **New documentation** |
| Timeouts | `(long, TimeUnit)` | `Duration` (e.g., `Duration.ofSeconds(10)`) |
| Driver setup | Manual download + `System.setProperty` | Can still be done manually, or automated with **WebDriverManager** |

In short, Selenium 4 is the new and improved version: it uses the W3C protocol directly, adds new functions such as relative locators and multi-window/tab management, and ships with new documentation.

## Getting Started

### Prerequisites
- Install **Java**
- Install **Maven**
- Add Java and Maven location to the `PATH` environment variable
- Setup **IntelliJ**
- Create a new **Maven** project as shown in the screenshot below:
![img_1.png](img_1.png)
- add **Selenium dependency** to the `pom.xml` file:
```xml
<dependencies>
    <dependency>
        <groupId>org.seleniumhq.selenium</groupId>
        <artifactId>selenium-java</artifactId>
        <version>4.55.0</version>
    </dependency>
</dependencies>
```

## First Test

**Step 1 — Create a class for the WebdriverManager**

```java
public static void main(String[] args) {
  System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
  WebDriver driver = new ChromeDriver();

  // timeouts
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  driver.manage().timeouts().scriptTimeout(Duration.ofMinutes(2));
  driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));

  // close
  driver.close();
}
```

**Step 2 — Run the code**

## Using WebDriver Manager

**Step 1 — Add Maven dependency for WebDriver Manager**

See: https://bonigarcia.dev/webdrivermanager/

**Step 2 — Add code**

```java
WebDriverManager.chromedriver().setup();
```

**Step 3 — To use a specific version of the browser**

```java
WebDriverManager.chromedriver().driverVersion("92.0").setup();
```

## Browser Actions

### 1. Open a web page
```java
driver.get("https://google.com");
driver.navigate().to("https://selenium.dev");
```

### 2. Get current URL
```java
driver.getCurrentUrl();
```

### 3. Get title
```java
driver.getTitle();
```

### 4. Forward | Back | Refresh
```java
driver.navigate().back();
driver.navigate().forward();
driver.navigate().refresh();
```

### 5. Switching windows
```java
String originalWindow = driver.getWindowHandle();
driver.switchTo().window(originalWindow);
```

### 6. Open a new window and switch to it
```java
driver.switchTo().newWindow(WindowType.WINDOW);
```

### 7. Open a new tab and switch to it
```java
driver.switchTo().newWindow(WindowType.TAB);
```

### 8. Closing the browser
```java
driver.close();
driver.quit();
```

### 9. Frames

**Locate and switch**
```java
WebElement iframe = driver.findElement(By.cssSelector(".rightContainer > frame"));
driver.switchTo().frame(iframe);
```

**Using id or name**
```java
driver.switchTo().frame("classFrame");
```

**Using index**
```java
driver.switchTo().frame(1);
```

**Return to top-level window**
```java
driver.switchTo().defaultContent();
```

### 10. Window management — Size

**Get width & height**
```java
int width = driver.manage().window().getSize().getWidth();
int height = driver.manage().window().getSize().getHeight();
```

**Store dimensions & query later**
```java
Dimension size = driver.manage().window().getSize();
int width1 = size.getWidth();
int height1 = size.getHeight();
```

**Set window size**
```java
driver.manage().window().setSize(new Dimension(800, 600));
```

### 11. Window management — Position

**Access x and y dimensions individually**
```java
int x = driver.manage().window().getPosition().getX();
int y = driver.manage().window().getPosition().getY();
```

**Store dimensions & query later**
```java
Point position = driver.manage().window().getPosition();
int x1 = position.getX();
int y1 = position.getY();
```

**Move the window to the top-left of the primary monitor**
```java
driver.manage().window().setPosition(new Point(0, 0));
```

### 12. Window management — State

```java
// maximize window
driver.manage().window().maximize();

// minimize window
driver.manage().window().minimize();

// fullscreen
driver.manage().window().fullscreen();
```

### 13. Screenshots

**Take screenshot**
```java
File scrFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(scrFile, new File("./image.png"));
```

**Take element screenshot**
```java
WebElement element = driver.findElement(By.cssSelector(".lnXdpd"));
File scrFile1 = element.getScreenshotAs(OutputType.FILE);
FileUtils.copyFile(scrFile1, new File("./image1.png"));
```

### 14. JavaScript

**Create `JavascriptExecutor` interface object by type casting**
```java
JavascriptExecutor js = (JavascriptExecutor) driver;
```

**Get return value from script**
```java
WebElement button = driver.findElement(By.name("btnI"));
String text = (String) js.executeScript("return arguments[0].innerText", button);
```

**JavaScript to click an element**
```java
js.executeScript("arguments[0].click();", button);
```

**Execute JS directly**
```java
js.executeScript("console.log('hello world')");
```

## Project Structure

```
Automating-Websites-with-Selenium/
├── driver/
│   └── chromedriver.exe
├── src/
│   ├── main/
│   │   └── java/
│   │       └── iti_intake44/
│   │           └── pk1/
│   └── test/
│       └── java/
├── pom.xml
└── README.md
```

## License

MIT License