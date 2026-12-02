

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WindowType;

public class Window {
    public static void main(String[] args) {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        String parentWindowHandle = driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.WINDOW);
        driver.get("https://www.selenium.dev/");
        System.out.println("Title of the child window: " + driver.getTitle());

        driver.close();
        driver.switchTo().window(parentWindowHandle);
        System.out.println("Title of the parent window: " + driver.getTitle());
        driver.quit();
    }
}
