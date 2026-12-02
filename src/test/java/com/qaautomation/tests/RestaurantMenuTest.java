package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.BrandSelectionPage;
import com.qaautomation.pages.RestaurantMenuPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RestaurantMenuTest extends BaseTest {

    // Navigate to Popeyes menu before each test
    private RestaurantMenuPage openPopeyesMenu() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.openPickupCityDropdown();
        brandPage.searchPickupCity("Colombo 03");
        brandPage.selectColombo03City();
        brandPage.selectPopeyesBrand();

        return new RestaurantMenuPage(driver);
    }

    @Test
    public void verifyPopeyesMenuPageLoads() {

        RestaurantMenuPage menuPage = openPopeyesMenu();

        Assert.assertTrue(
            menuPage.isMenuPageLoaded(),
            "Popeyes menu page was not loaded!"
        );
    }

    @Test
    public void verifyFoodItemsAreDisplayed() {

        RestaurantMenuPage menuPage = openPopeyesMenu();

        Assert.assertTrue(
            menuPage.getFoodItemCount() > 0,
            "No food items were displayed!"
        );
    }

    @Test
    public void verifyFoodItemNameAndPriceAreDisplayed() {

        RestaurantMenuPage menuPage = openPopeyesMenu();

        Assert.assertFalse(
            menuPage.getFirstFoodItemName().isEmpty(),
            "Food item name is missing!"
        );

        Assert.assertFalse(
            menuPage.getFirstFoodItemPrice().isEmpty(),
            "Food item price is missing!"
        );
    }

    @Test
    public void verifyMenuActionButtonsAreDisplayed() {

        RestaurantMenuPage menuPage = openPopeyesMenu();

        Assert.assertTrue(
            menuPage.isAddToCartButtonDisplayed(),
            "Add to cart button is not displayed!"
        );

        Assert.assertTrue(
            menuPage.isViewItemButtonDisplayed(),
            "View item button is not displayed!"
        );
    }
}

