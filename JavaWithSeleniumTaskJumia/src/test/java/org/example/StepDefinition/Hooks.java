package org.example.StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.logging.Level;

public class Hooks {
    public static WebDriver driver;

    /**
     * Browser is selected with -Dbrowser=chrome|firefox (default: firefox, as in the original project).
     * Run headless with -Dheadless=true. Selenium Manager (built into Selenium 4.6+) downloads the driver.
     */
    @Before
    public static void open_browser(){
        String browser = System.getProperty("browser", "firefox").trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        switch (browser) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments("--headless=new", "--window-size=1920,1080");
                }
                driver = new ChromeDriver(chromeOptions);
                break;
            case "firefox":
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (headless) {
                    firefoxOptions.addArguments("-headless", "--width=1920", "--height=1080");
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
            default:
                throw new IllegalArgumentException("Unsupported browser '" + browser + "', use chrome or firefox");
        }
        driver.get("https://www.jumia.com.eg/");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));
        if (!headless) {
            // maximize() would shrink a headless window, so only do it for a headed run
            driver.manage().window().maximize();
        }
        java.util.logging.Logger.getLogger("org.openqa.selenium").setLevel(Level.OFF);

    }

    @After
    public static void quit_browser(){
        if (driver != null) {
            driver.quit();
        }
    }
}
