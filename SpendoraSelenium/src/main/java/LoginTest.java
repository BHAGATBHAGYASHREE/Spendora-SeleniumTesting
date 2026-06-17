import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

    public static void main(String[] args)
            throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Open browser
        WebDriver driver = new ChromeDriver();

        // Maximize browser
        driver.manage().window().maximize();

        // Open login page
        driver.get("http://localhost:5173/login");

        // Wait for page load
        Thread.sleep(3000);

        // Email field
        WebElement email =
                driver.findElement(
                        By.cssSelector(
                                "input[type='email']"
                        )
                );

        email.clear();

        email.sendKeys(
                "bhagyashreebhagat8@gmail.com"
        );

        // Password field
        WebElement password =
                driver.findElement(
                        By.cssSelector(
                                "input[type='password']"
                        )
                );

        password.clear();

        password.sendKeys(
                "123456789"
        );

        // Login
        password.sendKeys(Keys.ENTER);

        // Wait after login
        Thread.sleep(5000);

        // Get page text
        String bodyText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        // SUCCESS CHECK
        if (bodyText.contains(
                "Overview"
        )) {

            System.out.println(
                    "LOGIN SUCCESSFUL ✅"
            );

        } else {

            System.out.println(
                    "LOGIN FAILED ❌"
            );
        }

        // Close browser
        driver.quit();
    }
}