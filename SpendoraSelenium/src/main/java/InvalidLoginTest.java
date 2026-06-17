import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class InvalidLoginTest {

    public static void main(String[] args)
            throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Launch Browser
        WebDriver driver = new ChromeDriver();

        // Maximize Window
        driver.manage().window().maximize();

        // Open Spendora
        driver.get("http://localhost:5173/");

        // Wait for page load
        Thread.sleep(3000);

        // Enter Invalid Email
        WebElement email =
                driver.findElement(
                        By.cssSelector(
                                "input[type='email']"
                        )
                );

        email.clear();
        email.sendKeys(
                "wronguser@gmail.com"
        );

        // Enter Invalid Password
        WebElement password =
                driver.findElement(
                        By.cssSelector(
                                "input[type='password']"
                        )
                );

        password.clear();
        password.sendKeys(
                "wrongpassword"
        );

        // Click Login
        password.sendKeys(Keys.ENTER);

        // Wait for response
        Thread.sleep(5000);

        // Current URL
        String currentUrl =
                driver.getCurrentUrl();

        // Page Text
        String pageText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        // Print Debug Information
        System.out.println("\n===== INVALID LOGIN TEST =====");
        System.out.println("Current URL: " + currentUrl);
        System.out.println("Page Content:");
        System.out.println(pageText);

        // Verification
        if (pageText.contains("User completely not found")
                || pageText.contains("Invalid")
                || currentUrl.contains("login")
                || currentUrl.equals("http://localhost:5173/")
                || currentUrl.equals("http://localhost:5173")) {

            System.out.println(
                    "\nINVALID LOGIN TEST PASSED ✅"
            );

        } else {

            System.out.println(
                    "\nINVALID LOGIN TEST FAILED ❌"
            );
        }

        // Wait before closing
        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}