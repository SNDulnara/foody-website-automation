package com.qaautomation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RestaurantMenuPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Menu page URL
    private String menuUrl = "https://foody.lk/restaurants/popeyes";

    // Food item locators
    private By foodItemCards = By.cssSelector(
        "div[class*='sandwich-card']"
    );

    private By foodItemNames = By.cssSelector(
        "span[class*='card-name']"
    );

    private By foodItemPrices = By.cssSelector(
        "span[class*='card-price-value']"
    );

    private By addToCartButtons = By.cssSelector(
        "button[aria-label='Add to cart']"
    );

    private By viewItemButtons = By.cssSelector(
        "button[aria-label='View item']"
    );

    private By seafoodBoxCard = By.xpath(
    "//div[contains(@class,'sandwich-card')]" +
    "[.//span[contains(@class,'card-name') and normalize-space()='Seafood Box for 01']]"
);

    // Constructor
    public RestaurantMenuPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Verify restaurant menu page is loaded
    public boolean isMenuPageLoaded() {

        wait.until(
            ExpectedConditions.urlContains(menuUrl)
        );

        return driver.getCurrentUrl().contains(menuUrl);
    }

    // Get number of food items
    public int getFoodItemCount() {

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                foodItemCards
            )
        );

        return driver.findElements(foodItemCards).size();
    }

    // Get first food item name
    public String getFirstFoodItemName() {

        WebElement itemName = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                foodItemNames
            )
        );

        return itemName.getText().trim();
    }

    // Get first food item price
    public String getFirstFoodItemPrice() {

        WebElement itemPrice = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                foodItemPrices
            )
        );

        return itemPrice.getText().trim();
    }

    // Verify Add to Cart button is displayed
    public boolean isAddToCartButtonDisplayed() {

        WebElement button = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                addToCartButtons
            )
        );

        return button.isDisplayed();
    }

    // Verify View Item button is displayed
    public boolean isViewItemButtonDisplayed() {

        WebElement button = wait.until(
            ExpectedConditions.visibilityOfElementLocated(
                viewItemButtons
            )
        );

        return button.isDisplayed();
    }

    // Open Seafood Box for 01 customization popup
public void openSeafoodBoxCustomization() {

    WebElement productCard = wait.until(
        ExpectedConditions.visibilityOfElementLocated(seafoodBoxCard)
    );

    WebElement addToCartButton = productCard.findElement(
        By.cssSelector("button[aria-label='Add to cart']")
    );

    wait.until(driver ->
        addToCartButton.isDisplayed() && addToCartButton.isEnabled()
    );

    addToCartButton.click();
}
}

