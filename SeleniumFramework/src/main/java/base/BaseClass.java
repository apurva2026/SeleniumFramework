package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

    public static WebDriver driver;

    public static void setup(String browser) {

        switch (browser) {

        case "chrome":
            driver = new ChromeDriver();
            break;

        default:
            System.out.println("Invalid Browser");
        }

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(5));

        driver.get(
        "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public static void teardown() {

        if (driver != null) {

            driver.quit();
        }
    }
}