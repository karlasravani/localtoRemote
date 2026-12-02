    import org.openqa.selenium.By;
    import org.openqa.selenium.WebDriver;
    import org.openqa.selenium.WebElement;
    import org.openqa.selenium.WindowType;
    import org.openqa.selenium.chrome.ChromeDriver;
    import org.openqa.selenium.support.ui.WebDriverWait;

    import java.time.Duration;

    public class Windows {
        public static void main(String[] args) {
            WebDriver driver = new ChromeDriver();

                driver.manage().window().maximize();
                driver.get("https://www.facebook.com/");

                String parentWindow = driver.getWindowHandle();
                WebElement helpLink = driver.findElement(By.linkText("Help"));
                String helpUrl = helpLink.getAttribute("href");

                driver.switchTo().newWindow(WindowType.TAB);
                driver.get(helpUrl);

                new WebDriverWait(driver, Duration.ofSeconds(10))
                        .until(d -> !d.getTitle().isBlank());
                System.out.println("Child window title: " + driver.getTitle());


                driver.close();
                driver.switchTo().window(parentWindow);
                System.out.println("parent window title: " + driver.getTitle());

                driver.quit();

        }
    }
