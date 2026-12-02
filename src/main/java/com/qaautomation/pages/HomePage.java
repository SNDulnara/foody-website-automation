package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private By logo = By.cssSelector(
        "img[alt='Softlogic Restaurants']"
    );

    private By brandsHeading = By.xpath(
        "//h2[normalize-space()='Browse your favourite brands']"
    );

    private By orderNowButton = By.xpath(
        "//button[.//span[normalize-space()='Order now']]"
    );

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Get page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Verify homepage URL
    public boolean isHomepageLoaded() {
        return driver.getCurrentUrl().contains("foody.lk");
    }

    // Verify logo is displayed
    public boolean isLogoDisplayed() {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(logo)
        );
        return element.isDisplayed();
    }

    // Verify brands heading is displayed
    public boolean isBrandsHeadingDisplayed() {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(brandsHeading)
        );
        return element.isDisplayed();
    }

    // Verify Order Now button is displayed
    public boolean isOrderNowButtonDisplayed() {
        WebElement element = wait.until(
            ExpectedConditions.visibilityOfElementLocated(orderNowButton)
        );
        return element.isDisplayed();
    }
}
