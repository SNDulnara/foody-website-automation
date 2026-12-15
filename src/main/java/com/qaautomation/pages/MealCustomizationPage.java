package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MealCustomizationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Customization popup locators
    private By customizationPopup = By.cssSelector(
        "div[role='dialog'][aria-modal='true']"
    );

    private By productName = By.cssSelector(
        "h4[class*='modal-title']"
    );

    private By totalPrice = By.cssSelector(
        "h4[class*='total-price']"
    );

    // Quantity locators
    private By increaseQuantityButton = By.cssSelector(
        "button[aria-label='Increase quantity']"
    );

    private By decreaseQuantityButton = By.cssSelector(
        "button[aria-label='Decrease quantity']"
    );

    private By quantityValue = By.cssSelector(
        "span[class*='qty-value']"
    );

    // Add-on locators
    private By addonCheckboxes = By.cssSelector(
        "div[class*='multi-choice-group'] input[type='checkbox']"
    );

        // Visible BBQ Dip option
    private By bbqDipOption = By.xpath(
        "//label[contains(@class,'ant-checkbox-wrapper')]" +
        "[.//span[normalize-space()='BBQ Dip']]"
    );

    // Actual checkbox input
    private By bbqDipCheckbox = By.xpath(
        "//label[contains(@class,'ant-checkbox-wrapper')]" +
        "[.//span[normalize-space()='BBQ Dip']]//input[@type='checkbox']"
    );

    // Special instructions
    private By specialInstructions = By.cssSelector(
        "textarea[placeholder='Add a note']"
    );

    // Final Add to Cart button
    private By finalAddToCartButton = By.cssSelector(
        "button[class*='submit-btn']"
    );

    // Constructor
    public MealCustomizationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verify popup is displayed
    public boolean isCustomizationPopupDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(customizationPopup)
        ).isDisplayed();
    }

    // Get product name
    public String getProductName() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(productName)
        ).getText().trim();
    }

    // Get total price
    public String getTotalPrice() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(totalPrice)
        ).getText().trim();
    }

    // Get current quantity
    public String getQuantity() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(quantityValue)
        ).getText().trim();
    }

    // Increase meal quantity
    public void increaseQuantity() {
        wait.until(
            ExpectedConditions.elementToBeClickable(increaseQuantityButton)
        ).click();
    }

public void decreaseQuantity() {
    WebElement button = wait.until(
        ExpectedConditions.elementToBeClickable(decreaseQuantityButton)
    );

    button.click();
}

public boolean isDecreaseQuantityDisabled() {
    WebElement button = wait.until(
        ExpectedConditions.presenceOfElementLocated(decreaseQuantityButton)
    );

    return !button.isEnabled();
}

// Select BBQ Dip add-on
public void selectBBQDip() {

    WebElement checkbox = wait.until(
        ExpectedConditions.presenceOfElementLocated(bbqDipCheckbox)
    );

    if (!checkbox.isSelected()) {

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(bbqDipOption)
        );

        option.click();
    }

    wait.until(driver ->
        driver.findElement(bbqDipCheckbox).isSelected()
    );
}

// Deselect BBQ Dip add-on
public void deselectBBQDip() {

    WebElement checkbox = wait.until(
        ExpectedConditions.presenceOfElementLocated(bbqDipCheckbox)
    );

    if (checkbox.isSelected()) {

        WebElement option = wait.until(
            ExpectedConditions.elementToBeClickable(bbqDipOption)
        );

        option.click();
    }

    wait.until(driver ->
        !driver.findElement(bbqDipCheckbox).isSelected()
    );
}

    // Check whether BBQ Dip is selected
    public boolean isBBQDipSelected() {

        WebElement checkbox = wait.until(
            ExpectedConditions.presenceOfElementLocated(bbqDipCheckbox)
        );

        return checkbox.isSelected();
}

    // Check whether add-on quantity controls are disabled
    public boolean areAddonCheckboxesDisplayed() {
        return !driver.findElements(addonCheckboxes).isEmpty();
    }

    // Enter special instructions
    public void enterSpecialInstructions(String instructions) {
        WebElement textArea = wait.until(
            ExpectedConditions.visibilityOfElementLocated(specialInstructions)
        );

        textArea.clear();
        textArea.sendKeys(instructions);
    }

    // Get entered special instructions
public String getSpecialInstructions() {
    WebElement textArea = wait.until(
        ExpectedConditions.visibilityOfElementLocated(specialInstructions)
    );

    return textArea.getAttribute("value");
}

    // Click final Add to Cart button
    public void clickFinalAddToCart() {
        wait.until(
            ExpectedConditions.elementToBeClickable(finalAddToCartButton)
        ).click();
    }

    // Check whether final Add to Cart button is displayed
public boolean isFinalAddToCartButtonDisplayed() {
    return wait.until(
        ExpectedConditions.visibilityOfElementLocated(finalAddToCartButton)
    ).isDisplayed();
}

// Check whether final Add to Cart button is enabled
public boolean isFinalAddToCartButtonEnabled() {
    return wait.until(
        ExpectedConditions.presenceOfElementLocated(finalAddToCartButton)
    ).isEnabled();
}
}

