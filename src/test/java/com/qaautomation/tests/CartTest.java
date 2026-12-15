package com.qaautomation.tests;

import com.qaautomation.base.BaseTest;
import com.qaautomation.pages.BrandSelectionPage;
import com.qaautomation.pages.RestaurantMenuPage;
import com.qaautomation.pages.MealCustomizationPage;
import com.qaautomation.pages.CartPage;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    // Navigate to Popeyes and add Seafood Box with BBQ Dip
    private CartPage addMealToCart() {

        BrandSelectionPage brandPage =
            new BrandSelectionPage(driver);

        brandPage.selectPickupMode();
        brandPage.openPickupCityDropdown();
        brandPage.searchPickupCity("Colombo 03");
        brandPage.selectColombo03City();
        brandPage.selectPopeyesBrand();

        RestaurantMenuPage menuPage =
            new RestaurantMenuPage(driver);

        menuPage.openSeafoodBoxCustomization();

        MealCustomizationPage customizationPage =
            new MealCustomizationPage(driver);

        // Select BBQ Dip
        customizationPage.selectBBQDip();

        // Add the customized meal to the cart
        customizationPage.clickFinalAddToCart();

        return new CartPage(driver);
    }

    @Test
    public void verifyCartItemDetailsAndPrice() {

        CartPage cartPage = addMealToCart();

        // Open cart drawer
        cartPage.openCart();

        // Verify cart drawer
        Assert.assertTrue(
            cartPage.isCartDrawerDisplayed(),
            "Cart drawer was not displayed!"
        );

        // Verify item name
        Assert.assertEquals(
            cartPage.getItemName(),
            "Seafood Box for 01",
            "Incorrect item name in cart!"
        );

        // Verify base price
        Assert.assertEquals(
            cartPage.getBasePrice(),
            "2,000.00",
            "Incorrect base price!"
        );

        // Verify add-on name
        Assert.assertEquals(
            cartPage.getAddonName(),
            "BBQ Dip",
            "BBQ Dip was not displayed in the cart!"
        );

        // Verify add-on price
        Assert.assertEquals(
            cartPage.getAddonPrice(),
            "250.00",
            "Incorrect add-on price!"
        );

        // Verify quantity
        Assert.assertEquals(
            cartPage.getQuantity(),
            "1",
            "Incorrect cart item quantity!"
        );

        // Verify cart total
        Assert.assertEquals(
            cartPage.getCartTotal(),
            "2,250.00",
            "Incorrect cart total!"
        );
    }


@Test
public void verifyCartQuantityIncreaseAndDecrease() {

    CartPage cartPage = addMealToCart();

    // Open cart drawer
    cartPage.openCart();

    // Verify initial quantity
    Assert.assertEquals(
        cartPage.getQuantity(),
        "1",
        "Initial cart quantity should be 1!"
    );

    // Verify initial total
    Assert.assertEquals(
        cartPage.getCartTotal(),
        "2,250.00",
        "Initial cart total is incorrect!"
    );

    // Increase quantity to 2
    cartPage.increaseQuantity();

    Assert.assertEquals(
        cartPage.getQuantity(),
        "2",
        "Cart quantity did not increase!"
    );

    // Verify updated total: 2 × (2000 + 250) = 4500
    Assert.assertEquals(
        cartPage.getCartTotal(),
        "4,500.00",
        "Cart total was not updated correctly after increasing quantity!"
    );

    // Decrease quantity back to 1
    cartPage.decreaseQuantity();

    Assert.assertEquals(
        cartPage.getQuantity(),
        "1",
        "Cart quantity did not decrease!"
    );

    // Verify total returns to original amount
    Assert.assertEquals(
        cartPage.getCartTotal(),
        "2,250.00",
        "Cart total was not restored after decreasing quantity!"
    );
}

}

