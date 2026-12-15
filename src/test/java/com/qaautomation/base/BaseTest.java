package com.qaautomation.base;

import com.qaautomation.config.ConfigReader;
import com.qaautomation.drivers.DriverFactory;
import org.testng.annotations.Listeners;
import com.qaautomation.reports.ExtentReportListener;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
@Listeners(ExtentReportListener.class)
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        driver = DriverFactory.initDriver();

        driver.get(ConfigReader.getProperty("baseUrl"));
    }

    @AfterMethod
    public void tearDown() {

        DriverFactory.quitDriver();
    }
}

