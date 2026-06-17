import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TerminateSessionTest {

    public static void main(String[] args)
            throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Open browser
        WebDriver driver =
                new ChromeDriver();

        // Maximize browser
        driver.manage().window()
                .maximize();

        // Open login page
        driver.get(
                "http://localhost:5173/login"
        );

        // Wait page load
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
        password.sendKeys(
                Keys.ENTER
        );

        // Wait for dashboard
        Thread.sleep(5000);

        // Click Terminate Session button
        WebElement terminateButton =
                driver.findElement(
                        By.xpath(
                                "//*[contains(text(),'Terminate Session')]"
                        )
                );

        terminateButton.click();

        // Wait after logout
        Thread.sleep(4000);

        // Get page text
        String pageText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        // Verify logout successful
        if (pageText.contains(
                "Login"
        ) || pageText.contains(
                "Email"
        )) {

            System.out.println(
                    "TERMINATE SESSION SUCCESSFUL ✅"
            );

        } else {

            System.out.println(
                    "TERMINATE SESSION FAILED ❌"
            );
        }

        // Close browser
        driver.quit();
    }
}