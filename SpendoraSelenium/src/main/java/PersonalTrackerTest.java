import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PersonalTrackerTest {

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

        // Click Personal Tracker
        WebElement personalTracker =
                driver.findElement(
                        By.xpath(
                                "//*[contains(text(),'Personal')]"
                        )
                );

        personalTracker.click();

        // Wait for page load
        Thread.sleep(3000);

        // Get page content
        String pageText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        System.out.println(
                "\n===== PERSONAL TRACKER PAGE ====="
        );

        System.out.println(pageText);

        // Verify Personal Tracker opened
        if(pageText.contains("Expense")
                || pageText.contains("Expenses")
                || pageText.contains("Savings")
                || pageText.contains("Personal")) {

            System.out.println(
                    "\nPERSONAL TRACKER TEST PASSED ✅"
            );

        } else {

            System.out.println(
                    "\nPERSONAL TRACKER TEST FAILED ❌"
            );
        }

        // Wait before closing
        Thread.sleep(3000);

        // Close Browser
        driver.quit();
    }
}