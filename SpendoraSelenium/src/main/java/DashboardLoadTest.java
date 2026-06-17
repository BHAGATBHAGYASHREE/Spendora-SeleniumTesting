import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DashboardLoadTest {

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

        // Enter Email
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

        // Enter Password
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

        // Wait for Dashboard
        Thread.sleep(5000);

        // Get Dashboard Text
        String pageText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        System.out.println("\n===== DASHBOARD PAGE =====");
        System.out.println(pageText);

        // Verify Dashboard Loaded
        if(pageText.contains("Overview")
                || pageText.contains("Dashboard")
                || pageText.contains("Income")
                || pageText.contains("Expenses")) {

            System.out.println(
                    "\nDASHBOARD LOAD TEST PASSED ✅"
            );

        } else {

            System.out.println(
                    "\nDASHBOARD LOAD TEST FAILED ❌"
            );
        }

        // Wait before closing
        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}