import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class DownloadPdfTest {

    public static void main(String[] args)
            throws Exception {

        WebDriverManager.chromedriver().setup();

        WebDriver driver =
                new ChromeDriver();

        driver.manage().window()
                .maximize();

        driver.get(
                "http://localhost:5173/"
        );

        Thread.sleep(3000);

        driver.findElement(
                By.cssSelector(
                        "input[type='email']"
                )
        ).sendKeys(
                "bhagyashreebhagat8@gmail.com"
        );

        WebElement password =
                driver.findElement(
                        By.cssSelector(
                                "input[type='password']"
                        )
                );

        password.sendKeys(
                "123456789"
        );

        password.sendKeys(
                Keys.ENTER
        );

        Thread.sleep(5000);

        // Open Reports
        driver.findElement(
                By.xpath(
                        "//*[contains(text(),'Reports')]"
                )
        ).click();

        Thread.sleep(3000);

        // Click Download PDF
        driver.findElement(
                By.xpath(
                        "//*[contains(text(),'Download PDF')]"
                )
        ).click();

        Thread.sleep(5000);

        File downloadFolder =
                new File(
                        System.getProperty("user.home")
                                + "/Downloads"
                );

        File[] files =
                downloadFolder.listFiles();

        boolean pdfFound = false;

        for(File file : files) {

            if(file.getName()
                    .endsWith(".pdf")) {

                pdfFound = true;
                break;
            }
        }

        if(pdfFound) {

            System.out.println(
                    "PDF DOWNLOAD TEST PASSED ✅"
            );

        } else {

            System.out.println(
                    "PDF DOWNLOAD TEST FAILED ❌"
            );
        }

        driver.quit();
    }
}