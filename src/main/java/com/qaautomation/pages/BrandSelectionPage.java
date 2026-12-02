package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BrandSelectionPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Brand locators
    private By subwayBrand = By.cssSelector(
        "button[aria-label='Order now - Subway']"
    );

    private By availablePopeyesBrand = By.cssSelector(
        "button[aria-label='Order now - Popeyes, Colombo 04']"
    );

    private By unavailableSubwayBrand = By.cssSelector(
        "button[aria-label='Subway is not available']"
    );

    // Delivery and Pickup toggle locators
    private By deliveryTab = By.xpath(
        "//div[@id='home-order-flow']//button[@role='tab' and normalize-space()='Delivery']"
    );

    private By pickupTab = By.xpath(
        "//div[@id='home-order-flow']//button[@role='tab' and normalize-space()='Pickup']"
    );

    // Delivery modal locator
    private By deliveryModal = By.xpath(
        "//div[@role='dialog' and .//h2[contains(text(),'Add a delivery address')]]"
    );

    // Pickup dropdown locator
    private By pickupDropdown = By.xpath(
        "//div[@id='home-order-flow']//div[@role='menu' and .//p[normalize-space()='Pickup city']]"
    );

    // Pickup city search field
    private By pickupCitySearch = By.cssSelector(
        "input[aria-label='Search pickup cities']"
    );

    // Colombo 03 city option
    private By colombo03CityOption = By.xpath(
        "//button[@role='menuitem' and .//span[contains(@class,'menuItemTitle') and normalize-space()='Colombo 03']]"
    );

    // Selected pickup city
    private By selectedPickupCity = By.xpath(
    "//span[contains(@class,'chipValue') and normalize-space()='Colombo 03']"
);

    // Constructor
    public BrandSelectionPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Select Delivery mode
    public void selectDeliveryMode() {
        wait.until(
            ExpectedConditions.elementToBeClickable(deliveryTab)
        ).click();
    }

    // Select Pickup mode
    public void selectPickupMode() {
        wait.until(
            ExpectedConditions.elementToBeClickable(pickupTab)
        ).click();
    }

    // Select Subway brand
    public void selectSubwayBrand() {
        wait.until(
            ExpectedConditions.elementToBeClickable(subwayBrand)
        ).click();
    }

    // Verify Delivery mode is selected
    public boolean isDeliveryModeSelected() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(deliveryTab)
        ).getAttribute("aria-selected").equals("true");
    }

    // Verify Pickup mode is selected
    public boolean isPickupModeSelected() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(pickupTab)
        ).getAttribute("aria-selected").equals("true");
    }

    // Verify Delivery address modal
    public boolean isDeliveryModalDisplayed() {
        WebElement modal = wait.until(
            ExpectedConditions.visibilityOfElementLocated(deliveryModal)
        );
        return modal.isDisplayed();
    }

    // Verify Pickup dropdown
    public boolean isPickupDropdownDisplayed() {
        WebElement dropdown = wait.until(
            ExpectedConditions.visibilityOfElementLocated(pickupDropdown)
        );
        return dropdown.isDisplayed();
    }

    // Close Delivery modal
    public void closeDeliveryModal() {
        By closeButton = By.cssSelector(
            "div[role='dialog'] button[aria-label='Close']"
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(closeButton)
        ).click();
    }

    // Open pickup city dropdown
    public void openPickupCityDropdown() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                By.cssSelector(
                    "#home-order-flow button[title='Select a city']"
                )
            )
        ).click();
    }

    // Search for a pickup city
    public void searchPickupCity(String city) {
        WebElement searchField = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                pickupCitySearch
            )
        );

        searchField.clear();
        searchField.sendKeys(city);
    }

        // Select Colombo 03 pickup city
    public void selectColombo03City() {

        wait.until(
            ExpectedConditions.elementToBeClickable(
                colombo03CityOption
            )
        ).click();
    }

    // Verify Colombo 03 is selected
    public boolean isColombo03Selected() {

        WebElement city = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                selectedPickupCity
            )
        );

        return city.getText().trim().equals("Colombo 03");
    }

    // Get selected pickup city
    public String getSelectedPickupCity() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                selectedPickupCity
            )
        ).getText();
    }

    // Verify available brand is enabled
    public boolean isPopeyesBrandEnabled() {
        WebElement brand = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                availablePopeyesBrand
            )
        );

        return brand.isEnabled();
    }

    // Verify unavailable brand is disabled
    public boolean isSubwayBrandDisabled() {
        WebElement brand = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                unavailableSubwayBrand
            )
        );

        return !brand.isEnabled();
    }

    // Select available Popeyes brand
public void selectPopeyesBrand() {

    wait.until(
        ExpectedConditions.elementToBeClickable(
            availablePopeyesBrand
        )
    ).click();
}
}
