import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SeleniumTest {
    public static WebDriver driver;

    @BeforeTest
    void setUp() {

        driver = new ChromeDriver();
        driver.get("https://anupdamoda.github.io/AceOnlineShoePortal/index.html");

    }

    @Test
    void teststeps() throws InterruptedException {

        //driver.findElement(By.xpath("//input[@type='checkbox']")).click();
        //Thread.sleep(2000);
        driver.findElement(By.xpath("//li[text()='Sign In Portal']")).click();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='usr']")).sendKeys("sa");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@id='pwd']")).sendKeys("sa");
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@value='Login']")).click();
        Thread.sleep(2000);

        WebElement formalShoesElement = driver.findElement(By.xpath("//h3[text()=\'Formal Shoes\']"));
        String ActualformalShoesElement = formalShoesElement.getText();
        String ExpectedformalShoesElement = "Formal Shoes";
        Assert.assertEquals(ActualformalShoesElement, ExpectedformalShoesElement, "Formal Shoes text does not match");

        driver.close();


        System.out.println("Test completed successfully.");


        System.out.println("Test completed successfully11.");
    }
}