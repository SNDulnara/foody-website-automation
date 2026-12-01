package com.qaautomation.drivers;

import com.qaautomation.config.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static WebDriver driver;

    public static WebDriver initDriver() {

        String browser = ConfigReader.getProperty("browser");

        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException(
                "Browser is not configured in config.properties"
            );
        }

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();

            options.addArguments("--start-maximized");

            driver = new ChromeDriver(options);

        } else {
            throw new IllegalArgumentException(
                "Unsupported browser: " + browser
            );
        }

        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static void quitDriver() {

        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}

