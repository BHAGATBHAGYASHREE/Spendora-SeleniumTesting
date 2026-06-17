import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SignupTest {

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

        // Print page text
        System.out.println("===== HOME PAGE =====");
        System.out.println(
                driver.findElement(By.tagName("body"))
                        .getText()
        );

        // Click Sign Up
        WebElement signupButton =
                driver.findElement(
                        By.xpath(
                                "//*[contains(text(),'Sign Up')]"
                        )
                );

        signupButton.click();

        // Wait for signup page
        Thread.sleep(3000);

        // Fixed Email
        String emailId =
                "bhagyashreebhagat8@gmail.com";

        // Fixed Password
        String passwordText =
                "123456789";

        // Enter Email
        WebElement email =
                driver.findElement(
                        By.cssSelector(
                                "input[type='email']"
                        )
                );

        email.clear();
        email.sendKeys(emailId);

        // Enter Password
        WebElement password =
                driver.findElement(
                        By.cssSelector(
                                "input[type='password']"
                        )
                );

        password.clear();
        password.sendKeys(passwordText);

        // Click Register Securely Button
        WebElement registerButton =
                driver.findElement(
                        By.tagName("button")
                );

        registerButton.click();

        // Wait after signup
        Thread.sleep(5000);

        // Print Result
        System.out.println("\n===== AFTER SIGNUP =====");

        System.out.println(
                "Current URL: "
                        + driver.getCurrentUrl()
        );

        String pageText =
                driver.findElement(
                        By.tagName("body")
                ).getText();

        System.out.println(pageText);

        // Verify Result
        if (!driver.getCurrentUrl().contains("signup")) {

            System.out.println(
                    "\nSIGNUP SUCCESSFUL ✅"
            );

        } else {

            System.out.println(
                    "\nSIGNUP FAILED ❌"
            );
        }

        // Wait before closing
        Thread.sleep(5000);

        // Close Browser
        driver.quit();
    }
}