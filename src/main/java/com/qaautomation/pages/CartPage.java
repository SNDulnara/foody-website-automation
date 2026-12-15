package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By cartIcon = By.cssSelector("button[aria-label='Cart']");

    // Cart drawer
    private By cartDrawer = By.cssSelector(
        "div[role='dialog'][aria-modal='true']"
    );

    // Cart item details
    private By itemName = By.cssSelector(
        "span[class*='item-title']"
    );

    private By basePrice = By.cssSelector(
    "div[class*='base-price-row'] span[class*='amount']"
);

    private By addonName = By.cssSelector(
        "li[class*='row'] span[class*='name']"
    );

    private By addonPrice = By.cssSelector(
    "li[class*='row'] span[class*='amount']"
);

    // Quantity controls
    private By increaseQuantityButton = By.cssSelector(
        "button[aria-label='Increase quantity']"
    );

    private By decreaseQuantityButton = By.cssSelector(
        "button[aria-label='Decrease quantity']"
    );

    private By quantityValue = By.cssSelector(
        "span[class*='qty-value']"
    );

    // Item total and cart total
    private By itemTotal = By.cssSelector(
        "div[class*='item-bottom'] div[class*='wrap']"
    );

    private By cartTotal = By.cssSelector(
    "div[class*='total-row'] span[class*='amount']"
);

    // Cart actions
    private By editButton = By.cssSelector(
        "button[aria-label='Edit customization']"
    );

    private By removeButton = By.cssSelector(
        "button[aria-label='Remove item']"
    );

    private By closeButton = By.cssSelector(
        "button[aria-label='Close']"
    );

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );
    }

    // Open cart drawer
public void openCart() {
    wait.until(
        ExpectedConditions.elementToBeClickable(cartIcon)
    ).click();
}

    // Verify cart drawer
    public boolean isCartDrawerDisplayed() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartDrawer)
        ).isDisplayed();
    }

    // Get item name
    public String getItemName() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(itemName)
        ).getText().trim();
    }

    // Get base price
    public String getBasePrice() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(basePrice)
        ).getText().trim();
    }

    // Get add-on name
    public String getAddonName() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(addonName)
        ).getText().trim();
    }

    // Get add-on price
    public String getAddonPrice() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(addonPrice)
        ).getText().trim();
    }

    // Get cart item quantity
    public String getQuantity() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(quantityValue)
        ).getText().trim();
    }

    // Increase cart quantity
    public void increaseQuantity() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                increaseQuantityButton
            )
        ).click();
    }

    // Decrease cart quantity
    public void decreaseQuantity() {
        wait.until(
            ExpectedConditions.elementToBeClickable(
                decreaseQuantityButton
            )
        ).click();
    }

    // Get cart total
    public String getCartTotal() {
        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(cartTotal)
        ).getText().trim();
    }

    // Edit customization
    public void clickEditButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(editButton)
        ).click();
    }

    // Remove cart item
    public void clickRemoveButton() {
        wait.until(
            ExpectedConditions.elementToBeClickable(removeButton)
        ).click();
    }

    // Close cart drawer
    public void closeCart() {
        wait.until(
            ExpectedConditions.elementToBeClickable(closeButton)
        ).click();
    }
}

